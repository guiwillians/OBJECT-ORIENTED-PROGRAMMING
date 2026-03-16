package br.com.fiapride.model;

public class Mouse {

    // Atributos privados (Encapsulamento)
    private String numeroDeSerie;
    private String modelo;
    private int dpi;
    private String corLed;

    // Construtor
    public Mouse(String modelo, String numeroDeSerie, int dpi, String corLed) {
        this.numeroDeSerie = numeroDeSerie;
        this.modelo = modelo;
        this.setDpi(dpi);
        this.setCorLed(corLed);

        System.out.println("Registro inicial: um " + this.modelo + " nasceu com número de série " + this.numeroDeSerie + ", com DPI de " + this.dpi + " e na cor " + this.corLed);
    }

    // Getter numeroDeSerie
    public String getNumeroDeSerie() {
        return this.numeroDeSerie;
    }

    // Getter modelo
    public String getModelo() {
        return this.modelo;
    }

    // Setter modelo
    public void setDpi(int novoDpi) {
        if (novoDpi > 0 && novoDpi <= 3200){
            this.dpi = novoDpi;
            return;
        }else {
            System.out.println("Não foi possivel realizar a mudança do DPI");
        }
    }

    public void setCorLed(String novoCorLed){
        this.corLed = novoCorLed;
    }
}