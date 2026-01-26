package com.etz.policy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// import javax.sql.DataSource;

import com.etz.db.ConnectionFactory;
import com.etz.model.TransactionRequest;

// import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class PolicyEnforcer {
    
    // @Resource(lookup = "java:/jdbc/policies")
    // private final DataSource dataSource;

    private final ConnectionFactory dataSource;

    public PolicyEnforcer(ConnectionFactory dataSource) {
        this.dataSource = dataSource;
    }

   public void enforce(TransactionRequest request) {
    
        String sql = """
            SELECT p.is_allowed
            FROM policies p
            JOIN services s ON s.service_id = p.service_id
            WHERE p.merchant_id = ?
                AND s.service_code = ?
                AND p.effective_from <= NOW()
                AND (p.effective_to IS NULL OR p.effective_to >= NOW())
            ORDER BY p.created_at DESC
            LIMIT 1               
            """;

    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setLong(1, request.getMerchantId());
            ps.setString(2, request.getTransactionType().name());

            try (ResultSet rs = ps.executeQuery()) {

                if(!rs.next()) {
                    
                    throw new IllegalStateException(
                        "No active policy found for this transaction"
                    );
                }

                boolean allowed = rs.getBoolean("is_allowed");
            
                if (!allowed) {
                    throw new IllegalStateException("Policy denied");
                }
            }            

         } catch (SQLException e) {
            throw new RuntimeException("Policy enforcement failed", e);
         }
   }
}
