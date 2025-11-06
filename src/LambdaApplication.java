import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

interface OperacaoMatematica {
    int calcular(int a, int b);
}

interface ManipuladorString {
    String manipular(String str);
}
public class LambdaApplication {
    public static void main(String[] args) {
        //Operações matemáticas

        OperacaoMatematica soma = new OperacaoMatematica() {
            @Override
            public int calcular(int a, int b) {
                return a + b;
            }
        };
        System.out.println("Soma sem função lambda: " + soma.calcular(6, 3));

        OperacaoMatematica somaFL = (a, b) -> a + b;
        System.out.println("Soma com função lambda: " + somaFL.calcular(6, 3));

        OperacaoMatematica multiplicacao = (a, b) -> a * b;
        System.out.println("Multiplicação com função lambda: " + multiplicacao.calcular(6, 3));

        //Manipulação de String

        ManipuladorString maiuscula = new ManipuladorString() {
            @Override
            public String manipular(String str) {
                return str.toUpperCase(Locale.ROOT);
            }
        };
        System.out.println("Manipulação de String sem Lambda: " + maiuscula.manipular("GTA VI"));

        ManipuladorString maiusculaFL = str -> str.toUpperCase(Locale.ROOT);
        System.out.println("Manipulação de String com Lambda: " + maiusculaFL.manipular("GTA VI"));

        //Usando filter

        List<String> palavras = Arrays.asList("Cauãaa", "Lindo", "Gostoso", "Sexyyy");
        List<String> palavrasFiltradas = new ArrayList<>();
        for (String palavra : palavras) {
            if (palavra.length() > 5) {
                palavrasFiltradas.add(palavra);
            }
        }
        System.out.println("Palavras com mais de 5 letras sem função Lambda: " + palavrasFiltradas);

        List<String> palavrasFiltradasFL = palavras.stream().filter(palavra -> palavra.length() > 5).toList();
        System.out.println("Palavras com mais de 5 letras com função Lambda: " + palavrasFiltradasFL);
        //Filtros com objetos

        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Alice", 25),
                new Pessoa("Saphira", 19),
                new Pessoa("Duda", 22)
        );

        List<String> nomes = pessoas.stream().map(pessoa -> pessoa.getNome()).toList();
        List<Integer> idade = pessoas.stream().map(Pessoa::getIdade).toList();
        System.out.println("Lista de nomes: "+nomes +" e lista de idades: "+idade);
    }
}