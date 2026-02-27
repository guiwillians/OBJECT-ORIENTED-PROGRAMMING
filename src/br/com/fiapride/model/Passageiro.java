package br.com.fiapride.model;

public class Passageiro {
    // Atributos (Características)
    public String nome;
    public String cpf;
    public double saldo;
    // Nota: Por enquanto usamos 'public' para facilitar o aprendizado.
    // Nas próximas aulas, aprenderemos a proteger esses dados
    public Passageiro(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = 0.0;
    }

    public void adicionarSaldo(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor da recarga deve ser maior que 0.");
            return;
        }
        this.saldo += valor;
        System.out.println("Recarga realizada. Novo saldo: " + this.saldo);
    }

    public void pagarViagem(double custo) {
        if (custo <=0) {
            System.out.println("Erro: o custo da viagem é inválido.");
        }
        if (saldo < custo) {
            System.out.println("Erro: Saldo Insuficiente para pagar a viagem ");
            return;
        }
        this.saldo -= custo;
        System.out.println("Viagem paga saldo restante: " + this.saldo);
    }
}
