public class Jantar{

    public static void main(String[] args) {

        Garfo[] garfos = new Garfo[5];
        for (int i = 0; i < 5; i++) {
            garfos[i] = new Garfo(i);
        }

        Filosofo[] filosofos = new Filosofo[5];
        for (int i = 0; i < 5; i++) {
            Garfo esquerdo = garfos[i];
            Garfo direito = garfos[(i + 1) % 5];
            filosofos[i] = new Filosofo(i, esquerdo, direito);
            new Thread(filosofos[i]).start();
        }
    }
}