package org.example;

public class ArvoreBinaria<T> {
    private NoArvoreBinaria<T> raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void setRaiz(NoArvoreBinaria<T> raiz) {
        this.raiz = raiz;
    }

    public boolean estaVazia() {
        return raiz == null;
    }

    public boolean pertence(T info) {
        return pertence(raiz, info);
    }

    private boolean pertence(NoArvoreBinaria<T> no, T info) {
        if (no == null) {
            return false;
        }
        return no.getInfo().equals(info)
                || pertence(no.getEsquerda(), info)
                || pertence(no.getDireita(), info);
    }

    public String toString() {
        return arvorePre(raiz);
    }

    public String toString(NoArvoreBinaria<T> no) {
        return arvorePre(no);
    }

    private String arvorePre(NoArvoreBinaria<T> no) {
        if (no == null) {
            return "<>";
        } else {
            return "<" + no.getInfo() + arvorePre(no.getEsquerda()) + arvorePre(no.getDireita()) + ">";
        }
    }

    public int contarNos() {
        return contarNos(raiz);
    }

    private int contarNos(NoArvoreBinaria<T> no) {
        if (no == null) {
            return 0;
        }
        int esquerda = contarNos(no.getEsquerda());
        int direita = contarNos(no.getDireita());
        return 1 + esquerda + direita;
    }

    public NoArvoreBinaria<T> buscar(T info) {
        return buscar(raiz, info);
    }

    private NoArvoreBinaria<T> buscar(NoArvoreBinaria<T> no, T info) {
        if (no == null) {
            return null;
        }
        if (no.getInfo().equals(info)) {
            return no;
        }
        NoArvoreBinaria<T> esquerda = buscar(no.getEsquerda(), info);
        if (esquerda != null) {
            return esquerda;
        }
        NoArvoreBinaria<T> direita = buscar(no.getDireita(), info);
        if (direita != null) {
            return direita;
        }
        return null;
    }
}
