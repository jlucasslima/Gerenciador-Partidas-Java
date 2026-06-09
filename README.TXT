------------------------------------------------------------------------
Este é o arquivo README do projeto "Gerenciador da Copa do Mundo".
Ele documenta a aplicação desenvolvida para a disciplina de Laboratório
de Estruturas Dinâmicas (LED) do curso de Ciência da Computação da PUC-SP.
------------------------------------------------------------------------

TÍTULO DO PROJETO: Gerenciador da Copa do Mundo (TAD Lista Duplamente Ligada)

OBJETIVO DO PROJETO: 
Implementar uma aplicação robusta com Interface Gráfica (GUI) em Java (Swing) para o cadastro e gerenciamento de partidas da Copa do Mundo. O núcleo do projeto visa demonstrar o domínio sobre Estruturas de Dados, utilizando obrigatoriamente a TAD Lista Duplamente Ligada (fornecida pelo Prof. Julio Arakaki) para armazenamento em memória, inserção, remoção (Undo) e navegação explícita através de ponteiros de nós.

VERSÃO ou DATA: 
Versão 4.1 (Junho de 2026)

COMO INICIAR O PROJETO:
1. Abra o projeto na IDE BlueJ (ou qualquer outra IDE compatível com Java).
2. Certifique-se de que todas as classes dos pacotes (controle, eds.listaDuplamenteLigada, excecoes, gui e modelo) estejam compiladas.
3. Na raiz do projeto, clique com o botão direito na classe `Main` e selecione `void main(String[] args)`.

AUTORES:
João Lucas, Pedro Chagas, Eduardo Avancini e Isabela Nicola.

INSTRUÇÕES PARA O USUÁRIO:
- Cadastro: Preencha os campos de texto no painel superior (Data, Seleções, Placar e Estádio) e clique em "Cadastrar Partida". O sistema possui tratamento de exceções (validação de IO) para impedir gols negativos, letras no lugar de números ou campos obrigatórios vazios.
- Tabela Visual: As partidas cadastradas são exibidas em tempo real na JTable central.
- Desfazer (Undo): O botão "Desfazer Último" remove o último nó inserido na Lista Duplamente Ligada.
- Navegador de Partidas: No painel inferior, o usuário pode viajar pela memória da estrutura de dados clicando em "Partida Anterior" e "Próxima Partida", provando o funcionamento bidirecional da lista através dos métodos getProximo() e getAnterior().