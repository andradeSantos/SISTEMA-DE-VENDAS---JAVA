# SISTEMA-DE-VENDAS---JAVA
Este projeto implementa um sistema de vendas com controle de autenticação de usuários, desenvolvido com base em princípios de Programação Orientada a Objetos (POO). O sistema permite cadastrar produtos, registrar vendas, gerar relatórios e controlar o acesso por meio de autenticação de usuários.

#ENUNCIADO 

Projeto - Sistema de Vendas com Autenticação

Você foi contratado para desenvolver um sistema de vendas que permita a 
autenticação de usuários. O sistema deve ser capaz de cadastrar produtos, realizar 
vendas, exibir relatório de vendas e permitir o acesso apenas a usuários 
autenticados. 

Considere as seguintes classes: 

Classe Produto: 

Atributos: 
codigo (int): o código do produto. 
nome (String): o nome do produto. 
preco (double): o preço unitário do produto. 

Métodos: 

Construtor: recebe o código, nome e preço do produto e inicializa os atributos 
correspondentes. 
getCodigo(): retorna o código do produto. 
getNome(): retorna o nome do produto. 
getPreco(): retorna o preço unitário do produto. 

Classe Venda: 

Atributos: 
produto (Produto): o produto vendido. 
quantidade (int): a quantidade vendida. 

Métodos: 

Construtor: recebe o produto e a quantidade vendida e inicializa os atributos 
correspondentes. 
getProduto(): retorna o produto vendido. 
getQuantidade(): retorna a quantidade vendida. 
getValorTotal(): calcula e retorna o valor total da venda (quantidade * preço 
unitário). 

Classe Usuario: 

Atributos: 
usuario (String): o nome de usuário do usuário. 
senha (String): a senha do usuário.

Métodos: 

Construtor: recebe o nome de usuário e a senha e inicializa os atributos 
correspondentes. 
getUsuario(): retorna o nome de usuário. 
getSenha(): retorna a senha. 

Classe SistemaVendas: 

Atributos: 

produtos (array de Produto): um array para armazenar os produtos cadastrados no 
sistema. 
vendas (array de Venda): um array para armazenar as vendas realizadas. 
usuarios (array de Usuario): um array para armazenar os usuários cadastrados no 
sistema. 
totalProdutos (int): o total de produtos cadastrados. 
totalVendas (int): o total de vendas realizadas. 
totalUsuarios (int): o total de usuários cadastrados. 
MAX_PRODUTOS (int): a capacidade máxima de produtos que o sistema suporta. 
MAX_VENDAS (int): a capacidade máxima de vendas que o sistema suporta. 
MAX_USUARIOS (int): a capacidade máxima de usuários que o sistema suporta. 

Métodos: 

Construtor: inicializa os arrays e totais como zero. 
cadastrarProduto(codigo, nome, preco): cria um novo objeto da classe Produto 
com os parâmetros fornecidos e o adiciona ao array de produtos. Caso a 
capacidade máxima tenha sido atingida, exibe uma mensagem de erro. 
realizarVenda(produto, quantidade): cria um novo objeto da classe Venda com o 
produto e a quantidade fornecidos e o adiciona ao array de vendas. Atualiza o 
estoque do produto. Exibe uma mensagem de sucesso ou erro, caso o produto não 
seja encontrado ou não haja estoque suficiente. 
exibirRelatorioVendas(): exibe na tela um relatório com as vendas realizadas, 
incluindo o nome do produto, a quantidade vendida e o valor total da venda. 
cadastrarUsuario(usuario, senha): cria um novo objeto da classe Usuario com o 
nome de usuário e senha fornecidos e o adiciona ao array de usuários. Caso a 
capacidade máxima tenha sido atingida, exibe uma mensagem de erro. 
autenticarUsuario(usuario, senha): verifica se o usuário e a senha fornecidos 
correspondem a um usuário válido. Retorna true se a autenticação for bem
sucedida e false caso contrário. 

Seu objetivo é implementar as classes e os métodos descritos acima, bem como 
um programa principal para testar o sistema. Nesse programa principal, você deve 
realizar as seguintes ações: 
Criar um objeto da classe SistemaVendas. 
Cadastrar alguns produtos no sistema. 
Cadastrar alguns usuários no sistema. 
Realizar algumas vendas. 
Exibir o relatório de vendas. 
Autenticar um usuário e exibir uma mensagem de sucesso ou erro. 


