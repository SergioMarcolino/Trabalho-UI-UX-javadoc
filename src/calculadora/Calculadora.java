package calculadora;

/**
 * <p><strong>Projeto Calculadora</strong></p>
 *
 * <p>Esta classe formata operações matemáticas com soma, subtração, multiplicação
 * e divisão, além de um método principal que seleciona a operação
 * desejada com base em um operador informato pelo usuário</p>
 * <p>Esse projeto é utilizado para demosntrar:</p>
 * <ul>
 *     <li>Técnicas de revisão estática (caixa branca)</li>
 *     <li>Técnicas de revisão (caixa branca)</li>
 *     <li>Aplicação de rerfaturação de código java</li>
 *     <li>Documentação com JavaDoc</li>
 * </ul>
 *
 * <p>Após a refaturação os métodos dessa classe são <strong>métodos puros</strong>,
 * com efeitos colaterais, permitindo maior legibilidade e facilitando testes unitários </p>
 *
 * @author Sergio Marcolino
 * @version 1.1
 */

public class Calculadora {

    /**
     *<p> Soma dos numeros inteiros</p>
     *
     * @param a primeiro operando
     * @param b segundo operando
     * @return o resultado da soma de (@code a) e (@code b)
     */
    public int somar(int a, int b) {
        return a + b;
    }

    /**
     * <p> Subtração dos numeros inteiros</p>
     *
     * @param a primeiro operando
     * @param b segundo operando
     * @return o resultado da subtração de (@code a) e (@code b)
     */
    public int subtrair(int a, int b){

        return a - b;
    }

    /**
     * <p>Multiplicador dos numeros inteiros</p>
     *
     * @param a primeiro operando
     * @param b segundo operando
     * @return o resultado da multiplicação de (@code a) e (@code b)
     */
    public int multiplicar(int a, int b){
        return a * b;
    }

    /**
     * <p>Divisão dos numeros inteiros</p>
     *
     * @param a prmeiro operando
     * @param b segundo operando
     * @return o resultado da  divisão de (@code a ) e (@ code b)
     */
    public int dividir (int a, int b) {
        return a / b;
    }

    /**
     *<p>Executa a operação matematica solicitada com base no operador informado.</p>
     *
     *<p>Operadores aceitos</p>
     *<ul>
     *     <li>"+": Soma</li>
     *     <li>"-": Subtração</li>
     *     <li>"*": multiplicação</li>
     *     <li>"/": Divisão</li>
     *</ul>
     *
     * <p>Qualquer operador invalido resulta em exeção</p>
     *
     * @param a primeiro operando
     * @param b, segundo operando
     * @param operador simbolo de operação desejada
     * @return o resultado da operação correspondente ao operador informado
     *
     * @throws IllegalArgumentException se operador nao for simbolo valido
     */
    public int calcular(int a, int b, String operador) {
        return switch (operador) {
            case "+" -> somar(a, b);
            case "-" -> subtrair(a, b);
            case "*" -> multiplicar(a, b);
            case "/" -> dividir(a, b);
            default -> throw new IllegalArgumentException("Operador invalido" + operador);
        };
    }
}
