package ejercicio313;

/**
 * Ejercicio 3.13
 * fecha de entrega: 27/11/2025
 * @author Emmanuel Ponce Humildad
 */
public class Ejercicio313 
{
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {

        OperacionesAlgebraicas op = new OperacionesAlgebraicas();

        int sumaInt2 = op.sumaDeNumeros(5, 3);
        double sumaDouble2 = op.sumaDeNumeros(2.5, 4.7);

        int sumaInt3 = op.sumaDeNumeros(1, 2, 3);
        double sumaDouble3 = op.sumaDeNumeros(1.1, 2.2, 3.3);

        System.out.println("Suma de 2 enteros (5 + 3): " + sumaInt2);
        System.out.println("Suma de 2 doubles (2.5 + 4.7): " + sumaDouble2);
        System.out.println("Suma de 3 enteros (1 + 2 + 3): " + sumaInt3);
        System.out.println("Suma de 3 doubles (1.1 + 2.2 + 3.3): " + sumaDouble3);
    }

    
}
