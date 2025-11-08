package Unidad4;

import java.util.TreeSet;

public class nativa {
    public static void main(String[] args) {
        TreeSet<Integer> tree = new TreeSet<>();

        // Inserciones automáticas (ordenadas)
        tree.add(50);
        tree.add(30);
        tree.add(70);
        tree.add(20);
        tree.add(40);
        tree.add(60);
        tree.add(80);

        // Recorrido in-order (TreeSet ya está ordenado)
        System.out.println("Elementos en orden: " + tree);

        // Búsqueda
        System.out.println("¿Contiene 60? " + tree.contains(60));
        System.out.println("¿Contiene 100? " + tree.contains(100));

        // Eliminación
        tree.remove(70);
        System.out.println("Después de eliminar 70: " + tree);
    }
}
