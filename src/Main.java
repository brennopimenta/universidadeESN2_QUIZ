import java.util.ArrayList;
import java.util.List;

public class Main {

    // Dados exibidos no cabeçalho do sistema
    private static final String NOME_ALUNO = "Gabriel Carlos Dias Lourenço";
    private static final String NOME_PROFESSOR = "Brenno Pimenta";
    private static final String NOME_FACULDADE = "UNIFAN - Centro Universitário Alfredo Nasser";
    private static final String LINHA = "==================================================";

    // Método principal: executa o quiz do início ao fim
    public static void main(String[] args) {
        // Cria a lista com as 15 questões do quiz
        List<Questao> questoes = criarQuestoes();

        exibirCabecalho();

        // Contador de respostas corretas
        int acertos = 0;

        // Percorre todas as questões, exibindo cada uma e lendo a resposta do usuário
        for (int i = 0; i < questoes.size(); i++) {
            Questao questao = questoes.get(i);

            System.out.println("Questão " + (i + 1) + " de " + questoes.size());
            questao.escrevaQuestao();

            String resposta = questao.leiaResposta();

            // Verifica a resposta e soma um acerto quando estiver correta
            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        exibirResultado(acertos, questoes.size());
    }

    // Exibe o cabeçalho com o nome do aluno, do professor e da faculdade
    private static void exibirCabecalho() {
        System.out.println(LINHA);
        System.out.println("            QUIZ - PROGRAMAÇÃO EM JAVA");
        System.out.println(LINHA);
        System.out.println("Aluno: " + NOME_ALUNO);
        System.out.println("Professor: " + NOME_PROFESSOR);
        System.out.println("Faculdade: " + NOME_FACULDADE);
        System.out.println(LINHA);
        System.out.println();
    }

    // Exibe o total de acertos, a porcentagem (2 casas decimais) e a mensagem de agradecimento
    private static void exibirResultado(int acertos, int total) {
        // Calcula a porcentagem de acertos em relação ao total de questões
        double porcentagem = (acertos * 100.0) / total;

        System.out.println(LINHA);
        System.out.println("                  RESULTADO FINAL");
        System.out.println(LINHA);
        System.out.println("Acertos: " + acertos + " de " + total);
        System.out.printf("Porcentagem de acertos: %.2f%%%n", porcentagem);
        System.out.println(LINHA);
        System.out.println("Obrigado por participar do Quiz!");
        System.out.println(LINHA);
    }

    // Cria um objeto Questao preenchendo o enunciado, as 5 alternativas e a letra correta
    private static Questao criarQuestao(String pergunta, String a, String b, String c, String d, String e, String correta) {
        Questao questao = new Questao();
        questao.pergunta = pergunta;
        questao.opcaoA = "A) " + a;
        questao.opcaoB = "B) " + b;
        questao.opcaoC = "C) " + c;
        questao.opcaoD = "D) " + d;
        questao.opcaoE = "E) " + e;
        questao.correta = correta;
        return questao;
    }

    // Monta a lista (ArrayList) com as 15 questões sobre programação em Java
    private static List<Questao> criarQuestoes() {
        List<Questao> questoes = new ArrayList<>();

        questoes.add(criarQuestao(
                "Qual palavra-chave é usada para criar um objeto em Java?",
                "class", "new", "this", "static", "void", "B"));

        questoes.add(criarQuestao(
                "Qual tipo primitivo armazena os valores verdadeiro ou falso?",
                "int", "char", "boolean", "String", "double", "C"));

        questoes.add(criarQuestao(
                "Qual método é o ponto de entrada de um programa Java?",
                "start()", "run()", "init()", "main()", "execute()", "D"));

        questoes.add(criarQuestao(
                "Qual classe é usada para ler dados digitados no console?",
                "Scanner", "Keyboard", "InputData", "Leitor", "Teclado", "A"));

        questoes.add(criarQuestao(
                "Qual estrutura de repetição executa o bloco pelo menos uma vez?",
                "for", "while", "do-while", "for-each", "switch", "C"));

        questoes.add(criarQuestao(
                "Qual estrutura permite tamanho dinâmico e acesso por índice?",
                "int[]", "String", "char", "boolean", "ArrayList", "E"));

        questoes.add(criarQuestao(
                "Qual operador compara a igualdade entre dois valores primitivos?",
                "==", "=", "!=", "equals", "=>", "A"));

        questoes.add(criarQuestao(
                "Qual modificador restringe o acesso apenas à própria classe?",
                "public", "protected", "default", "private", "static", "D"));

        questoes.add(criarQuestao(
                "Qual método do ArrayList retorna a quantidade de elementos?",
                "length()", "size()", "count()", "total()", "lenght()", "B"));

        questoes.add(criarQuestao(
                "Qual é o índice do primeiro elemento de um array em Java?",
                "1", "-1", "Depende do tamanho do array", "10", "0", "E"));

        questoes.add(criarQuestao(
                "O que é encapsulamento na Programação Orientada a Objetos?",
                "Herdar atributos de outra classe",
                "Proteger os atributos da classe controlando o acesso por métodos",
                "Criar vários métodos com o mesmo nome",
                "Converter um tipo de dado em outro",
                "Repetir um bloco de código várias vezes", "B"));

        questoes.add(criarQuestao(
                "Qual palavra-chave indica que uma classe herda de outra?",
                "implements", "inherits", "extends", "super", "import", "C"));

        questoes.add(criarQuestao(
                "Qual comando encerra um laço e continua a execução logo após ele?",
                "continue", "return", "exit", "stop", "break", "E"));

        questoes.add(criarQuestao(
                "Qual é o resultado da expressão 10 % 3 em Java?",
                "1", "3", "3.33", "0", "30", "A"));

        questoes.add(criarQuestao(
                "Qual método converte uma String em um número inteiro?",
                "String.toInt()", "Math.toInteger()", "Integer.parseInt()", "Integer.valueString()", "parse.Int()", "C"));

        return questoes;
    }
}
