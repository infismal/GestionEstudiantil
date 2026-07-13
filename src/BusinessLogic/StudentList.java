package BusinessLogic;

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

		bottom.setNext(new StudentNode(sc));
		bottom = bottom.getNext();
		count++;
	}

	public void updateStudent(Integer id, String date) throws Exception {
		if (id == null) {
			throw new IllegalArgumentException("ID INVALIDO");
		}
		else if(date == null){
			throw new IllegalArgumentException("FECHA INVALIDA");
		}

		if (isEmpty()) {
			throw new Exception("No hay estudiantes registrados");
		}

		StudentNode aux = top;

		while (aux != null) {
			if (id.equals(aux.getId())) {
				aux.setModifiedDate(date);
				return;
			}

			aux = aux.getNext();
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
			aux = aux.getNext();
		}

		return list;
	}

	public void delete(Integer id) throws Exception {
		if (id == null)
			throw new IllegalArgumentException("La cedula no puede ser nula.");

		if (isEmpty())
			throw new Exception("No se encuentra registrado ningun estudiante");

		if (top.getId().equals(id)) {
			if (top == bottom) {
				top = bottom = null;
				count = 0;
				return;
			}

			top = top.getNext();
			count--;
			return;
		}

		StudentNode prev = top, aux = top.getNext();

		while (aux != null) {
			if (aux.getId().equals(id)) {
				prev.setNext(aux.getNext());
				count--;
				if (aux == bottom)
					bottom = prev;

				return;
			}
			prev = aux;
			aux = aux.getNext();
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
			aux = aux.getNext();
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
			if (array[mid].getId() == id)
				return array[mid];
			if (array[mid].getId() < id)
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
			if (array[i].getId() == id)
				break;
		}
		endLinear = System.nanoTime();

		startBinary = System.nanoTime();
		binarySearch(id);
		endBinary = System.nanoTime();

		long timeLinear = endLinear - startLinear;
		long timeBinary = endBinary - startBinary;

		StringBuilder sb = new StringBuilder();
		sb.append("=== Comparacion de busquedas para ID: ").append(id).append(" ===\n");
		sb.append("Lineal:  ").append(timeLinear).append(" ns\n");
		sb.append("Binaria: ").append(timeBinary).append(" ns\n");
		if (timeBinary > 0)
			sb.append("La binaria fue ").append(timeLinear / timeBinary).append("x mas rapida");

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
					.append("ID del Estudiante:\t")
					.append(aux.getId())
					.append("\n")
					.append("Fecha de Creacion: ")
					.append(aux.getCreationDate())
					.append("\n")
					.append("Fecha de Modificacion: ")
					.append(aux.getModifiedDate())
					.append("\n");

			aux = aux.getNext();
		}

		return sb.toString();
	}
}
