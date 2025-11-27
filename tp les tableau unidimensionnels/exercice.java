import java.util.ArrayList;

public class exercice {
	public static void main(String[] args) {
		ArrayList<String> langage = new ArrayList<>();

		langage.add("php");
		langage.add("java");
		langage.add("c++");
		langage.add("python");

		System.out.println("Collection initiale: " + langage);

		langage.add(0, "pascal");
		System.out.println("Après insertion de 'pascal' en première position: " + langage);

		if (langage.size() >= 3) {
			String  p3= langage.get(2);
			System.out.println("3ème élément: " + p3);
		} else {
			System.out.println("La collection n'a pas 3 éléments");
		}

		langage.remove("php");
		langage.remove("python");
		System.out.println("Après suppression de 'php' et 'python': " + langage);

		int b = langage.indexOf("c++");
		if (b != -1) {
			langage.set(b, "c#");
		}
		System.out.println("Après modification de 'c++' en 'c#': " + langage);
	}
}
