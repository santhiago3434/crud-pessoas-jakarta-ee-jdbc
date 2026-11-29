package dao;

import classes.Pessoa;
import utils.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) da Pessoa: concentra todo o SQL/JDBC.
 * O controlador (Servlet) fala com esta classe, nunca direto com o banco.
 */
public class PessoaDAO {

    /** Insere uma pessoa; a senha é gravada com hash BCrypt. */
    public boolean inserir(Pessoa p) {
        String sql = "INSERT INTO pessoa (nomepessoa, email, senha) VALUES (?, ?, ?)";
        String hash = Pessoa.gerarHash(p.getSenha());
        try (Connection con = Conexao.getConnection();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, p.getNomePessoa());
            stm.setString(2, p.getEmail());
            stm.setString(3, hash);
            stm.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
            return false;
        }
    }

    /** Atualiza nome e e-mail de uma pessoa. */
    public boolean atualizar(Pessoa p) {
        String sql = "UPDATE pessoa SET nomepessoa = ?, email = ? WHERE idpessoa = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, p.getNomePessoa());
            stm.setString(2, p.getEmail());
            stm.setInt(3, p.getIdPessoa());
            stm.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }

    /** Exclui uma pessoa pelo id. */
    public boolean excluir(int id) {
        String sql = "DELETE FROM pessoa WHERE idpessoa = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
            return false;
        }
    }

    /** Lista todas as pessoas (sem a senha). */
    public List<Pessoa> listar() {
        String sql = "SELECT idpessoa, nomepessoa, email FROM pessoa ORDER BY idpessoa";
        List<Pessoa> lista = new ArrayList<>();
        try (Connection con = Conexao.getConnection();
             PreparedStatement stm = con.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    /** Busca uma pessoa pelo id (ou null se não existir). */
    public Pessoa buscarPorId(int id) {
        String sql = "SELECT idpessoa, nomepessoa, email FROM pessoa WHERE idpessoa = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }
        return null;
    }

    /** Converte a linha atual do ResultSet num objeto Pessoa. */
    private Pessoa mapear(ResultSet rs) throws SQLException {
        Pessoa p = new Pessoa();
        p.setIdPessoa(rs.getInt("idpessoa"));
        p.setNomePessoa(rs.getString("nomepessoa"));
        p.setEmail(rs.getString("email"));
        return p;
    }
}
