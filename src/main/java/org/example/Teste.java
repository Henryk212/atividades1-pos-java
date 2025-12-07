package org.example;

import org.example.model.Carga;
import org.example.model.Passeio;

import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {

        List<Passeio> passeios = new ArrayList<>();
        List<Carga> cargas = new ArrayList<>();

        Passeio p1 = new Passeio();
        p1.setPlaca("ABC-1234");
        p1.setMarca("Volkswagen");
        p1.setModelo("Golf");
        p1.setCor("Prata");
        p1.setVelocMax(120.0f);
        p1.setQtdRodas(4);
        p1.getMotor().setQtdPist(4);
        p1.getMotor().setPotencia(150);
        p1.setQtdPassageiros(5);
        passeios.add(p1);

        Passeio p2 = new Passeio();
        p2.setPlaca("DEF-5678");
        p2.setMarca("Toyota");
        p2.setModelo("Corolla");
        p2.setCor("Branco");
        p2.setVelocMax(110.0f);
        p2.setQtdRodas(4);
        p2.getMotor().setQtdPist(4);
        p2.getMotor().setPotencia(140);
        p2.setQtdPassageiros(5);
        passeios.add(p2);

        Passeio p3 = new Passeio();
        p3.setPlaca("GHI-9012");
        p3.setMarca("Honda");
        p3.setModelo("Civic");
        p3.setCor("Preto");
        p3.setVelocMax(130.0f);
        p3.setQtdRodas(4);
        p3.getMotor().setQtdPist(4);
        p3.getMotor().setPotencia(155);
        p3.setQtdPassageiros(5);
        passeios.add(p3);

        Passeio p4 = new Passeio();
        p4.setPlaca("JKL-3456");
        p4.setMarca("Fiat");
        p4.setModelo("Cronos");
        p4.setCor("Azul");
        p4.setVelocMax(105.0f);
        p4.setQtdRodas(4);
        p4.getMotor().setQtdPist(4);
        p4.getMotor().setPotencia(130);
        p4.setQtdPassageiros(5);
        passeios.add(p4);

        Passeio p5 = new Passeio();
        p5.setPlaca("MNO-7890");
        p5.setMarca("Chevrolet");
        p5.setModelo("Onix");
        p5.setCor("Vermelho");
        p5.setVelocMax(100.0f);
        p5.setQtdRodas(4);
        p5.getMotor().setQtdPist(3);
        p5.getMotor().setPotencia(115);
        p5.setQtdPassageiros(5);
        passeios.add(p5);

        Carga c1 = new Carga();
        c1.setPlaca("TRK-1001");
        c1.setMarca("Scania");
        c1.setModelo("R500");
        c1.setCor("Branco");
        c1.setVelocMax(90.0f);
        c1.setQtdRodas(10);
        c1.getMotor().setQtdPist(6);
        c1.getMotor().setPotencia(420);
        c1.setCargaMax(25000);
        c1.setTara(8000);
        cargas.add(c1);

        Carga c2 = new Carga();
        c2.setPlaca("TRK-1002");
        c2.setMarca("Volvo");
        c2.setModelo("FH");
        c2.setCor("Cinza");
        c2.setVelocMax(85.0f);
        c2.setQtdRodas(10);
        c2.getMotor().setQtdPist(6);
        c2.getMotor().setPotencia(460);
        c2.setCargaMax(28000);
        c2.setTara(9000);
        cargas.add(c2);

        Carga c3 = new Carga();
        c3.setPlaca("TRK-1003");
        c3.setMarca("Mercedes");
        c3.setModelo("Actros");
        c3.setCor("Prata");
        c3.setVelocMax(88.0f);
        c3.setQtdRodas(10);
        c3.getMotor().setQtdPist(6);
        c3.getMotor().setPotencia(430);
        c3.setCargaMax(26000);
        c3.setTara(8500);
        cargas.add(c3);

        Carga c4 = new Carga();
        c4.setPlaca("TRK-1004");
        c4.setMarca("Ford");
        c4.setModelo("Cargo");
        c4.setCor("Azul");
        c4.setVelocMax(80.0f);
        c4.setQtdRodas(6);
        c4.getMotor().setQtdPist(6);
        c4.getMotor().setPotencia(320);
        c4.setCargaMax(15000);
        c4.setTara(6000);
        cargas.add(c4);

        Carga c5 = new Carga();
        c5.setPlaca("TRK-1005");
        c5.setMarca("Iveco");
        c5.setModelo("Stralis");
        c5.setCor("Verde");
        c5.setVelocMax(82.0f);
        c5.setQtdRodas(8);
        c5.getMotor().setQtdPist(6);
        c5.getMotor().setPotencia(350);
        c5.setCargaMax(18000);
        c5.setTara(7000);
        cargas.add(c5);

        System.out.println("=== Veículos de Passeio ===");
        for (Passeio p : passeios) {
            System.out.println("Placa: " + p.getPlaca());
            System.out.println("Marca: " + p.getMarca());
            System.out.println("Modelo: " + p.getModelo());
            System.out.println("Cor: " + p.getCor());
            System.out.println("Velocidade (km/h): " + p.getVelocMax());
            System.out.println("Velocidade (m/h): " + p.calcvel(p.getVelocMax()));
            System.out.println("Qtd Rodas: " + p.getQtdRodas());
            System.out.println("Qtd Pistões: " + p.getMotor().getQtdPist());
            System.out.println("Potência: " + p.getMotor().getPotencia());
            System.out.println("Qtd Passageiros: " + p.getQtdPassageiros());
            System.out.println("-------------------------------");
        }

        System.out.println("=== Veículos de Carga ===");
        for (Carga c : cargas) {
            System.out.println("Placa: " + c.getPlaca());
            System.out.println("Marca: " + c.getMarca());
            System.out.println("Modelo: " + c.getModelo());
            System.out.println("Cor: " + c.getCor());
            System.out.println("Velocidade (km/h): " + c.getVelocMax());
            System.out.println("Velocidade (cm/h): " + c.calcvel(c.getVelocMax()));
            System.out.println("Qtd Rodas: " + c.getQtdRodas());
            System.out.println("Qtd Pistões: " + c.getMotor().getQtdPist());
            System.out.println("Potência: " + c.getMotor().getPotencia());
            System.out.println("Carga Máx: " + c.getCargaMax());
            System.out.println("Tara: " + c.getTara());
            System.out.println("-------------------------------");
        }
    }
}
