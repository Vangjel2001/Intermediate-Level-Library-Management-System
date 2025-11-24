package controllers;

import java.sql.SQLException;
import java.util.ArrayList;

public interface IController<T> {

    public void add(T object) throws SQLException;

    public ArrayList<T> getAll() throws SQLException;

    public T getById(int id) throws SQLException;

    public void update(int id, T object) throws SQLException;

    public void delete(int id) throws SQLException;

    public void createTablesIfTheyDoNotExist() throws SQLException;

    public void dropTablesIfTheyExist() throws SQLException;
}
