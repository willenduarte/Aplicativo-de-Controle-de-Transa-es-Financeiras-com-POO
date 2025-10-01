# 💳 Banco Digital em Java

Este projeto é um **sistema bancário em Java**, desenvolvido em modo console, que simula as principais funcionalidades de um banco digital.  
O objetivo é praticar conceitos de **POO (Programação Orientada a Objetos)**, **coleções**, **tratamento de erros**, **menus interativos** e **boas práticas de código**.

O sistema permite que o usuário:

- Crie uma conta com CPF, nome, data de nascimento e senha.
- Faça login com suas credenciais.
- Realize depósitos, saques e transferências (PIX/TED).
- Gerencie cartões de crédito (limite, fatura, compras e pagamentos).
- Aplique valores em investimentos e simule rendimentos.
- Consulte o histórico de transações.
- Recupere sua senha com base na data de nascimento.

---

## ⚙️ Funcionalidades

### 👤 Conta do Usuário
- Cadastro com CPF, nome, data de nascimento e senha de 4 dígitos.
- Login seguro.
- Recuperação de senha através da data de nascimento.
- Carteira vinculada para movimentações financeiras.

### 💰 Transferências (Carteira)
- Depósito.
- Saque.
- PIX.
- TED.
- Registro automático de transações.

### 💳 Cartões
- Adicionar múltiplos cartões de crédito.
- Consultar limite total, limite disponível e fatura atual.
- Realizar compras parceladas.
- Pagar faturas (descontando da carteira).
- Histórico de compras.

### 📈 Investimentos
- Aplicar valores em:
  - Poupança
  - Fundos Imobiliários (FII)
  - Bolsa de Valores
  - Caixinhas
- Consultar histórico de investimentos.
- Simular rendimento com taxa fixa e tempo definido.

### 📜 Transações
- Registro detalhado de todas as operações.
- Comprovante com:
  - Data e hora
  - Tipo da transação
  - Descrição
  - Valor

---

## 🗂 Estrutura do Projeto

```bash
📦 BancoDigital  
 ┣ 📜 Main.java  
 ┣ 📜 InterfaceBanco.java  
 ┣ 📜 Usuario.java  
 ┣ 📜 Carteira.java  
 ┣ 📜 Cartao.java  
 ┣ 📜 Investimento.java  
 ┣ 📜 Transacao.java  
 ┣ 📜 Compra.java  
 ┣ 📜 BankService.java (enum para serviços do banco)  
 ┗ 📜 utils/ (pacote opcional para classes auxiliares)  
 ```
 ---
 
## 🏦 Exemplo de Fluxo

1. Usuário cria uma conta informando **CPF, nome, data de nascimento e senha**.  
2. Retorna para o **menu inicial** e faz login.  
3. Escolhe a opção **Carteira** e realiza um **depósito**.  
4. Em seguida, entra na área de **Cartões** e adiciona um novo cartão.  
5. Faz uma compra parcelada no cartão.  
6. Vai até a **Carteira** e paga a fatura do cartão.  
7. Aplica parte do saldo em **Poupança**.  
8. Consulta o **histórico de transações** e obtém um comprovante formatado.  

---

## 📚 Conceitos Exercitados

- Programação Orientada a Objetos (POO)
- Herança, polimorfismo e encapsulamento
- Uso de `List`, `Map` e `Enum`
- Manipulação de datas (`LocalDate` e `LocalDateTime`)
- Estruturação de menus interativos
- Boas práticas de organização em múltiplas classes

---

## 🚀 Melhorias Futuras

- Implementar persistência de dados (salvar usuários em arquivo ou banco de dados).
- Criar testes unitários com **JUnit**.
- Melhorar a segurança (ex: criptografar senhas).
- Adicionar interface gráfica (Swing ou JavaFX).
- Implementar API REST com Spring Boot.

---

## 📄 Licença

Este projeto é de uso **educacional e livre**.  
Você pode modificar, distribuir e utilizar o código sem restrições.

---
