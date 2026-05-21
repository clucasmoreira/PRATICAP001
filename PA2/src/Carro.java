public class Carro {

    private String tipoCombustivel;
    private int quilometragem;
    private int velocidadeMaxima;

    public void andar(){
        System.out.println("Vrum");
    }

    public void freiar(){
        System.out.println("Freia");
    }

    public void ligar(){
        System.out.println("Ligou");
    }

    public void desligar(){
        System.out.println("Desligou");
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(int quilometragem) {
        this.quilometragem = quilometragem;
    }

    public int getVelocidadeMaxima() {
        return velocidadeMaxima;
    }

    public void setVelocidadeMaxima(int velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public String toString() {
        return "Carro [tipoCombustivel=" + tipoCombustivel + ", quilometragem=" + quilometragem + ", velocidadeMaxima="
                + velocidadeMaxima + "]";
    }

    

}
