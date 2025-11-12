/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package br.edu.etec.practicing_enum.test;

import br.edu.etec.practicing_enum.model.CardapioPedido;
import br.edu.etec.practicing_enum.model.Pedido;
import br.edu.etec.practicing_enum.model.StatusPedido;

/**
 *
 * @author Jairo
 */
//Aqui eu crio minha MAIN , aonde estancio as classes e seus objetos.
public class BrEduEtecPracticing_enumTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Pedido p1 = new Pedido("Mauricio", "Rua Esperantina, 220", StatusPedido.NOVO, CardapioPedido.X_BACON, "Sem cebola");
        System.out.println(p1);
        System.out.println("----------------------------------------------------------------------------------------------");
        Pedido p2 = new Pedido("Marcia", "Rua Amadores, 220", StatusPedido.NOVO, CardapioPedido.X_PICANHA, "Sem ketchup");
        System.out.println(p2);
        System.out.println("----------------------------------------------------------------------------------------------");
        Pedido p3 = new Pedido("Mauricio", "Rua Esperantina, 220", StatusPedido.CANCELADO, CardapioPedido.X_BACON, "Sem cebola");
        System.out.println(p3);
        System.out.println("----------------------------------------------------------------------------------------------");
        Pedido p4 = new Pedido("Marcia", "Rua Amadores, 220", StatusPedido.PROCESSANDO, CardapioPedido.X_PICANHA, "Sem ketchup");
        System.out.println(p4);
        System.out.println("----------------------------------------------------------------------------------------------");
        Pedido p5 = new Pedido("Marcia", "Rua Amadores, 220", StatusPedido.ENTREGUE, CardapioPedido.X_PICANHA, "Sem ketchup");
        System.out.println(p5);

    }

}
