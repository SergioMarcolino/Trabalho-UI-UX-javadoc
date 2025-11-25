package calculadora;

/**
 * <p><strong>Projeto Calculadora: classe para testes</strong></p>
 *
 * <p>Essa claase é focada para testes da classe <strong>Calculadora</strong> nele está sendo
 * testados a função calc, com os diferentes operadores</p>
 * @author sergio marcolino
 * @version 1.1
 */

public class TesteCalculadora {
    public static void main(String[] args) {
        /**
         * <p>instância da classe Calculadora como calc </p>
         */
        Calculadora calc = new Calculadora();

        /**<p>Teste da função calc com os operadores:</p>
         * <ul>
         *     <li>Operador "+" com valores a = 2, b = 3 com resultado esperado 5</li>
         *     <li>Operador "-" com valores a = 10, b = 4 com resultado esperado  6</li>
         *     <li>Operador "*" com valores a = 3, b = 5 com resultaod esperado 15</li>
         *     <li>Operador "/" com valores a = 8, b = 2 com resultado esperado 4</li>
         * </ul>
         *
         * @param a primeiro operando
         * @param b segundo operando
         * @param operador operador
         */
        System.out.println(calc.calcular(2,3, "+"));
        System.out.println(calc.calcular(10,4,"-"));
        System.out.println(calc.calcular(3,5,"*"));
        System.out.println(calc.calcular(8,2,"/"));

        /**
         * <p> Tratamentos de exceções </p>
         *
         * <p>tratamento de exceção de divisão por 0, captura pelo try e tratamento pelo catch</p>
         * @param a primeiro operando recebendo valor 8
         * @param b segundo operando recebden valor 0, gatilho da exception por 0
         * @param operador / operador de divisão
         * @return retorno  exception de divisão por 0
         */
        try {
            System.out.println(calc.calcular(8,0,"/"));

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        /**
         * <p> Tratamento de exception de valor invalido, captura pelo try e ratamento pelo catch</p>
         * @param a primeiro operando recebendo 5
         * @param b segundo operando recebden valor 5
         * @param operador recebendo valor "x", gatilho da exception
         *@return retorno  exception de valor invalido
         */
        try{
            System.out.println(calc.calcular(5,5,"x"));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
