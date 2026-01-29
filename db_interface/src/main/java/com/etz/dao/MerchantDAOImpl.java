package com.etz.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.etz.exception.NotFoundException;
import com.etz.model.Merchant;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class MerchantDAOImpl implements MerchantDAO {
    
    @Resource(lookup = "java:/jdbc/policies")
    private DataSource dataSource;

    @Override 
    public void add(Merchant merchant) {
        
        String sql = """
                INSERT INTO merchants (bank_code, fundgate_id, name)
                VALUES (?, ?, ?)
                """;
        
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, merchant.getBankCode());
                ps.setString(2, merchant.getFundgateId());
                ps.setString(3, merchant.getName());

                ps.executeUpdate(); 

            } catch(SQLException e) {
                throw new RuntimeException("Failed to add merchant. ", e);
            }
    }


    @Override 
    public Merchant getByFundgateId(String fundgateId) {

        String sql = """
                SELECT 
                merchant_id, name, bank_code, fundgate_id, created_at
                FROM merchants
                WHERE fundgate_id = ?
                """;
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fundgateId);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next())
                    throw new NotFoundException("Merchant Not Found");

                return map(rs);
            }
                
        } catch (SQLException e) {
            throw new NotFoundException("Merchant Not Found", e);
        }
    }


    @Override
    public boolean existsById(String fundgateId) {

        String sql = """
                SELECT fundgate_id
                FROM merchants
                WHERE fundgate_id = ?
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, fundgateId);
                try (ResultSet rs = ps.executeQuery()) {
                    
                    return rs.next();
                }

             } catch (SQLException e) {
                throw new RuntimeException("Id check failed", e);
             }
    }


    @Override 
    public List<Merchant> listAll() {

        String sql = """
                SELECT 
                merchant_id, name, bank_code, fundgate_id, created_at
                FROM merchants;
                """;
        
        List<Merchant> merchants = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    merchants.add(map(rs));
                }

                return merchants;
            }
        } catch (SQLException e) {
            throw new RuntimeException("List Retrieval Failed", e);
        }
    }

    @Override 
    public void delete(String fundgateId) {

        String sql = """
                DELETE FROM merchants 
                WHERE fundgate_id = ?
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, fundgateId);
                ps.executeUpdate();
               
             } catch (SQLException e) {
                throw new RuntimeException("Deletion failed", e);
             }
    }
    
    
    private Merchant map(ResultSet rs) throws SQLException {
        Merchant merchant = new Merchant();
        merchant.setMerchantId(rs.getInt("merchant_id"));
        merchant.setName(rs.getString("name"));
        merchant.setBankCode(rs.getString("bank_code"));
        merchant.setFundgateId(rs.getString("fundgate_id"));
        merchant.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        return merchant;
    }
}
