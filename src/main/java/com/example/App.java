package com.example;

import java.util.ArrayList;
import java.util.List;

/**
 * introduccion a la genericidad.
 * 
 * Documentacion:
 * 
 * https://docs.oracle.com/javase/tutorial/extra/generics/index.html
 * 
 * en segundo lugar y preferiblemente porque ya esta actualizado para java 21 el
 * documento que se envio por el chat Zoom y que estara en la plataforma,
 * titulado "Arrays, Generics and Collection Framework" /* NOTA IMPORTANTE:
 * antes de la version 8 de java en la API que es uno de los componentes de la
 * JVM algunos elementos (clases e interfaces) eran genericos pero a partir de
 * java 8 todos los elementos son genericos por lo cual hay que saber manejar la
 * genericidad aunque lo normal es que un programador no genere elementos
 * genericos sino que los consuma
 * 
 * A los que mas les debe interesar la genericidad es los que se dediquen a
 * implementar bibliotecas de metodos, clases e interfaces, records tambien
 */

/*
 * 
 * ¿Que es la GENERICIDAD:
 * 
 * tiene que ver con el tipo de datos que un contenedor (una interfaz del
 * framework de collecciones por ejemplo) puede manejar, es decir, tiene que ver
 * con parametrizar los elementos de la API de la plataforma de java para que
 * puedan trabajar con distintos tipos de datos
 */
public class App {
	public static void main(String[] args) {
		// concretando y auque tadavia no hemos estudiado el Framework de Colecciones
		// podemos
		// ejemplificar la genericidad a traves de una coleccion muy simple
		// y de las mas autilizadas que es un contenedor que permite almacenar elementos
		// de
		// un tipo concreto y que pueden estar repetidos

		// SIN GENERICIDAD:

		List elementos = new ArrayList();

		elementos.add("Carolina");
		elementos.add("Dani");

		elementos.add(3456.23);

		// Extraer elementos de la coleccion anterior
		String nombre1 = (String) elementos.get(0);
		double valor = (double) elementos.get(2);

		/*
		 * CON GENERICIDAD, rn tiempo de compilacion, se especifica con que tipo de
		 * elemento va a trabajar mi coleccion y si hubiese algun error se prodia
		 * solucionar antes de tener que ejecutar el codigo y los errores en tipo de
		 * ejecucion son mas dificiles de encontrar que los errores que se pueden
		 * producir en tiempo de complilacion, ademas tambien te evitar el type casting
		 * es decir el casteo porque ahora si el compilador sabe el tipo de elemento que
		 * esta almacenado en la coleccion
		 * 
		 * NOTA IMPORTANTE!!! en la genericidad no se admiten tipos de datos primitivos
		 */

		List<Integer> numeros = new ArrayList<>();

		numeros.add(100);

		// numeros.add("carolina");

		// puedo extraer el elemento de la coleccion de numeros in castearlo previamente
		System.out.println(numeros.get(0));

		// puedo crear una coleccion de nombres

		List<String> nombres = new ArrayList<>();

		nombres.add("Carolina");

		// crear una lista de personas

		List<Persona> personas;
		/*
		 * El codigo siguiente no tinen que ver con la genericidad pero si con pattern
		 * Matching para dejar claro que si se puede utilizar el operador OR (||) al
		 * evaluar condiciones con el operador instanceof lo que no se puede es intentar
		 * utilizar una variable que se ha declarado en el otro lado del operador OR
		 * (||) porque no existe niniguna garantia que dicha condicion se haya cumplido
		 * y se haya podido crear la variable
		 */

		Object x = 23;
		Integer y = 24;

		if (x instanceof String d || y instanceof Integer n) {
			System.out.println(Integer.valueOf(d));

		}

	}
}
