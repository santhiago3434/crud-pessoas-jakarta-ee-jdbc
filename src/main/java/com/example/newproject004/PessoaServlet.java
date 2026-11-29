package com.example.newproject004;

import classes.Pessoa;
import dao.PessoaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Controlador (padrão MVC) das operações de Pessoa.
 * Recebe a requisição, chama o PessoaDAO e encaminha para uma view (JSP)
 * que só exibe os dados. Nenhuma regra fica dentro do JSP.
 *
 * Rotas (parâmetro "acao"):
 *   GET  /pessoas                      -> lista
 *   GET  /pessoas?acao=novo            -> formulário de cadastro
 *   POST /pessoas (acao=salvar)        -> insere
 *   GET  /pessoas?acao=editar&id=..    -> formulário de edição
 *   POST /pessoas (acao=atualizar)     -> atualiza
 *   GET  /pessoas?acao=excluir&id=..   -> exclui
 */
@WebServlet("/pessoas")
public class PessoaServlet extends HttpServlet {

    private final PessoaDAO dao = new PessoaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acao = req.getParameter("acao");
        if (acao == null) {
            acao = "listar";
        }

        switch (acao) {
            case "novo":
                encaminhar(req, resp, "/WEB-INF/views/cadastrar.jsp");
                break;
            case "editar":
                req.setAttribute("pessoa", dao.buscarPorId(lerId(req)));
                encaminhar(req, resp, "/WEB-INF/views/editar.jsp");
                break;
            case "excluir":
                dao.excluir(lerId(req));
                resp.sendRedirect(req.getContextPath() + "/pessoas");
                break;
            default: // listar
                List<Pessoa> pessoas = dao.listar();
                req.setAttribute("pessoas", pessoas);
                encaminhar(req, resp, "/WEB-INF/views/listar.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acao = req.getParameter("acao");

        if ("atualizar".equals(acao)) {
            Pessoa p = new Pessoa();
            p.setIdPessoa(lerId(req));
            p.setNomePessoa(req.getParameter("nome"));
            p.setEmail(req.getParameter("email"));
            dao.atualizar(p);
            resp.sendRedirect(req.getContextPath() + "/pessoas");
            return;
        }

        // acao = salvar (novo cadastro)
        String senha = req.getParameter("senha");
        String confirma = req.getParameter("confirmaSenha");
        if (senha == null || !senha.equals(confirma)) {
            req.setAttribute("erro", "As senhas não conferem.");
            req.setAttribute("nome", req.getParameter("nome"));
            req.setAttribute("email", req.getParameter("email"));
            encaminhar(req, resp, "/WEB-INF/views/cadastrar.jsp");
            return;
        }

        Pessoa p = new Pessoa();
        p.setNomePessoa(req.getParameter("nome"));
        p.setEmail(req.getParameter("email"));
        p.setSenha(senha);
        dao.inserir(p);
        resp.sendRedirect(req.getContextPath() + "/pessoas");
    }

    private int lerId(HttpServletRequest req) {
        return Integer.parseInt(req.getParameter("id"));
    }

    private void encaminhar(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        req.getRequestDispatcher(view).forward(req, resp);
    }
}
