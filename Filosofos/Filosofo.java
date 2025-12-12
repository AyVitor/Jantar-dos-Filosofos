class Filosofo implements Runnable {

    private final int id;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;

    public Filosofo(int id, Garfo esquerdo, Garfo direito) {
        this.id = id;

        // para evitar deadlock: sempre tenta pegar o menor primeiro
        if (esquerdo.getId() < direito.getId()) {
            this.garfoEsquerdo = esquerdo;
            this.garfoDireito = direito;
        } else {
            this.garfoEsquerdo = direito;
            this.garfoDireito = esquerdo;
        }
    }
  @Override
    public void run() {
        try {
            while (true) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void pensar() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando.");
        Thread.sleep((long) (Math.random() * 1000));
    }

    private void comer() throws InterruptedException {
        
        synchronized (garfoEsquerdo) {
            System.out.println("Filósofo " + id + " pegou o garfo " + garfoEsquerdo.getId());

            synchronized (garfoDireito) {
                System.out.println("Filósofo " + id + " pegou o garfo " + garfoDireito.getId());

                System.out.println("Filósofo " + id + " está comendo...");
                Thread.sleep((long) (Math.random() * 1000));
            }

            System.out.println("Filósofo " + id + " largou o garfo " + garfoDireito.getId());
        }

        System.out.println("Filósofo " + id + " largou o garfo " + garfoEsquerdo.getId());
    }
}