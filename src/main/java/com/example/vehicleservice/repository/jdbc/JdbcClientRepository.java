package com.example.vehicleservice
.repository.jdbc;

import com.example.vehicleservice
.domain.model.Client;
import com.example.vehicleservice
.repository.ClientRepository;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcClientRepository implements ClientRepository {

    private final DataSource dataSource;

    public JdbcClientRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Client save(Client entity) {
        String sql = "INSERT INTO clients(full_name, phone) VALUES (?, ?) RETURNING id";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, entity.getFullName());
            ps.setString(2, entity.getPhone());

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                Long id = rs.getLong(1);
                return new Client(id, entity.getFullName(), entity.getPhone());
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: save client", e);
        }
    }

    @Override
    public Optional<Client> findById(Long id) {
        String sql = "SELECT id, full_name, phone FROM clients WHERE id = ?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new Client(
                        rs.getLong("id"),
                        rs.getString("full_name"),
                        rs.getString("phone")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: find client", e);
        }
    }

    @Override
    public List<Client> findAll() {
        String sql = "SELECT id, full_name, phone FROM clients ORDER BY id";
        List<Client> list = new ArrayList<>();
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Client(
                        rs.getLong("id"),
                        rs.getString("full_name"),
                        rs.getString("phone")
                ));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: list clients", e);
        }
    }

    @Override
    public Client update(Client entity) {
        String sql = "UPDATE clients SET full_name=?, phone=? WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, entity.getFullName());
            ps.setString(2, entity.getPhone());
            ps.setLong(3, entity.getId());

            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: update client", e);
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM clients WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("DB error: delete client", e);
        }
    }
}
