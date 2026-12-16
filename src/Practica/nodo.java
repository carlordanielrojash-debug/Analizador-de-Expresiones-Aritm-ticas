package Practica;


public class nodo<T> {
	T dato;
	nodo<T> izquierda;
	nodo<T> derecha;
	
	public nodo(T dato) {
		this.dato = dato;
		this.izquierda = null;
		this.derecha = null;
	}

	public T getDato() {
		return dato;
	}

	public void setDato(T dato) {
		this.dato = dato;
	}

	public nodo<T> getIzquierda() {
		return izquierda;
	}

	public void setIzquierda(nodo<T> izquierda) {
		this.izquierda = izquierda;
	}

	public nodo<T> getDerecha() {
		return derecha;
	}

	public void setDerecha(nodo<T> derecha) {
		this.derecha = derecha;
	}
	
	

}
 