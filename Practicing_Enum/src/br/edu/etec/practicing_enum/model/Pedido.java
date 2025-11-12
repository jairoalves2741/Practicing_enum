/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.practicing_enum.model;

/**
 *
 * @author Jairo
 */
//Pedido é minha classe principal, aonde gerencio as classes e consigo através 
//do construtor instanciar meus atributos e ENUMs
public class Pedido {

    public StatusPedido statusPedido;
    public CardapioPedido cardapioPedido;
    public String nome;
    public String endereco;
    public String descricao;

    public Pedido(String nome, String endereco, StatusPedido statusPedido, CardapioPedido cardapioPedido,
            String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.statusPedido = statusPedido;
        this.cardapioPedido = cardapioPedido;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Pedido{" + "statusPedido=" + statusPedido + ", cardapioPedido=" + cardapioPedido + ", nome=" + nome + ", endereco=" + endereco + ", descricao=" + descricao + '}';
    }

}
