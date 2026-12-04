# BiblioTech
​
Sistema de emprestimo de livros para a biblioteca do campus.
​
## 1. O projeto
​
O BiblioTech é um sistema que tem como finalidade facilitar o trabalho do biliotecário, e dos estudantes quando forem emprestar, devolver, reservar ou cadastrar livros.

## 2. Historias de usuario
​
| # | Historia de usuario |
|---|---|
| HU01 | Como leitor, quero consultar a disponibilidade de um livro, para saber se posso pega-lo emprestado sem ir ate o balcao. |
| HU02 | Como leitor, quero devolver um livro, para nao ficar com pendencia na biblioteca. |
| HU03 | Como bibliotecaria, quero registrar um emprestimo, para saber quem esta com cada exemplar. |
| HU04 | Como bibliotecaria, quero cadastrar um livro novo, para que ele possa ser encontrado no sistema. |
| HU05 | Como bibliotecaria, quero ver os emprestimos atrasados, para cobrar a devolucao. |

## 3. Requisitos
​
### Requisitos funcionais
​
| # | Requisito funcional | Veio da |
|---|---|---|
| RF01 | O sistema deve permitir que a bibliotecaria cadastre um livro no acervo. | HU04 |
| RF02 | O sistema deve permitir que a bibliotecaria cadastre um leitor. | regra de acesso: so quem tem cadastro leva livro |
| RF03 | O sistema deve permitir que o leitor consulte a disponibilidade de um livro. | HU01 |
| RF04 | O sistema deve permitir que a bibliotecaria registre a devolucao de um livro. | HU02 |
| RF05 | O sistema deve permitir que a bibliotecaria registre o emprestimo de um livro. | HU03 |
| RF06 | O sistema deve permitir que a bibliotecaria visualize os emprestimos atrasados | HU05 |
​
### Requisitos nao funcionais
​
| # | Requisito nao funcional |
|---|---|
| RNF01 | A consulta de disponibilidade deve responder em menos de 3 segundos. |
| RNF02 | Somente usuarios identificados como bibliotecarios podem alterar o acervo. |

## 4. Diagramas (feitos em APS)
​
### Casos de uso
​
![Diagrama de casos de uso do BiblioTech](docs/casos-de-uso.svg)
​
### Classes
​
![Diagrama de classes do BiblioTech](docs/classes.svg)

## 5. O que o codigo devolveu ao diagrama (aula 37)

- Livro ganhou o atributo disponivel: boolean, porque estaDisponivel() precisa guardar o estado.
- Leitor ganhou livrosEmMaos: int, porque podePegarEmprestado() compara com o limite.

## 5.1. Classe que o código pediu ao diagrama (aula 39)

- O código do BilioTech pediu uma sexta classe ao diagrama: Biblioteca.java.
- Ela contém as listas dos livros, leitores e emprestimos em um só lugar, facilitando o manuseio dessas informações.

## 6. Como executar

No Codespace, dentro da pasta 'bibliotech':

'''
javac *.java
java TesteRequisitos
java TelaBiblioteca
'''

'TesteRequisitos confere os requisitos no terminal. 'TelaBiblioteca' abre a janela na area de trabalho do Codespace (porta 6080).

## 7. Requisitos e verificacoes

| # | Onde esta no codigo | Como verifico |
|---|---|---|
| RF01 | 'Biblioteca.cadastrarLivro()' | TesteRequisitos: 1 verificacao RF01 |
| RF02 | 'Biblioteca.cadastrarLeitor()' | TesteRequitos: 1 verificacao RF02 |
| RF03 | 'Biblioteca.buscarLivro()' e 'Livro.estaDisponivel()'; area do acervo na janela | TesteRequisitos: 2 vericacoes RF03 |
| RF04 | 'Biblioteca.devolver()', que chama 'Emprestimo.registrarDevolucao()'; botao Devolver | TesteRequisitos: 3 verificacoes RF04 |
| RF05 | 'Biblioteca.emprestar()', que chama 'Emprestimo.realizarEmprestimo()'; botao Emprestar | TesteRequisitos: 5 verificacoes RF05 |
| RF06 | 'Biblioteca.emprestimosAtrasados()', que chama'Emprestimo.estaAtrasado()' | TesteRequisitos: 3 verificacoes RF06 |

## 8. O que o BiblioTech ainda nao faz

