package com.etz.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.etz.exception.NotFoundException;
import com.etz.model.Policy;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PolicyDAOImpl implements PolicyDAO {
    
    @Resource(lookup = "java:/jdbc/policies")
    private DataSource dataSource;

    @Override 
    public int add (Policy policy) {
        
        String sql = """
                INSERT INTO policies (merchant_id, service_id, is_allowed)
                VALUES (?, ?, ?)
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            
                ps.setInt(1, policy.getMerchantId());
                ps.setInt(2, policy.getServiceId());
                ps.setBoolean(3, policy.getIsAllowed());
                ps.executeUpdate();

                try(ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next())
                        return rs.getInt(1);

                    throw new RuntimeException("Failed to return generated key");
                }

            } catch (SQLException e) {
                throw new RuntimeException("Failed to add policy", e);
            }
    }

    
    @Override 
    public void update(int policy_id, boolean decision) {
        
        String sql = """
                UPDATE policies
                SET is_allowed = ?
                WHERE  policy_id = ?
                """;
        
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setBoolean(1, decision);
                ps.setInt(2, policy_id);
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Policy Update failed", e);
            }
    }

    @Override 
    public boolean getDecision(int policy_id) {

        String sql = """
                SELECT is_allowed FROM policies
                WHERE policy_id = ?
                """;
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setInt(1, policy_id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next())
                        throw new NotFoundException("Policy doesn't exist");

                    return rs.getBoolean("is_allowed");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Search failed", e);
        }
    }


    @Override 
    public Policy find(int id) {
        
        String sql = """
                SELECT policy_id, merchant_id, service_id,
                       is_allowed, created_at
                FROM policies
                WHERE policy_id = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                try(ResultSet rs = ps.executeQuery()) {
                    if(!rs.next())
                        throw new NotFoundException("Policy doesn't exist");

                return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new NotFoundException("Policy not found", e);
        }
    }


    @Override 
    public boolean exists(int merchantId, int serviceId) {

        String sql = """
                SELECT policy_id FROM policies
                WHERE merchant_id = ?
                AND service_id = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, merchantId);
                ps.setInt(2, serviceId);
                try (ResultSet rs = ps.executeQuery()) {

                    return rs.next();
                }
            } catch (SQLException e) {
            throw new RuntimeException("Lookup failed", e);
        }
    }

    @Override
    public boolean existsById(int policyId) {

        String sql = """
                SELECT policy_id FROM policies
                WHERE policy_id = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, policyId);
                try (ResultSet rs = ps.executeQuery()) {

                    return rs.next();
                }
            } catch (SQLException e) {
            throw new RuntimeException("Lookup failed", e);
        }
    }


    @Override 
    public List<Policy> listAll() {

        String sql = """
                SELECT policy_id, merchant_id, service_id,
                       is_allowed, created_at
                FROM policies
                """;
        
        List<Policy> policies = new ArrayList<>();

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                try(ResultSet rs = ps.executeQuery()) {
                    while(rs.next()) {
                        policies.add(mapRow(rs));
                    }

                    return policies;
                }
            } catch (SQLException e) {
            throw new RuntimeException("List Retrieval Failed", e);
        }
    }


    @Override 
    public List<Policy> forMerchant(int id) {

        String sql = """
                SELECT p.policy_id, p.merchant_id, p.service_id,
                       p.is_allowed, p.created_at
                FROM policies p
                WHERE merchant_id = ?
                """;
        
        List<Policy> policies = new ArrayList<>();

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id); 
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    policies.add(mapRow(rs));
                }

                return policies;
                }
            } catch(SQLException e) {
            throw new RuntimeException("List retrieval Failed", e);
        }
    }

    
    @Override 
    public void delete(int id) {

        String sql = """
                DELETE FROM policies
                WHERE policy_id = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Deletion Failed", e);
            }
    }

    private Policy mapRow(ResultSet rs) throws SQLException {
        Policy policy = new Policy();
        policy.setPolicyId(rs.getInt("policy_id"));
        policy.setMerchantId(rs.getInt("merchant_id"));
        policy.setServiceId(rs.getInt("service_id"));
        policy.setIsAllowed(rs.getBoolean("is_allowed"));
        policy.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        return policy;
    }
}
