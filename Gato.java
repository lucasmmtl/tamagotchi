public class Gato extends Animal {
    
    public Gato() {
        super("Gato");
        this.higiene = 70;
    }

    @Override
    public void banho() {
        higiene = Math.min(100, higiene + 15);
        felicidade = Math.max(0, felicidade - 15);
        validacao();
    }

    @Override
    public void dormir() {
        energia = Math.min(100, energia + 25);
        felicidade = Math.min(100, felicidade + 5);
        validacao();
    }
}