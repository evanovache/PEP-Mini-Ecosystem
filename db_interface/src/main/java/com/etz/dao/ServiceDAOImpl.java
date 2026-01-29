package com.etz.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.etz.model.Service;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class ServiceDAOImpl implements ServiceDAO {

    @Resource(lookup = "java:/jdbc/policies")
    private DataSource dataSource;
    
    @Override 
    public void add(Service service) {

        String sql = """
                INSERT INTO services(service_code, description)
                VALUES (?, ?)
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, service.getServiceCode());
                ps.setString(2, service.getDescription());
                ps.executeUpdate();

             } catch (SQLException e) {
                throw new RuntimeException("Failed to add service", e);
             }
    }


    @Override 
    public boolean exists(int serviceId) {

        String sql = """
                SELECT service_id FROM services
                WHERE service_id = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, serviceId);

                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
        } catch (SQLException e) {
            throw new RuntimeException("Service search failed", e);
        }
    }


    @Override 
    public List<Service> listAll() {

        String sql = """
                SELECT service_id, service_code, description
                FROM services
                """;

        List<Service> services = new ArrayList<>();

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                try(ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        services.add(mapRow(rs));
                    }
                return services;
            }
        } catch (SQLException e) {
            throw new RuntimeException("List Retrieval Failed", e);
        }
    }

    @Override 
    public List<Service> forMerchant(int id) {

        String sql = """
                SELECT s.service_id, s.service_code, s.descritpion
                FROM policies p
                INNER JOIN services s ON p.service_id = s.service_id 
                INNER JOIN merchants m ON p.merchant_id = m.merchant_id
                WHERE merchant_id = ?
                """;

        List<Service> services = new ArrayList<>();

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    while(rs.next()) {
                        services.add(mapRow(rs));
                    }
                    return services;
                }
            } catch(SQLException e) {
                throw new RuntimeException("List Retrieval Failed", e);
            }
    }

    @Override 
    public void delete(int id) {

        String sql = """
                DELETE FROM services
                WHERE service_id = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Deletion Failed", e);
        }
    }

    private Service mapRow(ResultSet rs) throws SQLException {
        Service service = new Service();
        service.setServiceId(rs.getInt("service_id"));
        service.setServiceCode(rs.getString("service_code"));
        service.setDescription(rs.getString("description"));
        return service;
    }
}
