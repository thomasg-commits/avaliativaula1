// Definição da classe Carro
class Carro {
    String marca;
    String modelo;
    int ano;
}

public class Main {
    public static void main(String[] args) {

        // a) Criando dois objetos e atribuindo valores diretamente
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2024;

        Carro carro2 = new Carro();
        carro2.marca = "Ford";
        carro2.modelo = "Mustang";
        carro2.ano = 1969;

        // b) Imprimindo os dados de cada carro no console
        System.out.println("--- Dados do Carro 1 ---");
        System.out.println("Marca: " + carro1.marca);
        System.out.println("Modelo: " + carro1.modelo);
        System.out.println("Ano: " + carro1.ano);

        System.out.println("\n--- Dados do Carro 2 ---");
        System.out.println("Marca: " + carro2.marca);
        System.out.println("Modelo: " + carro2.modelo);
        System.out.println("Ano: " + carro2.ano);
    }
}