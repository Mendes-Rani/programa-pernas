/** Programa para classificar um animal de acordo com o número de pernas que ele tem.
 * O programa deve solicitar ao usuário o número de pernas do animal e, em seguida, usar uma estrutura de múltiplas escolhas (switch) para determinar a classificação do animal com base no número de pernas.
 * As classificações podem ser as seguintes: "Saci" para 1 perna, "Bípede" para 2 pernas, "Quadrúpede" para 4 pernas, "Aranha" para 6 ou 8 pernas, e "ET" para qualquer outro número de pernas.
 * @author Rani Mendes
 * @version 1.0
 */
package com.ranimendes.multiplasescolhas;

import java.util.Scanner;

public class PernasMultiplasEscolhas {
    public static void main(String[] args) {

        // Criar um objeto Scanner para ler a entrada do usuário
        Scanner teclado = new Scanner(System.in);

        // Solicitar ao usuário o número de pernas do animal
        System.out.println("Quantas pernas tem o animal?");

        // Ler o número de pernas do animal
        int pernas = teclado.nextInt();

        // Fechar o Scanner para evitar vazamento de recursos
        teclado.close();

        // Variável para armazenar a classificação do animal
        String tipo;

        // Usar uma estrutura de múltiplas escolhas (switch) para determinar a classificação do animal com base no número de pernas
        switch (pernas){
            case 1: // O comando case é usado para comparar o valor da variável "pernas" com um valor específico (neste caso, 1). Se a comparação for verdadeira, o código dentro desse case será executado.
                tipo = "Saci";
                break; // O comando break é usado para sair do switch após encontrar a correspondência correta. Sem o break, o programa continuaria a executar os casos seguintes, o que não é desejado neste contexto.

            case 2: // Se o número de pernas for 2, a variável "tipo" é atribuída com o valor "Bípede". O break é usado para sair do switch após essa correspondência ser encontrada.
                tipo = "Bípede";
                break;

            case 4: // Se o número de pernas for 4, a variável "tipo" é atribuída com o valor "Quadrúpede". O break é usado para sair do switch após essa correspondência ser encontrada.
                tipo = "Quadrúpede";
                break;

            case 6, 8: // Se o número de pernas for 6 ou 8, a variável "tipo" é atribuída com o valor "Aranha". O break é usado para sair do switch após essa correspondência ser encontrada.
                tipo = "Aranha";
                break;

            default: // O comando default é usado para lidar com qualquer valor de "pernas" que não corresponda a nenhum dos casos anteriores. Se o número de pernas não for 1, 2, 4, 6 ou 8, a variável "tipo" é atribuída com o valor "ET".
                tipo = "ET";
        }

        // Imprimir a classificação do animal com base no número de pernas
        System.out.print("O animal é do tipo: " + tipo);
    }
}
