package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Mouse;


public class SistemaPrincipal {
    public static void main(String[] args) {
        Passageiro passageiro1 = new Passageiro("Ana Silva", "222");
        System.out.println("Recarga passageiro 1");
        passageiro1.adicionarSaldo(50.0);

        Passageiro passageiro2 = new Passageiro("Carlos Souza", "333");
        System.out.println("Recarga passageiro 2");
        passageiro2.adicionarSaldo(12.50);

        System.out.println("--- Sistema FiapRide ---");
        System.out.println("Passageiro: " + passageiro1.nome + " | Saldo: R$ " + passageiro1.saldo + " | CPF: " + passageiro1.cpf);
        System.out.println("Passageiro: " + passageiro2.nome + " | Saldo: R$ " + passageiro2.saldo + " | CPF: " + passageiro2.cpf);

        System.out.println("Pagando viagem do passageiro 1");
        passageiro1.pagarViagem(20);

        System.out.println("Pagando viagem do passageiro 2");
        passageiro2.pagarViagem(20);
        }
    }
        /*Mouse meuMouse = new Mouse();
        meuMouse.cor = "Preto";
        meuMouse.marca = "Microsoft";
        meuMouse.dpi = 800;
        meuMouse.estado = true;

        Mouse mousedafiap = new Mouse();
        mousedafiap.cor = "Branco";
        mousedafiap.marca = "Logitech";
        mousedafiap.dpi = 1200;
        mousedafiap.estado = true;

        System.out.println("Meu mouse é: " + meuMouse.cor);
        System.out.println("Mouse da Fiap é: " + mousedafiap.cor);
    }
}*/

       /* // INSTANCIAÇÃO
        // O comando 'new' aloca memória para um novo objeto.
        // Criando o primeiro passageiro (Objeto 1)
        Passageiro passageiro1 = new Passageiro();
        passageiro1.nome = "Ana Silva";
        passageiro1.saldo = 50.0;

        // Criando o segundo passageiro (Objeto 2)
        Passageiro passageiro2 = new Passageiro();
        passageiro2.nome = "Carlos Souza";
        passageiro2.saldo = 12.50;

        // Exibindo os dados no Console
        System.out.println("--- Sistema FiapRide ---");
        System.out.println("Passageiro: " + passageiro1.nome + " | Saldo: R$" + passageiro1.saldo);
        System.out.println("Passageiro: " + passageiro2.nome + " | Saldo: R$" + passageiro2.saldo);
        // Teste mental: Se eu mudar o nome do passageiro1, o passageiro2 muda?

    }
}
*/
