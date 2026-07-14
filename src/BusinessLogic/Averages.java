package BusinessLogic;

public class Averages {

	public String individualAverages(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StringBuilder sb = new StringBuilder();
		StudentNode aux = list.getTop();

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			sb.append(aux.getName()).append(" ").append(aux.getLastName())
					.append(" | Promedio: ").append(String.format("%.2f", avg)).append("\n");
			aux = aux.getNext();
		}
		return sb.toString();
	}

	public String bestAverage(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode aux = list.getTop();
		double bestAvg = -1;

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			if (avg > bestAvg)
				bestAvg = avg;
			aux = aux.getNext();
		}

		StringBuilder sb = new StringBuilder();
		sb.append("Mejor promedio: ").append(String.format("%.2f", bestAvg)).append("\n");
		aux = list.getTop();
		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			if (avg == bestAvg) {
				sb.append("- ").append(aux.getName()).append(" ").append(aux.getLastName()).append("\n");
			}
			aux = aux.getNext();
		}
		return sb.toString();
	}

	public String worstAverage(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		StudentNode aux = list.getTop();
		double worstAvg = 999;

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			if (avg < worstAvg)
				worstAvg = avg;
			aux = aux.getNext();
		}

		StringBuilder sb = new StringBuilder();
		sb.append("Peor promedio: ").append(String.format("%.2f", worstAvg)).append("\n");
		aux = list.getTop();
		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			double avg = calculateAverage(node);
			if (avg == worstAvg) {
				sb.append("- ").append(aux.getName()).append(" ").append(aux.getLastName()).append("\n");
			}
			aux = aux.getNext();
		}
		return sb.toString();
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
