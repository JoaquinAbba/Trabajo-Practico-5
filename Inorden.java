public class Inorden {
    public static void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.subarbolIzdo());
            System.out.print("(" + nodo.valorNodo() + ") ");
            inorden(nodo.subarbolDcho());
        }
    }

    public static void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print("(" + nodo.valorNodo() + ") ");
            preorden(nodo.subarbolIzdo());
            preorden(nodo.subarbolDcho());
        }
    }

    public static void postorden(Nodo nodo) {
        if (nodo != null) {
            postorden(nodo.subarbolIzdo());
            postorden(nodo.subarbolDcho());
            System.out.print("(" + nodo.valorNodo() + ") ");
        }
    }
}