- RNF02: qualquer pessoa que abre a janela pode emprestar e devolver; nao ha login de biliotecario.
- Cadastrar livro e leitor pela janela: hoje o cadastro esta no 'main' de 'TelaBiblioteca'.
- Guardar os dados: ao fechar o programa, os emprestimos se perdem.

## 9. Persistência de Dados

Banco de Dados: 'bibliotech'
Tabela: 'livros'

Classe 'Conexao': É a classe responsável por estabelecer a comunicação entre o Java e o MariaDB.

Classe 'LivroDAO': É a classe responsável por preparar e executar os comandos SQL.

Métodos implementados:
1. 'adicionarLivro' - adiciona um livro à tabela 'livros'.
2. 'atualizarLivro' - atualiza os dados de um livro já cadastrado.
3. 'excluirLivro' - exclui um livro usando seu id como base.

Como executar?
No Codespace dentro da pasta 'bibliotech/'
1. Configure as variáveis de ambiente:
- ''' export DB_USER=bibliotech '''
- ''' read -rs -p "Senha do banco: " DB_PASSWORD '''
- (digite sua senha)
- ''' export DB_PASSWORD '''
2. Compile os arquivos do teste que queira fazer:
- Teste de Conexão: ''' javac -cp ".:lib/*" TesteConexao.java '''
- Teste de Persistência: ''' javac -cp ".:lib/*" TesteLivroDAO
3. Execute os arquivos do respectivo teste:
- Teste de Conexão: ''' java -cp ".:lib/*" TesteConexao
- Teste de Persistência: ''' java -cp ".:lib/*" TesteLivroDAO
4. Confira os dados no banco:
- ''' mariadb -u bibliotech -p -h localhost bibliotech '''
- (digite sua senha)
- ''' SELECT * FROM livros; '''

## Banco de dados: como recriar

A estrutura esta em 'banco.sql'. No Codespace, dentro da pasta 'bibliotech':

'''
sudo service mariadb start
sudo mariadb < banco.sql
'''

O arquivo cria o banco 'bibliotech' e a tabela 'livros', ja com a coluna 'capa'. O usuario e a senha dele nao estao no arquivo: crie como na Aula 42 e informe pelas variaveis 'DB_USER' e 'DB_PASSWORD'.

## Correcoes da Aula 47

| # | Sintoma | Causa | Onde corrigi | Como verifico |
|---|---|---|---|---|
| P1 | livro lido do banco aparecia como emprestado | o construtor com 'id' nao iniciava 'disponivel' | 'Livro.java' | 'java -cp ".:lib/*" TesteCorrecoes' |
| P2 | 'ALTER TABLE' recusado, erro 1142 | o usuario 'bibliotech' nao pode mudar a estrutura | 'banco.sql', rodado como administrados | 'DESCRIBE livros;' |
| P3 | o cadastro com validacao nao compilava | a chamada mandava um 'Livro' e o DAO recebe titulo, autor e ano | 'TelaCadastroLivro.java' | botao Novo livro e 'TesteCorrecoes' |
| P4 | a busca dizia "Livro nao encontrado" com o banco parado | o DAO devolvia 'null' para dois motivos diferentes | 'LivroDAO.java' e 'TelaLivros.java' | parar o MariaDB e buscar |

## Leitores (Aula 48)

O cadastro de leitores passou a morar no banco. O caminho de um leitor, da tabela ate a janela:

| Camada | Arquivo | O que faz |
|---|---|---|
| tabela | `banco.sql` (tabela `leitores`) | guarda nome, matricula (sem repeticao) e limite de emprestimos |
| classe | `Leitor.java` | o leitor em Java, agora com o `id` que o banco deu |
| DAO | `LeitorDAO.java` | cadastra, busca por matricula, lista e exclui |
| regras | `ValidadorLeitor.java` | nome e matricula obrigatorios, limite de 1 a 5 |
| janela | `TelaLeitores.java` | formulario de cadastro e tabela dos leitores |
| teste | `TesteLeitores.java` | 7 verificacoes do RF02 contra o banco |

Para conferir:

```
sudo mariadb < banco.sql
javac -cp ".:lib/*" *.java
java -cp ".:lib/*" TesteLeitores
java -cp ".:lib/*" TelaLeitores
```

O que ainda falta: registrar emprestimo e devolucao no banco (hoje eles so existem na memoria, na `TelaBiblioteca`) e os relatorios.