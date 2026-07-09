package BusinessLogic;

public class Reports {

	public String listStudents(StudentList list) {
		return list.toString();
	}

	public String individualAverages(StudentList list, GradesTree tree) {
		StringBuilder sb = new StringBuilder();
		StudentNode aux = list.getTop();

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getIdStudent());
			float avg = calculateAverage(node);
			sb.append(aux.getName()).append(" ").append(aux.getLastName())
			  .append(" | Promedio: ").append(avg).append("\n");
			aux = aux.getNext();
		}
		return sb.toString();
	}

	public String bestAverage(StudentList list, GradesTree tree) {
		if (list.isEmpty()) return "No hay estudiantes";

		StudentNode aux = list.getTop();
		float bestAvg = -1;
		String bestName = "";

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getIdStudent());
			float avg = calculateAverage(node);
			if (avg > bestAvg) {
				bestAvg = avg;
				bestName = aux.getName() + " " + aux.getLastName();
			}
			aux = aux.getNext();
		}
		return "Mejor promedio: " + bestName + " | " + bestAvg;
	}

	public String worstAverage(StudentList list, GradesTree tree) {
		if (list.isEmpty()) return "No hay estudiantes";

		StudentNode aux = list.getTop();
		float worstAvg = 999;
		String worstName = "";

		while (aux != null) {
			TreeNode node = tree.findNode(aux.getIdStudent());
			float avg = calculateAverage(node);
			if (avg < worstAvg) {
				worstAvg = avg;
				worstName = aux.getName() + " " + aux.getLastName();
			}
			aux = aux.getNext();
		}
		return "Peor promedio: " + worstName + " | " + worstAvg;
	}

	public String generalRanking(StudentList list, GradesTree tree) {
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
		sb.append("=== Ranking General ===\n");
		for (int i = 0; i < array.length; i++) {
			TreeNode node = tree.findNode(array[i].getIdStudent());
			sb.append(i + 1).append(". ")
			  .append(array[i].getName()).append(" ").append(array[i].getLastName())
			  .append(" | Promedio: ").append(calculateAverage(node)).append("\n");
		}
		return sb.toString();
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
		if (node.getGradesQuimic() != null) {
			for (float g : node.getGradesQuimic()) sum += g;
			count++;
		}

		return (count > 0) ? sum / (count * 5) : 0;
	}
}