public class Ordenador {
    //Hacemos sus variables y el constructor
    private String marca, modelo;
    private Procesador procesador;

    public Ordenador(String marca, String modelo, int nucleos) {
        this.marca = marca;
        this.modelo = modelo;
        this.procesador = new Procesador(nucleos);
    }
    //hacemos los metodos para asegurarnos que siempre tenga 4 nucleos
    //y que si no tiene datos ponga "Desconocido"
    public Ordenador(String marca, String modelo){
        this(marca,modelo,4);
    }

    public Ordenador(){
        this("Desconocida","Desconocido");
    }
    //Hacemos el metodo toString
    @Override
    public String toString() {
        return "Ordenador{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", nucleos=" + procesador.getNucleos() +
                '}';
    }
}
