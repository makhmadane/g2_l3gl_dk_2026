package repository.implement;

import entity.Assurance;
import repository.Database;
import repository.IAssuranceRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssuranceRepository implements IAssuranceRepository {


    private Connection connection;

    public AssuranceRepository() {
        this.connection = new Database().getConnection();
    }

    @Override
    public void insert(Assurance assurance) {
        String sql = "INSERT INTO assurance (numero, nom, montant)" +
                "VALUES (?, ?, ?)";
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            preparedStatement.setString(1, assurance.getNumero());
            preparedStatement.setString(2,assurance.getNomClient());
            preparedStatement.setDouble(3,assurance.getMontant());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Assurance findById(int id) {
        Assurance assurance = null;
        String sql = "SELECT * FROM assurance WHERE id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                assurance = castAssurance(resultSet);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return assurance;
    }

    @Override
    public List<Assurance> findAll() {
        List<Assurance> assurances = new ArrayList<Assurance>();
        String sql = "SELECT * FROM assurance";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                assurances.add(castAssurance(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return assurances;
    }

    @Override
    public void update(Assurance assurance) {
        String sql = "UPDATE assurance SET numero = ?, nom = ?, montant = ? WHERE id = ? ";

        try {
           PreparedStatement preparedStatement = connection.prepareStatement(sql);
           preparedStatement.setString(1, assurance.getNumero());
           preparedStatement.setString(2, assurance.getNomClient());
           preparedStatement.setDouble(3, assurance.getMontant());
           preparedStatement.setInt(4, assurance.getId());
           preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM assurance WHERE id = ?";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1,id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private Assurance castAssurance(ResultSet resultSet) {
        Assurance assurance = new Assurance();
        try {
            assurance.setId(resultSet.getInt("id"));
            assurance.setNomClient(resultSet.getString("nom"));
            assurance.setNumero(resultSet.getString("numero"));
            assurance.setMontant(resultSet.getDouble("montant"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return  assurance;
    }
}
