public class Principal {
    public static void main(String[] args) {
        
        //Carro carro; // Declaração de uma variável
        Carro carro = new Carro (); // Instaciação de uma variável
        carro.setQuilometragem(1000);
        carro.setTipoCombustivel("Gasolina");
        carro.setVelocidadeMaxima(200);

        System.out.println(carro);

    }
}
