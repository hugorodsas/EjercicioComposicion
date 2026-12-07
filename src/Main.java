public class Main {

    public static void main(String[] args) {
    //Hacemos el main con tres ordenadores distintos
        Ordenador ordenador1 = new Ordenador("Intel", "Core", 8);

        Ordenador ordenador2 = new Ordenador("ASUS", "ROG");

        Ordenador ordenador3 = new Ordenador();

        System.out.println(ordenador1);
        System.out.println(ordenador2);
        System.out.println(ordenador3);

    }
}
