public class Lampada {

    public String comodo;
    public boolean estaLigada;

    public void ligar() {
        estaLigada = true;
    }

    public void desligar() {
        estaLigada = false;
    }

    public void observar() {
        if (estaLigada) {
            System.out.println("A lampada da " + comodo + " esta LIGADA");
        } else {
            System.out.println("A lampada da " + comodo + " esta DESLIGADA");
        }
    }
}
