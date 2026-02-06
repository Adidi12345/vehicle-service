package com.example.vehicleservice
.repository.jdbc;

import com.example.vehicleservice
.domain.model.Vehicle;
import com.example.vehicleservice
.factory.VehicleFactory;
import com.example.vehicleservice
.repository.VehicleRepository;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcVehicleRepository implements VehicleRepository {

    private final DataSource dataSource;

    public JdbcVehicleRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Vehicle save(Vehicle entity) {
        String sql = "INSERT INTO vehicles(type, model, daily_price, available) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, entity.getType());
            ps.setString(2, entity.getModel());
            ps.setBigDecimal(3, entity.getDailyPrice());
            ps.setBoolean(4, entity.isAvailable());

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                Long id = rs.getLong(1);
                return VehicleFactory.create(entity.getType(), id, entity.getModel(), entity.getDailyPrice(), entity.isAvailable());
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: save vehicle", e);
        }
    }

    @Override
    public Optional<Vehicle> findById(Long id) {
        String sql = "SELECT id, type, model, daily_price, available FROM vehicles WHERE id = ?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: find vehicle", e);
        }
    }

    @Override
    public List<Vehicle> findAll() {
        String sql = "SELECT id, type, model, daily_price, available FROM vehicles ORDER BY id";
        List<Vehicle> list = new ArrayList<>();
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(map(rs));
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: list vehicles", e);
        }
    }

    @Override
    public List<Vehicle> findAvailable() {
        String sql = "SELECT id, type, model, daily_price, available FROM vehicles WHERE available = TRUE ORDER BY id";
        List<Vehicle> list = new ArrayList<>();
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(map(rs));
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: list available vehicles", e);
        }
    }

    @Override
    public Vehicle update(Vehicle entity) {
        String sql = "UPDATE vehicles SET type=?, model=?, daily_price=?, available=? WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, entity.getType());
            ps.setString(2, entity.getModel());
            ps.setBigDecimal(3, entity.getDailyPrice());
            ps.setBoolean(4, entity.isAvailable());
            ps.setLong(5, entity.getId());

            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: update vehicle", e);
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM vehicles WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("DB error: delete vehicle", e);
        }
    }

    private Vehicle map(ResultSet rs) throws SQLException {
        return VehicleFactory.create(
                rs.getString("type"),
                rs.getLong("id"),
                rs.getString("model"),
                rs.getBigDecimal("daily_price"),
                rs.getBoolean("available")
        );
    }
}
