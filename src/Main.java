import com.util.Pessoa;

import java.util.HashSet;
import java.util.Set;

public class Main{

    public static void main(String[] args) {

        Set<Pessoa> pessoas = new HashSet<>();
        //Criando instancias de Pessoa
        Pessoa pessoa1 = new Pessoa("Lucas", 23);
        Pessoa pessoa2 = new Pessoa("Ana", 22);
        Pessoa pessoa3 = new Pessoa("Jose", 31);
        Pessoa pessoa4 = new Pessoa("Lucas", 23);
        Pessoa pessoa5 = new Pessoa("Pedro", 18);
        Pessoa pessoa6 = new Pessoa("Gabriela", 24);
        Pessoa pessoa7 = new Pessoa("Ana", 22);

        //Adicionando no set
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);
        pessoas.add(pessoa4);
        pessoas.add(pessoa5);
        pessoas.add(pessoa6);
        pessoas.add(pessoa7);

        //Mostrando quantas pessoas ficaram no conjunto final
        System.out.println(pessoas.size());
        //Imprimindo dados
        for (Pessoa p : pessoas){
            System.out.println(p);
        }

        System.out.println();

        System.out.println("Foram inseridos 7 objetos do tipo Pessoa na estrutura de dados set.\n" +
                        "Porem, quando imprimimos o tamanho da coleção set, o valor exibido é 5.\n" +
                        "Isso se da devido termos sobrescrito os métodos equals() e hashCode() para que duas pessoas com o mesmo nome e idade sejam consideradas iguais.\n" +
                        "Desas forma, as  pessoas 1 e 4, assim como as pessoas 2 e 7 tem os mesmos dados e, por isso eles não são adicionados ao Set e nem são impressas no console durante a iteração com o for"
                );
    }

}