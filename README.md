Atividade da disciplina de Padrões de Projeto – Decorator  
O projeto desenvolvido aplica o padrão Decorator em um cenário de cafeteria. A ideia central é demonstrar como diferentes ingredientes podem ser adicionados a uma bebida de forma flexível e desacoplada, sem que seja necessário criar subclasses para cada combinação possível.

No modelo proposto, a bebida base (Café) é representada por uma classe que implementa a interface Bebida. Os ingredientes adicionais (Leite, Chocolate e Chantilly) são implementados como decoradores, cada um responsável por incrementar o custo e a descrição da bebida. 
Assim, é possível compor dinamicamente diferentes variações, como “Café com leite e chocolate”, sem alterar a estrutura original.

Escolhi a cafeteria como cenário para essa atividade porque ela possui diversas combinações de bebidas que compartilham uma estrutura comum, o que torna o uso do Decorator ideal para organizar e expandir o sistema. 
Esse padrão permite que novas opções sejam adicionadas facilmente, mantendo o código simples, reutilizável e aberto para extensão.

Diagrama UML - https://drive.google.com/file/d/1-29POmm3-4xSuG-Ctm967TULQMvTc6eQ/view?usp=sharing
