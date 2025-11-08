package Unidad4;


public class Main {
    public static void main(String[] args) {
        BinarySearchTree<Integer> arbol = new BinarySearchTree<>();

        //Inserciones
        arbol.insert(50);
        arbol.insert(30);
        arbol.insert(70);
        arbol.insert(20);
        arbol.insert(40);
        arbol.insert(60);
        arbol.insert(80);

        System.out.println("Recorrido de Izquierda raiz Derecha:");
        arbol.inOrder();

        System.out.println("Recorrido desde la raiz:");
        arbol.preOrder();

        System.out.println("Recorrido de izquierda derecha raiz:");
        arbol.postOrder();

        System.out.println("Altura del árbol: " + arbol.height());
        //busqeuda de numeros
        System.out.println("¿El árbol contiene 60?: " + arbol.search(60));
        System.out.println("¿El árbol contiene 100?: " + arbol.search(100));
    }
}