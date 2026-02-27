class Celular {
    String marca;
    String modelo;
    int bateria;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println(modelo + " foi ligado.");
    }

    void usar(int gasto) {
        bateria = bateria - gasto;
        System.out.println(modelo + " agora está com " + bateria + "% de bateria.");
    }
}

public class TesteCelular {
    public static void main(String[] args) {

        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy A21";
        celular1.bateria = 100;

        Celular celular2 = new Celular();
        celular2.marca = "Apple";
        celular2.modelo = "iPhone 13";
        celular2.bateria = 100;

        celular1.ligar();
        celular1.usar(20);

        celular2.ligar();
        celular2.usar(45);
    }
}
