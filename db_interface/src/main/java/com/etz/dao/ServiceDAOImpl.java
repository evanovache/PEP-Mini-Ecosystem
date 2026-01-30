package com.etz.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.etz.exception.NotFoundException;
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
    public boolean exists(String serviceCode) {

        String sql = """
                SELECT service_code FROM services
                WHERE service_code = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, serviceCode);

                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
        } catch (SQLException e) {
            throw new RuntimeException("Service search failed", e);
        }
    }


    @Override 
    public Service getByCode(String serviceCode) {

        String sql = """
                SELECT service_id, service_code, description
                FROM services
                WHERE service_code = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setString(1, serviceCode);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next())
                        throw new NotFoundException("Service doesn't exist");
                    
                    return mapRow(rs);
                }
            } catch (SQLException e) {
                throw new RuntimeException("Service lookup failed", e);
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
                SELECT s.service_id, s.service_code, s.description
                FROM policies p
                INNER JOIN services s ON p.service_id = s.service_id 
                WHERE p.merchant_id = ?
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
                e.printStackTrace();
                throw new RuntimeException("List Retrieval Failed", e);
            }
    }

    @Override 
    public void delete(String code) {

        String sql = """
                DELETE FROM services
                WHERE service_code = ?
                """;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, code);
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
