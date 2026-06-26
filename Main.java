public class Main {
    public static void main(String[] args) {
        Nodo nodo25 = new Nodo(25);
        Nodo nodo75 = new Nodo(75);
        Nodo subArbolIzquierdo = ArbolBinario.nuevoArbol(nodo25, 50, nodo75);

        Nodo nodo125 = new Nodo(125);
        Nodo nodo175 = new Nodo(175);
        Nodo subArbolDerecho = ArbolBinario.nuevoArbol(nodo125, 150, nodo175);

        Nodo raizDefinitiva = ArbolBinario.nuevoArbol(subArbolIzquierdo, 100, subArbolDerecho);

        ArbolBinario arbol = new ArbolBinario(raizDefinitiva);

        System.out.println("Arbol binario de prueba:");

        System.out.println("La raíz del árbol es: " + arbol.raizArbol().valorNodo());
        System.out.println("--------------------------------");

        System.out.println("Estructura del árbol:");
        mostrarArbol(arbol.raizArbol());
        System.out.println("--------------------------------");

        System.out.print("Recorrido Inorden: ");
        Inorden.inorden(arbol.raizArbol());
        System.out.println();

        System.out.print("Recorrido Preorden: ");
        Inorden.preorden(arbol.raizArbol());
        System.out.println();

        System.out.print("Recorrido Posorden: ");
        Inorden.postorden(arbol.raizArbol());
    }

    public static void mostrarArbol(Nodo nodo) {
        String margen0 = "               ";
        String margen1 = "         ";
        String margen2 = "     ";
        String sep1 = "          ";
        String sep2_izq = "     ";    
        String sep2_mid = "   "; 
        String sep2_der = "      ";     

        int altura = altura(nodo);

        for (int nivel = 0; nivel < altura; nivel++) {
            StringBuilder linea = new StringBuilder();
            
            if (nivel == 0) {
                linea.append(margen0);
            } else if (nivel == 1) {
                linea.append(margen1);
            } else if (nivel == 2) {
                linea.append(margen2);
            }
            
            agregarNivel(nodo, nivel, linea, sep1, sep2_izq, sep2_mid, sep2_der);
            System.out.println(linea.toString());
        }
    }

    public static void agregarNivel(Nodo nodo, int nivel, StringBuilder linea, String sep1, String sep2_izq, String sep2_mid, String sep2_der) {
        if (nodo == null) {
            return;
        }

        if (nivel == 0) {
            linea.append(nodo.valorNodo());
        } else if (nivel == 1) {
            agregarNivel(nodo.subarbolIzdo(), nivel - 1, linea, sep1, sep2_izq, sep2_mid, sep2_der);
            linea.append(sep1);
            agregarNivel(nodo.subarbolDcho(), nivel - 1, linea, sep1, sep2_izq, sep2_mid, sep2_der);
        } else if (nivel == 2) {
          
            agregarNivel(nodo.subarbolIzdo().subarbolIzdo(), 0, linea, sep1, sep2_izq, sep2_mid, sep2_der);
            linea.append(sep2_izq);
            agregarNivel(nodo.subarbolIzdo().subarbolDcho(), 0, linea, sep1, sep2_izq, sep2_mid, sep2_der);
            linea.append(sep2_mid);
            agregarNivel(nodo.subarbolDcho().subarbolIzdo(), 0, linea, sep1, sep2_izq, sep2_mid, sep2_der);
            linea.append(sep2_der);
            agregarNivel(nodo.subarbolDcho().subarbolDcho(), 0, linea, sep1, sep2_izq, sep2_mid, sep2_der);
        } else {
            agregarNivel(nodo.subarbolIzdo(), nivel - 1, linea, sep1, sep2_izq, sep2_mid, sep2_der);
            linea.append(sep2_mid);
            agregarNivel(nodo.subarbolDcho(), nivel - 1, linea, sep1, sep2_izq, sep2_mid, sep2_der);
        }
    }

    public static int altura(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }

        int alturaIzq = altura(nodo.subarbolIzdo());
        int alturaDer = altura(nodo.subarbolDcho());

        return 1 + Math.max(alturaIzq, alturaDer);
    }
}