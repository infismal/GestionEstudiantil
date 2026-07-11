package BusinessLogic;

import java.util.List;
import java.util.ArrayList;

public class LeaderBoard {

	public float[][] mediaGrades(StudentList list, GradesTree tree, String subject) throws Exception {
		if (list == null || tree == null) {
			throw new IllegalArgumentException("La lista y el árbol no pueden ser nulos");
		}

		if (subject == null || subject.isEmpty()) {
			throw new IllegalArgumentException("La materia no puede ser nula o vacía");
		}

		if (list.isEmpty()) {
			return new float[][] { new float[0], new float[0] };
		}

		List<StudentGrades> grades = tree.inOrderGetGrades(tree.getRoot(), subject, new ArrayList<>());
		float[] averageStudent = {0, 0, 0};
		float[] topStudent = new float[3];

		for (int i = 0; i < grades.size(); i++) {
			StudentGrades temp = grades.get(i);
			float sum = 0;
			for (int j = 0; j < temp.getGrades().length; j++) {
				sum += temp.getGrades()[j];
			}
			float average = sum / temp.getGrades().length;
			for (int k = 0; k < 3; k++) {
				if (average > averageStudent[k]) {
					for (int x = 2; x > k; x--) {
						averageStudent[x] = averageStudent[x - 1];
						topStudent[x] = topStudent[x - 1];
					}
					averageStudent[k] = average;
					topStudent[k] = temp.getIdStudent();
					break;
				}
			}
		}
		return new float[][] { topStudent, averageStudent };
	}
}
