<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Pessoas</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; background: #f4f4f4; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th { background: #007bff; color: #fff; padding: 10px; text-align: left; }
        td { padding: 8px; border-bottom: 1px solid #ddd; }
        a.btn { text-decoration: none; padding: 4px 8px; border-radius: 4px; }
        .editar { color: #856404; border: 1px solid #ffeeba; }
        .excluir { color: #dc3545; border: 1px solid #dc3545; }
        .novo { display: inline-block; margin-bottom: 12px; background: #28a745; color: #fff; padding: 8px 12px; border-radius: 4px; text-decoration: none; }
    </style>
</head>
<body>
<h2>Lista de Pessoas Cadastradas</h2>

<a class="novo" href="${pageContext.request.contextPath}/pessoas?acao=novo">+ Nova Pessoa</a>

<table>
    <thead>
    <tr><th>ID</th><th>Nome</th><th>E-mail</th><th style="text-align:center;">Ações</th></tr>
    </thead>
    <tbody>
    <c:forEach var="p" items="${pessoas}">
        <tr>
            <td>${p.idPessoa}</td>
            <td>${p.nomePessoa}</td>
            <td>${p.email}</td>
            <td style="text-align:center;">
                <a class="btn editar"
                   href="${pageContext.request.contextPath}/pessoas?acao=editar&amp;id=${p.idPessoa}">Editar</a>
                <a class="btn excluir"
                   href="${pageContext.request.contextPath}/pessoas?acao=excluir&amp;id=${p.idPessoa}"
                   onclick="return confirm('Excluir ${p.nomePessoa}?');">Excluir</a>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty pessoas}">
        <tr><td colspan="4">Nenhuma pessoa cadastrada.</td></tr>
    </c:if>
    </tbody>
</table>

<p><a href="${pageContext.request.contextPath}/index.html">← Início</a></p>
</body>
</html>
