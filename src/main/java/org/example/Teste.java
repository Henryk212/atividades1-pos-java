package org.example;

import org.example.model.Veiculo;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {

        ArrayList<Veiculo> veiculos = new ArrayList<Veiculo>();
        Scanner input = new Scanner(System.in);

        int opcao = 0;
        do {
            System.out.println("Cadastre o veiculo número: " + (veiculos.size() + 1));
            System.out.println("Informe a placa do veiculo: ");
            String placa = input.nextLine();
            System.out.println("Informe a marca do veiculo: ");
            String marca = input.nextLine();
            System.out.println("Informe o modelo do veiculo: ");
            String modelo = input.nextLine();
            System.out.println("Informe a cor do veiculo: ");
            String cor = input.nextLine();
            System.out.println("Informe a velocidade maxima do veiculo: ");
            Float velocMax = input.nextFloat();
            System.out.println("Informe a quantidade de rodas do veiculo: ");
            int qtdRodas = input.nextInt();
            System.out.println("Informe a quantidade de pistoes do motor do veiculo: ");
            int qtdPist = input.nextInt();
            System.out.println("Informe a potencia do motor do veiculo: ");
            int potencia = input.nextInt();
            input.nextLine();
            Veiculo veiculo = new Veiculo();
            veiculo.setPlaca(placa);
            veiculo.setMarca(marca);
            veiculo.setModelo(modelo);
            veiculo.setCor(cor);
            veiculo.setVelocMax(velocMax);
            veiculo.setQtdRodas(qtdRodas);
            veiculo.getMotor().setQtdPist(qtdPist);
            veiculo.getMotor().setPotencia(potencia);
            veiculos.add(veiculo);
            System.out.println(veiculos.toString());
        }while (opcao <= 4);



        for(Veiculo v : veiculos){
            System.out.println("Placa: " + v.getPlaca());
            System.out.println("Marca: " + v.getMarca());
            System.out.println("Modelo: " + v.getModelo());
            System.out.println("Cor: " + v.getCor());
            System.out.println("Velocidade Maxima: " + v.getVelocMax());
            System.out.println("Quantidade de Rodas: " + v.getQtdRodas());
            System.out.println("Quantidade de Pistoes: " + v.getMotor().getQtdPist());
            System.out.println("Potencia do Motor: " + v.getMotor().getPotencia());
            System.out.println("-------------------------------");
        }
    }


}