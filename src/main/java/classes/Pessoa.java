package classes;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Modelo (POJO) da entidade Pessoa: apenas os dados + helpers estáticos
 * de senha. Todo o acesso ao banco de dados fica em {@code dao.PessoaDAO}.
 */
public class Pessoa {

    private int idPessoa;
    private String nomePessoa;
    private String email;
    private String senha;

    public int getIdPessoa() { return idPessoa; }
    public void setIdPessoa(int idPessoa) { this.idPessoa = idPessoa; }

    public String getNomePessoa() { return nomePessoa; }
    public void setNomePessoa(String nomePessoa) { this.nomePessoa = nomePessoa; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    /** Gera o hash BCrypt de uma senha em texto puro (com salt aleatório). */
    public static String gerarHash(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt());
    }

    /** Verifica se a senha em texto puro corresponde ao hash BCrypt armazenado. */
    public static boolean verificarSenha(String senhaDigitada, String hashArmazenado) {
        if (hashArmazenado == null || hashArmazenado.isEmpty()) {
            return false;
        }
        return BCrypt.checkpw(senhaDigitada, hashArmazenado);
    }
}
