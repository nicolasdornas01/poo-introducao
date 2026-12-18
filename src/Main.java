public class Main {

    public static void main(String[] args) {

        // Exercicio 1
        System.out.println("--- Exercicio 1 ---");
        Carro carro = new Carro();
        carro.marca = "Fiat";
        carro.modelo = "Uno";
        carro.velocidade = 0.0;
        carro.acelerar();
        carro.acelerar();
        carro.exibirDados();

        // Exercicio 2
        System.out.println("\n--- Exercicio 2 ---");
        Lampada lampada = new Lampada();
        lampada.comodo = "Cozinha";
        lampada.estaLigada = false;
        lampada.observar();
        lampada.ligar();
        lampada.observar();

        // Exercicio 3
        System.out.println("\n--- Exercicio 3 ---");
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Carlos";
        conta.saldo = 100.0;
        conta.depositar(50.0);
        conta.sacar(30.0);
        conta.consultarSaldo();

        // Exercicio 4
        System.out.println("\n--- Exercicio 4 ---");
        Retangulo ret = new Retangulo();
        ret.base = 5.0;
        ret.altura = 3.0;
        System.out.println("Area: " + ret.calcularArea());
        System.out.println("Perimetro: " + ret.calcularPerimetro());

        // Exercicio 5
        System.out.println("\n--- Exercicio 5 ---");
        Aluno aluno = new Aluno();
        aluno.nome = "Joao";
        aluno.nota1 = 8.0;
        aluno.nota2 = 6.5;
        System.out.println("Aluno: " + aluno.nome);
        System.out.println("Media: " + aluno.calcularMedia());
        aluno.verificarSituacao();
    }
}
