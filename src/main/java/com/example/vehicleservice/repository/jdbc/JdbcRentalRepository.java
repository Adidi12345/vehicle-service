package com.example.vehicleservice
.repository.jdbc;

import com.example.vehicleservice
.domain.model.Rental;
import com.example.vehicleservice
.repository.RentalRepository;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcRentalRepository implements RentalRepository {

    private final DataSource dataSource;

    public JdbcRentalRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Rental save(Rental entity) {
        String sql = "INSERT INTO rentals(client_id, vehicle_id, days, total_price, status) VALUES (?, ?, ?, ?, ?) RETURNING id";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, entity.getClientId());
            ps.setLong(2, entity.getVehicleId());
            ps.setInt(3, entity.getDays());
            ps.setBigDecimal(4, entity.getTotalPrice());
            ps.setString(5, entity.getStatus().name());

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                Long id = rs.getLong(1);
                return new Rental.Builder()
                        .id(id)
                        .clientId(entity.getClientId())
                        .vehicleId(entity.getVehicleId())
                        .days(entity.getDays())
                        .totalPrice(entity.getTotalPrice())
                        .status(entity.getStatus())
                        .build();
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: save rental", e);
        }
    }

    @Override
    public Optional<Rental> findById(Long id) {
        String sql = "SELECT id, client_id, vehicle_id, days, total_price, status FROM rentals WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: find rental", e);
        }
    }

    @Override
    public List<Rental> findAll() {
        String sql = "SELECT id, client_id, vehicle_id, days, total_price, status FROM rentals ORDER BY id";
        List<Rental> list = new ArrayList<>();
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(map(rs));
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: list rentals", e);
        }
    }

    @Override
    public List<Rental> findByClientId(Long clientId) {
        String sql = "SELECT id, client_id, vehicle_id, days, total_price, status FROM rentals WHERE client_id=? ORDER BY id";
        List<Rental> list = new ArrayList<>();
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, clientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
                return list;
            }
        } catch (SQLException e) {
            throw new RuntimeException("DB error: list rentals by client", e);
        }
    }

    @Override
    public Rental update(Rental entity) {
        String sql = "UPDATE rentals SET client_id=?, vehicle_id=?, days=?, total_price=?, status=? WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, entity.getClientId());
            ps.setLong(2, entity.getVehicleId());
            ps.setInt(3, entity.getDays());
            ps.setBigDecimal(4, entity.getTotalPrice());
            ps.setString(5, entity.getStatus().name());
            ps.setLong(6, entity.getId());

            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("DB error: update rental", e);
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM rentals WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("DB error: delete rental", e);
        }
    }

    private Rental map(ResultSet rs) throws SQLException {
        return new Rental.Builder()
                .id(rs.getLong("id"))
                .clientId(rs.getLong("client_id"))
                .vehicleId(rs.getLong("vehicle_id"))
                .days(rs.getInt("days"))
                .totalPrice(rs.getBigDecimal("total_price"))
                .status(Rental.Status.valueOf(rs.getString("status")))
                .build();
    }
}
