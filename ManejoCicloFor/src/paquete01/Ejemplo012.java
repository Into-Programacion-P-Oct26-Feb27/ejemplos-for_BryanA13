/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String cadena = "";
        int suma = 0;

        cadena = String.format("%sCiclo con incremente de contador de 5 en 5:\n",
                cadena);

        for (int i = 0; i < 10; i += 5) {
            cadena = String.format("%s%d\n", cadena, i);
            suma = suma + i;
        }

        cadena = String.format("%sLa suma de los valores es:%d\n",
                cadena, suma);

        cadena = String.format("%sCiclo con incremente de contador de 3 en 3:\n",
                cadena);

        for (int i = 0; i < 10; i += 3) {
            cadena = String.format("%s%d\n",cadena, i);
            suma = suma + i;
        }

        cadena = String.format("%sLa suma de los valores es:%d\n",
                cadena, suma);

        System.out.printf("%s", cadena);
    }

}
