public class Carro {

    private int kilometragem;
    private int qtdeCombustivel;
    private String marca;
    private String modelo;
    
    public_void_andar () {
        System.out.println("Andar");
    }
    
    public_void_freiar () {
        System.out.println("Freiar");
        
    }
    
    public Carro(int kilometragem, int qtdeCombustivel, String marca, String modelo) {
        this.kilometragem = kilometragem;
        this.qtdeCombustivel = qtdeCombustivel;
        this.marca = marca;
        this.modelo = modelo;
    }

    public int getKilometragem() {
        return kilometragem;
    }

    public void setKilometragem(int kilometragem) {
        this.kilometragem = kilometragem;
    }

    public int getQtdeCombustivel() {
        return qtdeCombustivel;
    }

    public void setQtdeCombustivel(int qtdeCombustivel) {
        this.qtdeCombustivel = qtdeCombustivel;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
