public abstract class Animal {
    protected String tipo;
    protected int energia;
    protected int saude;
    protected int felicidade;
    protected int higiene;
    protected boolean vivo;

    public Animal(String tipo) {
        this.tipo = tipo;
        this.energia = 50;
        this.saude = 50;
        this.felicidade = 50;
        this.higiene = 50;
        this.vivo = true;
    }

    public void brincar() {
        felicidade = Math.min(100, felicidade + 15);
        energia = Math.max(0, energia - 10);
        validacao();
    }

    public void dormir() {
        energia = Math.min(100, energia + 20);
        higiene = Math.max(0, higiene - 5);
        validacao();
    }

    public void banho() {
        higiene = Math.min(100, higiene + 25);
        felicidade = Math.max(0, felicidade - 5);
        validacao();
    }

    public void comer() {
        saude = Math.min(100, saude + 10);
        energia = Math.min(100, energia + 15);
        higiene = Math.max(0, higiene - 10);
        validacao();
    }

    public void validacao() {
        if (felicidade <= 0) saude = Math.max(0, saude - 20);
        if (energia <= 0) saude = Math.max(0, saude - 15);
        if (higiene <= 0) saude = Math.max(0, saude - 10);
        
        if (saude <= 0) {
            vivo = false;
        }
    }

    public void morrer() {
        vivo = false;
        System.out.println(tipo + " morreu!");
    }

    public void mostrarStatus() {
        System.out.println("\n=== " + tipo + " ===");
        System.out.println("Energia: " + energia + "/100");
        System.out.println("Saúde: " + saude + "/100");
        System.out.println("Felicidade: " + felicidade + "/100");
        System.out.println("Higiene: " + higiene + "/100");
        System.out.println("Status: " + (vivo ? "Vivo" : "Morto"));
    }

    public boolean isVivo() { return vivo; }
    public String getTipo() { return tipo; }
}