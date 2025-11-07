public class Papagaio extends Animal {
    
    public Papagaio() {
        super("Papagaio");
        this.felicidade = 60;
    }

    @Override
    public void brincar() {
        felicidade = Math.min(100, felicidade + 25);
        energia = Math.max(0, energia - 5);
        validacao();
    }

    @Override
    public void comer() {
        saude = Math.min(100, saude + 12);
        energia = Math.min(100, energia + 10);
        felicidade = Math.min(100, felicidade + 8); 
        validacao();
    }
}