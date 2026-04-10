/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzeria;

/**
 *
 * @author User
 */
import java.util.ArrayList;

public class Pizzeria {

    private String nombre;
    private ArrayList<Cliente> clientes;
    private ArrayList<Item> items;
    private ArrayList<Pedido> pedidos;

    public Pizzeria() {
        this.nombre = "";
        clientes = new ArrayList<>();
        items = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public Pizzeria(String nombre) {
        this.nombre = nombre;
        clientes = new ArrayList<>();
        items = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public boolean addCliente(Cliente cliente) {
        return clientes.add(cliente);
    }

    public boolean addItem(Item item) {
        return items.add(item);
    }

    public boolean addPedido(Pedido pedido) {
        pedido.getCliente().addPedido(pedido); // relación UML
        return pedidos.add(pedido);
    }

    public Cliente getCliente(int index) {
        return clientes.get(index);
    }

    public Item getItem(int index) {
        return items.get(index);
    }

    public int calcProdMasVendidoCliente(int numCliente) {
        Cliente cliente = clientes.get(numCliente);
        int[] contador = new int[items.size()];

        for (Pedido p : pedidos) {

            if (p instanceof PedidoOnLine && p.getCliente() == cliente) {

                for (Item item : p.getItems()) {

                    for (int i = 0; i < items.size(); i++) {
                        if (items.get(i) == item) {
                            contador[i]++;
                        }
                    }
                }
            }
        }

        System.out.println("num_cliente = " + numCliente);
        for (int i = 0; i < contador.length; i++) {
            System.out.println("El producto " + items.get(i).getNombre() + " se vendio " + contador[i]);
        }

        int max = 0;
        int indiceMax = -1;

        for (int i = 0; i < contador.length; i++) {
            if (contador[i] > max) {
                max = contador[i];
                indiceMax = i;
            }
        }

        return indiceMax;
    }
}