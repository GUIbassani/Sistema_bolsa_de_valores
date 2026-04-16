package org.example.sistemaDAO;

import java.sql.SQLException;
import java.util.List;

public interface IgenericsDAO<classe,atributo> {
    public void inserir(classe objeto) throws SQLException, ClassNotFoundException;
    public void atualizar(classe obj) throws SQLException, ClassNotFoundException;
    public void excluir(classe obj)throws SQLException, ClassNotFoundException;;
    public classe consultar(atributo id)throws SQLException, ClassNotFoundException;;
    public List<classe> consultarTodos()throws SQLException, ClassNotFoundException;;
}
