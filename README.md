💰 **Projeto Cofrinho Eletrônico (Java)**

Sistema desenvolvido para consolidar conhecimentos em **Programação Orientada a Objetos (POO)**, simulando o gerenciamento de moedas de diferentes nacionalidades.

🚀 **Sobre o Projeto**

O objetivo principal é gerenciar um cofrinho virtual onde o usuário pode interagir através de um menu para adicionar moedas, remover itens específicos, listar o conteúdo atual e verificar o valor total convertido para a moeda local (Real).

🧠 Conceitos de POO Aplicados

Herança: Utilizada para criar uma estrutura onde Real, Dolar e Euro herdam características da classe mãe Moeda.

Polimorfismo: Implementado na conversão de valores, onde cada tipo de moeda sabe como se "converter" para Real, permitindo que o Cofrinho processe todas de forma genérica.

Classes Abstratas: A classe Moeda define o contrato que todas as moedas devem seguir, mas não pode ser instanciada diretamente.

Coleções (ArrayList): Uso de listas dinâmicas para armazenar e manipular os objetos de moedas de forma eficiente.

🧪 **Qualidade e Testes (QA)**

Um ponto crucial do desenvolvimento foi a etapa de QA (Quality Assurance), onde focamos na robustez do sistema:

Validação de Inputs: Testes manuais exaustivos foram realizados no menu para garantir que entradas de dados (como valores negativos ou opções inexistentes) fossem tratadas adequadamente.

Simulação de Fluxo: Testamos o ciclo completo: Inserção -> Listagem -> Remoção -> Cálculo Total, garantindo que o saldo final estivesse sempre correto após manipulações manuais.

🛠️ **Tecnologias**

Linguagem: Java 

IDE: Eclipse / VS Code

Versionamento: Git & GitHub



