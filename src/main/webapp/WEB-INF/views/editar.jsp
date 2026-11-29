<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Pessoa</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        label { display: block; font-weight: bold; margin-top: 10px; }
        input { width: 300px; padding: 8px; margin-top: 4px; }
        button { margin-top: 14px; padding: 10px 18px; background: #ffc107; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; }
    </style>
</head>
<body>
<h2>Editar Cadastro</h2>

<c:choose>
    <c:when test="${pessoa != null}">
        <form action="${pageContext.request.contextPath}/pessoas" method="post">
            <input type="hidden" name="acao" value="atualizar">
            <input type="hidden" name="id" value="${pessoa.idPessoa}">

            <label>Nome:</label>
            <input type="text" name="nome" value="${pessoa.nomePessoa}" required>

            <label>E-mail:</label>
            <input type="email" name="email" value="${pessoa.email}" required>

            <br>
            <button type="submit">Salvar Alterações</button>
        </form>
    </c:when>
    <c:otherwise>
        <p>Registro não encontrado.</p>
    </c:otherwise>
</c:choose>

<p><a href="${pageContext.request.contextPath}/pessoas">← Voltar à lista</a></p>
</body>
</html>
