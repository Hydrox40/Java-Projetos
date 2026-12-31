# Agenda de contatos

- Projeto simples implementado em Java com o intuito de evoluir mais em conhecimento da linguagem e em programação e arquitetura;
- Este projeto consiste em uma agenda de contatos que adiciona, lista todos os contatos, faz busca, remove, edita e também salva os contatos;

## Funcionalidades

- Adicionar contato;
- Listar todos os contatos;
- Realizar busca com um nome e mostrar se ele está ou não na agenda;
- Listar os dados do contato número (obrigatório) e e-mail (opcional);
- Realizar a edição dos dados do contato;
- Deletar algum contato;
- Salvar os dados do contato após sair do programa;

## Regras

- Obrigatório possuir nome;
- Não é permitido adicionar dois contatos com o mesmo nome. Ex: 'Pedro' e 'pedro'; 
- Obrigatório possuir o 1° telefone;
- Telefones são digitados no seguinte formato: "DDD+9+número", 11 dígitos de números sem espaço. Ex: '11981472279';
- 2° telefone e e-mail são opcionais;
- O e-mail obedece o limite de 50 caracteres para serem digitados. 

## Como rodar

1. JDK: Oracle Open JDK 26.0.2;
2. Classe a ser executada: Main;
3. Onde os contatos são salvos: contato.txt;
4. Se o usuário clicar em "Run" e no meio do programa clicar em "Stop" as alterações que ele estava fazendo serão perdidas, somente permanecerão os contatos salvos anteriormente;

## Como testar

- AgendaTest: possui três testes, um invalidando o nome se estiver em branco, o segundo invalidando nomes iguais e o terceiro invalidando o nome que não foi adicionado para contato;
- É preciso deixar o assert ativo para que os testes aconteçam corretamente;
- Ative eles em Run > Edit Configurations > Modify Options > Add VM Options e digite -ea no VM Options;
- JUnitTest: remover um contato que não existe devolve false;
- Se o @Test estiver vermelho, importe o JUnit 5 ao classpath para que o teste possa ser realizado; 
