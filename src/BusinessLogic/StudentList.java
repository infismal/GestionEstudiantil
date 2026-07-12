package BusinessLogic;

import DataAccess.StudentDTO;
import Criteria.Criterion;

public class StudentList {

	private StudentNode top, bottom;
	private int count;

	public StudentList() {
		top = bottom = null;
		count = 0;
	}

	public int getCount() {
		return count;
	}

	public StudentNode getTop() {
		return top;
	}

	public boolean isEmpty() {
		return top == null;
	}

	public void insert(StudentClass sc) throws Exception {
		if (sc == null) {
			throw new IllegalArgumentException("No se puede insertar un estudiante nulo");
		}

		if (isEmpty()) {
			top = bottom = new StudentNode(sc);
			count++;
			return;
		}

		bottom = bottom.next = new StudentNode(sc);
		count++;
	}

	public void updateStudent(Integer idCard, String date) throws Exception {
		if (idCard == null || date == null) {
			throw new IllegalArgumentException("Datos inválidos");
		}

		if (isEmpty()) {
			throw new Exception("No hay estudiantes registrados");
		}

		StudentNode aux = top;

		while (aux != null) {
			if (idCard.equals(aux.getIdStudent())) {
				aux.setModifiedDate(date);
				return;
			}

			aux = aux.next;
		}

		throw new Exception("Estudiante no encontrado");
	}

	public StudentList search(Criterion myCriterion) throws Exception {
		if (myCriterion == null) {
			throw new IllegalArgumentException("El criterio no puede ser nulo");
		}

		StudentList list = new StudentList();
		StudentNode aux = top;

		while (aux != null) {
			StudentClass myStudent = aux.getStudentClass();
			if (myCriterion.conditionIsSatisfied(myStudent))
				list.insert(myStudent);
			aux = aux.next;
		}

		return list;
	}

	public void delete(Integer id) throws Exception {
		if (id == null)
			throw new IllegalArgumentException("La cédula no puede ser nula.");

		if (isEmpty())
			throw new Exception("No se encuentra registrado ningún estudiante");

		if (top.getIdStudent() == id) {
			if (top == bottom) {
				top = bottom = null;
				count = 0;
				return;
			}

			top = top.next;
			count--;
			return;
		}

		StudentNode prev = top, aux = top.next;

		while (aux != null) {
			if (aux.getIdStudent() == id) {
				prev.next = aux.next;
				count--;
				if (aux == bottom)
					bottom = prev;

				return;
			}
			prev = aux;
			aux = aux.next;
		}

		throw new Exception("El estudiante requerido no se encuentra registrado");
	}

	public StudentNode[] toArray() throws Exception {
		if (isEmpty()) {
			return new StudentNode[0];
		}

		StudentNode[] array = new StudentNode[count];
		StudentNode aux = top;
		for (int i = 0; i < count; i++) {
			array[i] = aux;
			aux = aux.next;
		}
		return array;
	}

	public StudentNode binarySearch(int id) throws Exception {
		if (isEmpty()) {
			return null;
		}

		StudentNode[] array = toArray();
		SortedMethod.bubbleSort(array);

		int left = 0, right = array.length - 1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			if (array[mid].getIdStudent() == id)
				return array[mid];
			if (array[mid].getIdStudent() < id)
				left = mid + 1;
			else
				right = mid - 1;
		}
		return null;
	}

	public String compareSearches(int id) throws Exception {
		if (isEmpty()) {
			return "No hay estudiantes para comparar";
		}

		long startLinear, endLinear, startBinary, endBinary;
		StudentNode[] array = toArray();

		startLinear = System.nanoTime();
		for (int i = 0; i < array.length; i++) {
			if (array[i].getIdStudent() == id) break;
		}
		endLinear = System.nanoTime();

		startBinary = System.nanoTime();
		binarySearch(id);
		endBinary = System.nanoTime();

		long timeLinear = endLinear - startLinear;
		long timeBinary = endBinary - startBinary;

		StringBuilder sb = new StringBuilder();
		sb.append("=== Comparación de búsquedas para ID: ").append(id).append(" ===\n");
		sb.append("Lineal:  ").append(timeLinear).append(" ns\n");
		sb.append("Binaria: ").append(timeBinary).append(" ns\n");
		if (timeBinary > 0)
			sb.append("La binaria fue ").append(timeLinear / timeBinary).append("x más rápida");

		return sb.toString();
	}

	@Override
	public String toString() {
		if (isEmpty())
			return "Actualmente no hay estudiantes registrados";

		StringBuilder sb = new StringBuilder();
		StudentNode aux = top;

		while (aux != null) {
			sb.append("-------------------------------\n")
					.append("Estudiante:\t")
					.append(aux.getName())
					.append(" ")
					.append(aux.getLastName())
					.append("\n")
					.append("Facultad:\t")
					.append(aux.getFaculty())
					.append("\n")
					.append("Carrera:\t")
					.append(aux.getCareer())
					.append("\n")
					.append("Código Único del Estudiante:\t")
					.append(aux.getIdStudent())
					.append("\n")
					.append("Num de Cédula del Estudiante:\t")
					.append(aux.getIdCard())
					.append("\n")
					.append("Fecha de Creación: ")
					.append(aux.getCreationDate())
					.append("\n")
					.append("Fecha de Modificación: ")
					.append(aux.getModifiedDate())
					.append("\n");

			aux = aux.next;
		}

		return sb.toString();
	}
}
