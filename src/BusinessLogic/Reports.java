package BusinessLogic;

import java.io.FileWriter;
import java.io.PrintWriter;

public class Reports {

	public String report1(StudentList list) throws Exception {
		if (list == null) {
			throw new IllegalArgumentException("La lista no puede ser nula");
		}
		return list.toString();
	}

	public String report2(StudentList list, GradesTree tree) throws Exception {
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
			TreeNode node = tree.findNode(aux.getIdStudent());
			float avg = calculateAverage(node);
			sb.append(aux.getIdStudent()).append(" - ")
			  .append(aux.getName()).append(" ").append(aux.getLastName())
			  .append(" | Promedio: ").append(String.format("%.2f", avg)).append("\n");
			aux = aux.getNext();
		}
		return sb.toString();
	}

	public String report3(StudentList list, GradesTree tree) throws Exception {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode aux = list.getTop();
		float bestAvg = -1;
		String bestName = "";
		int bestId = 0;

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getIdStudent());
			float avg = calculateAverage(node);
			if (avg > bestAvg) {
				bestAvg = avg;
				bestName = aux.getName() + " " + aux.getLastName();
				bestId = aux.getIdStudent();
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

	public String report4(StudentList list, GradesTree tree) throws Exception {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode aux = list.getTop();
		float worstAvg = 999;
		String worstName = "";
		int worstId = 0;

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getIdStudent());
			float avg = calculateAverage(node);
			if (avg < worstAvg) {
				worstAvg = avg;
				worstName = aux.getName() + " " + aux.getLastName();
				worstId = aux.getIdStudent();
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

	public String report5(StudentList list, GradesTree tree) throws Exception {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode[] array = list.toArray();

		for (int i = 0; i < array.length - 1; i++) {
			for (int j = 0; j < array.length - i - 1; j++) {
				TreeNode nodeA = tree.findNode(array[j].getIdStudent());
				TreeNode nodeB = tree.findNode(array[j + 1].getIdStudent());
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
			TreeNode node = tree.findNode(array[i].getIdStudent());
			sb.append(i + 1).append(". ")
			  .append(array[i].getIdStudent()).append(" - ")
			  .append(array[i].getName()).append(" ").append(array[i].getLastName())
			  .append(" | Promedio: ").append(String.format("%.2f", calculateAverage(node))).append("\n");
		}
		return sb.toString();
	}

	public void exportToTxt(String content, String fileName) throws Exception {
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

	private float calculateAverage(TreeNode node) {
		if (node == null) return 0;

		float sum = 0;
		int count = 0;

		if (node.getGradesMath() != null) {
			for (float g : node.getGradesMath()) sum += g;
			count++;
		}
		if (node.getGradesPhysic() != null) {
			for (float g : node.getGradesPhysic()) sum += g;
			count++;
		}
		if (node.getGradesAlgebra() != null) {
			for (float g : node.getGradesAlgebra()) sum += g;
			count++;
		}
		if (node.getGradesChemistry() != null) {
			for (float g : node.getGradesChemistry()) sum += g;
			count++;
		}

		return (count > 0) ? sum / (count * 5) : 0;
	}
}
