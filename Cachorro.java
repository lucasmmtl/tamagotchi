public class Cachorro extends Animal {
    
    public Cachorro() {
        super("Cachorro");
    }

    @Override
    public void brincar() {
        felicidade = Math.min(100, felicidade + 20);
        energia = Math.max(0, energia - 8);
        validacao();
    }

    @Override
    public void comer() {
        saude = Math.min(100, saude + 15);
        energia = Math.min(100, energia + 20);
        higiene = Math.max(0, higiene - 15);
        validacao();
    }
}