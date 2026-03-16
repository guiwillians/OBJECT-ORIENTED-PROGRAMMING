package br.com.fiapride.main;

import br.com.fiapride.model.Mouse;

public class SistemaPrincipal {

    public static void main(String[] args) {

        // TESTE 1: A forma correta (Nascimento do mouse)
        Mouse meuMouse = new Mouse("Logitech G203", "MS12345", 1600, "Azul");

        // TESTE 2: Tentando burlar o sistema (Descomente a linha abaixo)
        // Mouse mouseFantasma = new Mouse();

        // 🛑 ERRO DE COMPILAÇÃO!
        // O Java vai sublinhar de vermelho e dizer:
        // "The constructor Mouse() is undefined"

        // Por quê?
        // Porque o construtor da classe Mouse exige:
        // modelo, número de série, DPI e cor do LED.

        // Assim que você cria um construtor com parâmetros,
        // o Java remove o construtor vazio padrão.
        // Então você é obrigado a informar os dados do mouse.
    }
}