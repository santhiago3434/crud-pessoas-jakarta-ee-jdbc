-- ============================================================
--  Banco de dados de exemplo para o projeto TOMCAT-DATABASE
--  Execute este script no MySQL/MariaDB antes de rodar a aplicação.
-- ============================================================

CREATE DATABASE IF NOT EXISTS `tomcat_database`
    DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE `tomcat_database`;

-- ------------------------------------------------------------
-- Estrutura da tabela `pessoa`
-- A coluna `senha` guarda o hash BCrypt (60 caracteres),
-- nunca a senha em texto puro.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `pessoa` (
    `idPessoa`   INT(11)      NOT NULL AUTO_INCREMENT,
    `nomePessoa` VARCHAR(100) DEFAULT NULL,
    `email`      VARCHAR(100) DEFAULT NULL,
    `senha`      VARCHAR(100) DEFAULT NULL,
    PRIMARY KEY (`idPessoa`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Observação: os registros são criados pela própria aplicação
-- (tela "Cadastrar"), para que as senhas sejam gravadas já com hash.
