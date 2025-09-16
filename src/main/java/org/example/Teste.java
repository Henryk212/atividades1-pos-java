package org.example;

import org.example.model.Veiculo;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {

        ArrayList<Veiculo> veiculos = new ArrayList<Veiculo>();

        Veiculo veiculo1 = new Veiculo();
        veiculo1.setPlaca("ABC-1234");
        veiculo1.setMarca("Toyota");
        veiculo1.setModelo("Corolla");
        veiculo1.setCor("Prata");
        veiculo1.setVelocMax(180.0f);
        veiculo1.setQtdRodas(4);
        veiculo1.getMotor().setQtdPist(4);
        veiculo1.getMotor().setPotencia(150);

        Veiculo veiculo2 = new Veiculo();
        veiculo2.setPlaca("AFJ-2568");
        veiculo2.setMarca("Honda");
        veiculo2.setModelo("Civic");
        veiculo2.setCor("Preto");
        veiculo2.setVelocMax(200.0f);
        veiculo2.setQtdRodas(4);
        veiculo2.getMotor().setQtdPist(4);
        veiculo2.getMotor().setPotencia(180);

        Veiculo veiculo3 = new Veiculo();
        veiculo3.setPlaca("XYZ-9876");
        veiculo3.setMarca("Ford");
        veiculo3.setModelo("Mustang");
        veiculo3.setCor("Vermelho");
        veiculo3.setVelocMax(250.0f);
        veiculo3.setQtdRodas(4);
        veiculo3.getMotor().setQtdPist(8);
        veiculo3.getMotor().setPotencia(450);

        Veiculo veiculo4 = new Veiculo();
        veiculo4.setPlaca("LMN-5432");
        veiculo4.setMarca("Chevrolet");
        veiculo4.setModelo("Camaro");
        veiculo4.setCor("Amarelo");
        veiculo4.setVelocMax(240.0f);
        veiculo4.setQtdRodas(4);
        veiculo4.getMotor().setQtdPist(8);
        veiculo4.getMotor().setPotencia(400);

        Veiculo veiculo5 = new Veiculo();
        veiculo5.setPlaca("JKL-1357");
        veiculo5.setMarca("Nissan");
        veiculo5.setModelo("Altima");
        veiculo5.setCor("Branco");
        veiculo5.setVelocMax(190.0f);
        veiculo5.setQtdRodas(4);
        veiculo5.getMotor().setQtdPist(4);
        veiculo5.getMotor().setPotencia(160);

        veiculos.add(veiculo1);
        veiculos.add(veiculo2);
        veiculos.add(veiculo3);
        veiculos.add(veiculo4);
        veiculos.add(veiculo5);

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