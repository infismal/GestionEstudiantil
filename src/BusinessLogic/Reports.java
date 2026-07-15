package BusinessLogic;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Reports {

	/**
	 * Obtiene la representacion en texto de todos los estudiantes registrados.
	 *
	 * @param list la lista de estudiantes en memoria
	 * @return un String con la informacion de todos los estudiantes
	 * @throws IllegalArgumentException si la lista es null
	 */
	public String listAllStudents(StudentList list) throws IllegalArgumentException {
		if (list == null) {
			throw new IllegalArgumentException("La lista no puede ser nula");
		}
		return list.toString();
	}

	/**
	 * Genera un reporte con los promedios individuales de cada estudiante.
	 *
	 * @param list la lista de estudiantes en memoria
	 * @param tree el arbol de notas en memoria
	 * @return un String con el reporte de promedios individuales formateado
	 * @throws IllegalArgumentException si la lista o el arbol son null
	 */
	public String individualAverages(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StringBuilder sb = new StringBuilder();
		sb.append("=== PROMEDIOS INDIVIDUALES ===\n\n");
		StudentNode aux = list.getTop();

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			sb.append(aux.getId()).append(" - ")
					.append(aux.getName()).append(" ").append(aux.getLastName())
					.append(" | Promedio: ").append(String.format("%.2f", avg)).append("\n");
			aux = aux.getNext();
		}
		return sb.toString();
	}

	/**
	 * Genera un reporte con el estudiante que tiene el mejor promedio.
	 *
	 * @param list la lista de estudiantes en memoria
	 * @param tree el arbol de notas en memoria
	 * @return un String con el reporte del mejor estudiante y su promedio
	 * @throws IllegalArgumentException si la lista o el arbol son null
	 */
	public String bestAverage(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode aux = list.getTop();
		double bestAvg = -1;
		String bestName = "";
		int bestId = 0;

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			if (avg > bestAvg) {
				bestAvg = avg;
				bestName = aux.getName() + " " + aux.getLastName();
				bestId = aux.getId();
			}
			aux = aux.getNext();
		}

		StringBuilder sb = new StringBuilder();
		sb.append("=== ESTUDIANTE CON MEJOR PROMEDIO ===\n\n");
		sb.append("ID: ").append(bestId).append("\n");
		sb.append("Nombre: ").append(bestName).append("\n");
		sb.append("Promedio: ").append(String.format("%.2f", bestAvg)).append("\n");
		return sb.toString();
	}

	/**
	 * Genera un reporte con el estudiante que tiene el peor promedio.
	 *
	 * @param list la lista de estudiantes en memoria
	 * @param tree el arbol de notas en memoria
	 * @return un String con el reporte del peor estudiante y su promedio
	 * @throws IllegalArgumentException si la lista o el arbol son null
	 */
	public String worstAverage(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode aux = list.getTop();
		double worstAvg = 999;
		String worstName = "";
		int worstId = 0;

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			if (avg < worstAvg) {
				worstAvg = avg;
				worstName = aux.getName() + " " + aux.getLastName();
				worstId = aux.getId();
			}
			aux = aux.getNext();
		}

		StringBuilder sb = new StringBuilder();
		sb.append("=== ESTUDIANTE CON PEOR PROMEDIO ===\n\n");
		sb.append("ID: ").append(worstId).append("\n");
		sb.append("Nombre: ").append(worstName).append("\n");
		sb.append("Promedio: ").append(String.format("%.2f", worstAvg)).append("\n");
		return sb.toString();
	}

	/**
	 * Genera un ranking general de estudiantes ordenados por promedio de mayor a menor.
	 *
	 * @param list la lista de estudiantes en memoria
	 * @param tree el arbol de notas en memoria
	 * @return un String con el ranking numerado de todos los estudiantes
	 * @throws IllegalArgumentException si la lista o el arbol son null
	 */
	public String rankingByAverage(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode[] array = list.toArray();

		for (int i = 0; i < array.length - 1; i++) {
			for (int j = 0; j < array.length - i - 1; j++) {
				TreeNode nodeA = tree.findNode(array[j].getId());
				TreeNode nodeB = tree.findNode(array[j + 1].getId());
				if (calculateAverage(nodeA) < calculateAverage(nodeB)) {
					StudentNode temp = array[j];
					array[j] = array[j + 1];
					array[j + 1] = temp;
				}
			}
		}

		StringBuilder sb = new StringBuilder();
		sb.append("=== RANKING GENERAL ===\n\n");
		for (int i = 0; i < array.length; i++) {
			TreeNode node = tree.findNode(array[i].getId());
			sb.append(i + 1).append(". ")
					.append(array[i].getId()).append(" - ")
					.append(array[i].getName()).append(" ").append(array[i].getLastName())
					.append(" | Promedio: ").append(String.format("%.2f", calculateAverage(node))).append("\n");
		}
		return sb.toString();
	}

	/**
	 * Exporta un contenido de texto a un archivo .txt en el sistema de archivos.
	 *
	 * @param content  el contenido a escribir en el archivo
	 * @param fileName el nombre del archivo de destino
	 * @throws IllegalArgumentException si el contenido o el nombre del archivo son null o vacios
	 * @throws IOException si ocurre un error al escribir el archivo
	 */
	public void exportToTxt(String content, String fileName) throws IllegalArgumentException, IOException {
		if (content == null || content.isEmpty()) {
			throw new IllegalArgumentException("El contenido no puede ser nulo o vacío");
		}

		if (fileName == null || fileName.isEmpty()) {
			throw new IllegalArgumentException("El nombre del archivo no puede ser nulo o vacío");
		}

		PrintWriter writer = new PrintWriter(new FileWriter(fileName));
		writer.print(content);
		writer.close();
	}

	private double calculateAverage(TreeNode node) {
		if (node == null)
			return 0;

		double sum = 0;
		int count = 0;

		if (node.getGradesMath() != null) {
			for (double g : node.getGradesMath())
				sum += g;
			count++;
		}
		if (node.getGradesPhysic() != null) {
			for (double g : node.getGradesPhysic())
				sum += g;
			count++;
		}
		if (node.getGradesAlgebra() != null) {
			for (double g : node.getGradesAlgebra())
				sum += g;
			count++;
		}
		if (node.getGradesChemistry() != null) {
			for (double g : node.getGradesChemistry())
				sum += g;
			count++;
		}

		return (count > 0) ? sum / (count * 5) : 0;
	}
}
