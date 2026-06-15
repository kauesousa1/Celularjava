package org.example;

public class TelefoneCelular {

    private String marca;
    private String modelo;
    private String cor;
    private int armazenamento;
    private double preco;

    public TelefoneCelular() {

    }

    public  String getMarca(){
        return marca;
    }

    public String getModelo(){
        return modelo;
    }

    public String getCor(){
        return cor;
    }

    public int getArmazenamento(){
        return armazenamento;
    }

    public double getPreco(){
        return preco;
    }


    public void setMarca (String marca) {
        this.marca = marca;
    }

    public void setModelo (String modelo){
        this.modelo = modelo;
    }

    public void setCor (String cor){
        this.cor = cor;
    }

    public void setArmazenamento (int armazenamento){
        this.armazenamento = armazenamento;
    }

    public void setPreco (double preco){
        this.preco = preco;
    }
}
