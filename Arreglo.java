public class Arreglo {

    public static void main(String[] args) {
        int [] arreglito = { 1,20,3,4,5,6,7,8,9,20};
        int suma = 0;

        for (int num : arreglito) {
            suma +=num;
        }

        double promedio = (double)suma/arreglito.length;
        System.out.println("El promedio del arreglo es: " + promedio);
    }
    
}