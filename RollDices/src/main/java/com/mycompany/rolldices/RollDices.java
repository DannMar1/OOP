package com.mycompany.rolldices;
import java.util.Random;

public class RollDices {

    static int[] lanzarDados() {
        Random rand = new Random();
        int dice1 = rand.nextInt(6) + 1;
        int dice2 = rand.nextInt(6) + 1;
        return new int[]{dice1, dice2};
    }

    public static void main(String[] args) {

        int vidas = 5;
        int lanzamiento = 0;
        int totalPares = 0;
        int totalImpares = 0;
        int totalIguales = 0;
        int consecutivosIguales = 0;

        System.out.println(":::ROLLDICES GAME:::");
        System.out.println("Vidas iniciales: " + vidas);
        System.out.println();

        while (vidas > 0) {
            lanzamiento++;
            int[] dados = lanzarDados();
            int dice1 = dados[0];
            int dice2 = dados[1];
            int suma = dice1 + dice2;

            System.out.println("L" + lanzamiento + " = Dado1: " + dice1 + " | Dado2: " + dice2 + " | Suma: " + suma + " | Vidas: " + vidas);

            if (dice1 == dice2) {
                totalIguales++;
                consecutivosIguales++;

                if (dice1 == 6) {
                    vidas++;
                    System.out.println(" Par de SEIS! Ganas una vida extra. Vidas: " + vidas + "");
                }

                if (consecutivosIguales == 3) {
                    System.out.println();
                    System.out.println(":::YOU WIN:::");
                    break;
                }
            } else {
                consecutivosIguales = 0;
            }

            if (suma % 2 != 0) {
                totalImpares++;
                vidas--;
                System.out.println("Suma IMPAR. Pierdes una vida. Vidas restantes: " + vidas);

                if (vidas == 0) {
                    System.out.println();
                    System.out.println("GAME OVER");
                    break;
                }
            } else {
                totalPares++;
                System.out.println("Suma PAR. El juego continua.");
            }

            System.out.println();
        }

        System.out.println();
        System.out.println("INFORME FINAL:::");
        System.out.println("Numero total de lanzamientos  : " + lanzamiento);
        System.out.println("Total tiros con suma par      : " + totalPares);
        System.out.println("Total tiros con suma impar    : " + totalImpares);
        System.out.println("Total tiros con dados iguales : " + totalIguales);
    }
}
