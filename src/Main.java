public class Main {
    public static void main (String[]args){
        Perro perro = new Perro("Chiguagua", "Firulais", 5);
        Gato gato = new Gato("Michi", 4, true);

        gato.hacerSonido();
        gato.mostrarInfo();
        perro.hacerSonido();
        perro.mostrarInfo();

    }
}