<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Novo Cadastro</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        label { display: block; font-weight: bold; margin-top: 10px; }
        input { width: 300px; padding: 8px; margin-top: 4px; }
        button { margin-top: 14px; padding: 10px 18px; background: #007bff; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        .erro { color: #dc3545; font-weight: bold; }
    </style>
</head>
<body>
<h2>Novo Cadastro</h2>

<c:if test="${not empty erro}">
    <p class="erro">${erro}</p>
</c:if>

<form action="${pageContext.request.contextPath}/pessoas" method="post">
    <input type="hidden" name="acao" value="salvar">

    <label>Nome:</label>
    <input type="text" name="nome" value="${nome}" required>

    <label>E-mail:</label>
    <input type="email" name="email" value="${email}" required>

    <label>Senha:</label>
    <input type="password" name="senha" required>

    <label>Confirme a senha:</label>
    <input type="password" name="confirmaSenha" required>

    <br>
    <button type="submit">Salvar</button>
</form>

<p><a href="${pageContext.request.contextPath}/pessoas">← Voltar à lista</a></p>
</body>
</html>
