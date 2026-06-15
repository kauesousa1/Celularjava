package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TelefoneCelular celular = new TelefoneCelular();

        celular.setMarca("Iphone");
        celular.setModelo("17 pro max");
        celular.setCor("laranja");
        celular.setArmazenamento(256);
        celular.setPreco(7999.99);

        System.out.println("Marca: " + celular.getMarca());
        System.out.println("Modelo: " + celular.getModelo());
        System.out.println("Cor: " + celular.getCor());
        System.out.println("Armazenamento: " + celular.getArmazenamento());
        System.out.println("Preço: " + celular.getPreco());
    }
}