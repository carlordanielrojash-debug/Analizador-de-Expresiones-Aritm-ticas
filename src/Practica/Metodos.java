package Practica;

import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Stack;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Metodos {
	private String recoridas  = "";
	
	public String paretesis(String texto) {
		texto = texto.trim();
		texto = texto.replaceAll("\\s+", "");
		ArrayList<String> carac = new ArrayList<String>(separar(texto));
		texto = "(" + gerarquia(carac) + ")";
		
		return texto;
	}
	
	public ArrayList<String> separar(String texto) {
	    String temporal = "";
	    ArrayList<String> carac = new ArrayList<String>();

	    for (int i = 0; i < texto.length(); i++) {
	        char ch = texto.charAt(i);

	        if (Character.isWhitespace(ch)) {
	            continue;
	        }

	        boolean esOperador = (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '(' || ch == ')' || ch == '^' || ch == '=');

	        if (!esOperador) {
	            temporal += ch;
	        } else {
	            if (!temporal.isEmpty()) {
	                carac.add(temporal);
	                temporal = "";
	            }
	            carac.add(String.valueOf(ch));
	        }
	    }
	    if (!temporal.isEmpty()) {
	        carac.add(temporal);
	    }

	    for (String token : carac) {
	        System.out.println(token);
	    }

	    return carac;
	}
	
	public String gerarquia(ArrayList<String> texto) {
		String fin = "";
		
		//Primera gerarquia
		boolean atrapar = false;
		int cambio = 0;
		int i = 0;
		while (true) {
		
			if (texto.get(i).equals(")")) {
				atrapar = false;
				
				fin = gerarquia(new ArrayList<String>(separar(fin)));		
				texto.remove(i);
				i-=1;
				texto.set(cambio, fin);
				fin = "";
			}
			
			if(atrapar == true) {
				fin = fin + texto.get(i);
				texto.remove(i);
				i-=1;
			}
			
			if (texto.get(i).equals("(")) {
				atrapar = true;
				cambio = i;
			}
			
			if (i == texto.size()-1) {
				break;
			} else {
				i++;
			}
			
		
			
		}
		
		
		//Segunda gerarquia
		i = 0;
		while(true) {
			if(texto.get(i).equals("^")) { 
				fin = "(" + texto.get(i-1) + texto.get(i) + texto.get(i+1) + ")";
				texto.set(i, fin);
				texto.remove(i+1);
				texto.remove(i-1);
				i-=1;
				fin = "";
			}
			
			if(i == texto.size()-1) {
				break;
			} else {
				i++;
			}
			
		}
		
		//Tercera gerarquia
		i = 0;
		while(true) {
			if(texto.get(i).equals("*") || texto.get(i).equals("/")) { 
				fin = "(" + texto.get(i-1) + texto.get(i) + texto.get(i+1) + ")";
				texto.set(i, fin);
				texto.remove(i+1);
				texto.remove(i-1);
				i-=1;
				fin = "";
			}
			
			if(i == texto.size()-1) {
				break;
			} else {
				i++;
			}
			
			
		}
		
		//Cuarta gerarquia
		i = 0;
		while(true) {
			
			if(texto.get(i).equals("-") || texto.get(i).equals("+")) { 
				fin = "(" + texto.get(i-1) + texto.get(i) + texto.get(i+1) + ")";
				texto.set(i, fin);
				texto.remove(i+1);
				texto.remove(i-1);
				i-=1;
				fin = "";
			}
			
			if(i == texto.size()-1) {
				break;
			} else {
				i++;
			}
			
		}
		
		for (String string : texto) {
			fin = fin + string;
		}
		
		return fin;
	}// fin de metodo gerarquia
	
	public String[] arbol(String texto) {
		ArrayList<String> carac = separar(texto);
		String[] separar = carac.toArray(new String[0]);
		Stack<nodo<String>> pila = new Stack<nodo<String>>();
		nodo<String> raiz_principal = new nodo<String>("");
		nodo<String> actual = raiz_principal;
		int cantidad = separar.length-1;
		for (int i = 1; i < cantidad; i++) {
			
			switch (separar[i]) {
			
			case "(":
				if (actual.getIzquierda() == null) {
					actual.setIzquierda(new nodo<String>(""));
					pila.push(actual);
					actual = actual.getIzquierda();
				} else if (actual.getDerecha() == null) {
					actual.setDerecha(new nodo<String>(""));
					pila.push(actual);
					actual = actual.getDerecha();
				}
				break;
				
			case ")":
				 actual = pila.pop();
				break;
			
			case "^":
				if (actual.dato.equals("")) {
					actual.setDato(separar[i]);
				}
				break;
				
			case "/":
				if (actual.dato.equals("")) {
					actual.setDato(separar[i]);
				}
				break;
				
			case "*":
				if (actual.dato.equals("")) {
					actual.setDato(separar[i]);
				}
				break;
				
			case "+":
				if (actual.dato.equals("")) {
					actual.setDato(separar[i]);
				}
				break;
				
			case "-":
				if (actual.dato.equals("")) {
					actual.setDato(separar[i]);
				}
				break;
			
			case "=":
				if (actual.dato.equals("")) {
					actual.setDato(separar[i]);
				}		
				break;

			default:
				if (actual.getIzquierda() == null) {
					actual.setIzquierda(new nodo<String>(separar[i]));
				} else if (actual.getDerecha() == null) {
					actual.setDerecha(new nodo<String>(separar[i]));
				}
				break;
			}
			
		}// terminal ciclo for
		String[] enviar = new String[3];  
		
		recoridas = "";
		enviar[0] = PreOrden(actual);
		recoridas = "";
		enviar[1] = InOrden(actual);
		recoridas = "";
		enviar[2] = PostOrden(actual);
		
		return enviar;
	}// fin de metodo arbol
	
	//Metodos de las corridas
	public String PreOrden(nodo<String> arbol) {
		if(arbol != null) {
			recoridas = recoridas + arbol.getDato() + ",";
			PreOrden(arbol.getIzquierda());
			PreOrden(arbol.getDerecha());
		}
		return recoridas;
	}
	
	public String InOrden(nodo<String> arbol) {
		if(arbol != null) {
			InOrden(arbol.getIzquierda());
			recoridas = recoridas + arbol.getDato() + ",";
			InOrden(arbol.getDerecha());
		}
		return recoridas;
	}
	
	public String PostOrden(nodo<String> arbol) {
		if(arbol != null) {
			PostOrden(arbol.getIzquierda());
			PostOrden(arbol.getDerecha());
			recoridas = recoridas + arbol.getDato() + ",";
		}
		return recoridas;
	}
	
	//Metodo para tabla/cuadruplpos
	public void cuadruplos(DefaultTableModel modelo, String Preorden) {
		modelo.setRowCount(0);
		Object[] caracteres = new Object[5];
		ArrayList<String> separar = new ArrayList<String>(Arrays.asList(Preorden.split(",")));
		String binario = "";
		int cantidad = separar.size();
		int contador = 0;
		int numeroT = 0;
		while (cantidad>3) {
			
			switch (separar.get(contador)) {
			case "^":
				binario = binario + "1";
				break;
				
			case "/":
				binario = binario + "1";
				break;
				
			case "*":
				binario = binario + "1";
				break;
				
			case "-":
				binario = binario + "1";
				break;
				
			case "+":
				binario = binario + "1";
				break;

			default:
				binario = binario + "0";
				break;
			}
			
			if (binario.length() == 3) {
				if (binario.equals("100")) {
					caracteres[0] = numeroT;
					caracteres[1] = separar.get(contador-2);
					caracteres[2] = separar.get(contador-1);
					caracteres[3] = separar.get(contador);
					numeroT+=1;
					caracteres[4] = "T" + numeroT;
					modelo.addRow(caracteres);
					
					separar.remove(contador-1);
					separar.remove(contador-1);
					separar.set(contador-2, String.valueOf("T" + numeroT));
					cantidad = separar.size();
					contador = 0; 
				} else {
					contador-=2;
				}
				binario = "";
			}
			contador++;
			
		}// fin del while
		
		caracteres[0] = numeroT;
		caracteres[1] = separar.get(0);
		caracteres[2] = "T" + numeroT;
		caracteres[3] = "";
		caracteres[4] = separar.get(1);
		modelo.addRow(caracteres);
		
	}//fin metodo de cuadruplos
	
	public void CrearArchivo(String texto) {
		FileDialog seleccionar = new FileDialog((Frame) null, "Guardar Archivo", FileDialog.SAVE);
		seleccionar.setFile("Ecuaciones.txt");
		seleccionar.setVisible(true);
		
		if (seleccionar.getFile() == null) {
			seleccionar.dispose();
			return;
		}
		
		File archivo = new File(seleccionar.getDirectory(),seleccionar.getFile());
		
		seleccionar.dispose();
		
		try {
			Files.write(archivo.toPath(), texto.getBytes(java.nio.charset.StandardCharsets.UTF_8));
			JOptionPane.showMessageDialog(null, "Archivo guardado correctamente", "Proceso Exitoso", JOptionPane.INFORMATION_MESSAGE);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Archivo no guardado", "Proceso Fallido", JOptionPane.ERROR_MESSAGE);
		}
	}//fin del metodo crear archivo
	 
	public String registro(DefaultTableModel modelo) {
		String fila = "";
		int can = modelo.getRowCount() - 1;
		
		for (int i = 0; i < can; i++) {
			fila = fila + modelo.getValueAt(i, 4).toString();
			fila = fila + " = ";
			fila = fila + " " + modelo.getValueAt(i, 2).toString();
			fila = fila + " " + modelo.getValueAt(i, 1).toString();
			fila = fila + " " + modelo.getValueAt(i, 3).toString() + "\n";	
		}
		fila = fila + modelo.getValueAt(can, 4).toString();
		fila = fila + " = ";
		fila = fila + modelo.getValueAt(can, 2).toString();
		
		return fila;
	}
	
//	public static void main(String[] args) {
//		Metodos metodos = new Metodos();
//		String expresion = "x = c * (d-h / k) * w ^ s";
//		String parentesis = "";
//		parentesis = metodos.paretesis(expresion);
//		System.out.println(parentesis);
//		metodos.arbol(parentesis);
//
//	}

}
