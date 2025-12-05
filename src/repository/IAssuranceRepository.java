package repository;

import entity.Assurance;

import java.util.List;

public interface IAssuranceRepository {


    public void insert(Assurance assurance);

    public Assurance findById(int id);

    public List<Assurance> findAll();

    public void update(Assurance assurance);

    public void delete(int id);

}
