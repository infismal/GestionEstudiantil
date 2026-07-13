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
					.append(" | Promedio: ").append(avg).append("\n");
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
		sb.append("Mejor promedio: ").append(bestAvg).append("\n");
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
		sb.append("Peor promedio: ").append(worstAvg).append("\n");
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

	public String subjectAverages(StudentList list, GradesTree tree) throws IllegalArgumentException {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el arbol no pueden ser nulos");
		}

		if (list.isEmpty()) {
			return "No hay estudiantes registrados";
		}

		double sumMath = 0, sumPhysic = 0, sumAlgebra = 0, sumChemistry = 0;
		int countMath = 0, countPhysic = 0, countAlgebra = 0, countChemistry = 0;

		StudentNode aux = list.getTop();
		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			if (node != null) {
				if (node.getGradesMath() != null) {
					double avg = 0;
					for (double g : node.getGradesMath()) avg += g;
					sumMath += avg / node.getGradesMath().length;
					countMath++;
				}
				if (node.getGradesPhysic() != null) {
					double avg = 0;
					for (double g : node.getGradesPhysic()) avg += g;
					sumPhysic += avg / node.getGradesPhysic().length;
					countPhysic++;
				}
				if (node.getGradesAlgebra() != null) {
					double avg = 0;
					for (double g : node.getGradesAlgebra()) avg += g;
					sumAlgebra += avg / node.getGradesAlgebra().length;
					countAlgebra++;
				}
				if (node.getGradesChemistry() != null) {
					double avg = 0;
					for (double g : node.getGradesChemistry()) avg += g;
					sumChemistry += avg / node.getGradesChemistry().length;
					countChemistry++;
				}
			}
			aux = aux.getNext();
		}

		StringBuilder sb = new StringBuilder();
		sb.append("=== Promedio por materia ===\n\n");
		if (countMath > 0)
			sb.append("Matematica:    ").append(String.format("%.2f", sumMath / countMath)).append("\n");
		if (countPhysic > 0)
			sb.append("Fisica:        ").append(String.format("%.2f", sumPhysic / countPhysic)).append("\n");
		if (countAlgebra > 0)
			sb.append("Algebra:       ").append(String.format("%.2f", sumAlgebra / countAlgebra)).append("\n");
		if (countChemistry > 0)
			sb.append("Quimica:       ").append(String.format("%.2f", sumChemistry / countChemistry)).append("\n");

		return sb.toString();
	}
}
