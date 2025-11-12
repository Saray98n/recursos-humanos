package com.ri.dao;
import com.ri.model.Funcionario;
import com.ri.exception.DAOException;
import java.util.List;
import java.util.Optional;

public interface FuncionarioDAO {
    void crear(Funcionario f) throws DAOException;
    void actualizar(Funcionario f) throws DAOException;
    void eliminar(int id) throws DAOException;
    List<Funcionario> listar() throws DAOException;
    Optional<Funcionario> obtenerPorId(int id) throws DAOException;
}
