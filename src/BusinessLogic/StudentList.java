package BusinessLogic;

import Criteria.Criterion;

public class StudentList {

	private StudentNode top, bottom;
	private int count;

	/**
	 * Constructor que inicializa una lista de estudiantes vacia.
	 */
	public StudentList() {
		top = bottom = null;
		count = 0;
	}

	/**
	 * Obtiene la cantidad de estudiantes en la lista.
	 *
	 * @return el numero total de estudiantes almacenados
	 */
	public int getCount() {
		return count;
	}

	/**
	 * Obtiene el nodo superior (cabeza) de la lista de estudiantes.
	 *
	 * @return el primer nodo de la lista, o null si esta vacia
	 */
	public StudentNode getTop() {
		return top;
	}

	/**
	 * Verifica si la lista de estudiantes esta vacia.
	 *
	 * @return true si la lista no contiene estudiantes, false de lo contrario
	 */
	public boolean isEmpty() {
		return top == null;
	}

	/**
	 * Inserta un nuevo estudiante al final de la lista.
	 *
	 * @param sc el objeto StudentClass con los datos del estudiante a insertar
	 * @throws IllegalArgumentException si el parametro sc es null
	 */
	public void insert(StudentClass sc) throws IllegalArgumentException {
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

	/**
	 * Actualiza la fecha de modificacion de un estudiante identificado por su ID.
	 *
	 * @param id   la cedula del estudiante a actualizar
	 * @param date la nueva fecha de modificacion en formato de cadena
	 * @throws IllegalArgumentException si el id es null, la fecha es null,
	 *         si la lista esta vacia o si el estudiante no fue encontrado
	 */
	public void updateStudent(Integer id, String date) throws IllegalArgumentException {
		if (id == null) {
			throw new IllegalArgumentException("ID INVALIDO");
		}
		else if(date == null){
			throw new IllegalArgumentException("FECHA INVALIDA");
		}

		if (isEmpty()) {
			throw new IllegalArgumentException("No hay estudiantes registrados");
		}

		StudentNode aux = top;

		while (aux != null) {
			if (id.equals(aux.getId())) {
				aux.setModifiedDate(date);
				return;
			}

			aux = aux.getNext();
		}

		throw new IllegalArgumentException("Estudiante no encontrado");
	}

	/**
	 * Busca estudiantes que cumplan con el criterio especificado.
	 *
	 * @param myCriterion el criterio de busqueda a aplicar
	 * @return una nueva StudentList con los estudiantes que satisfacen el criterio
	 * @throws IllegalArgumentException si el criterio es null
	 */
	public StudentList search(Criterion myCriterion) throws IllegalArgumentException {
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

	/**
	 * Elimina un estudiante de la lista por su identificador (cedula).
	 *
	 * @param id la cedula del estudiante a eliminar
	 * @throws IllegalArgumentException si el id es null, la lista esta vacia
	 *         o si el estudiante no se encuentra registrado
	 */
	public void delete(Integer id) throws IllegalArgumentException {
		if (id == null)
			throw new IllegalArgumentException("La cedula no puede ser nula.");

		if (isEmpty())
			throw new IllegalArgumentException("No se encuentra registrado ningun estudiante");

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

		throw new IllegalArgumentException("El estudiante requerido no se encuentra registrado");
	}

	/**
	 * Convierte la lista de estudiantes en un arreglo de nodos.
	 *
	 * @return un arreglo de StudentNode con todos los estudiantes,
	 *         o un arreglo vacio si la lista esta vacia
	 */
	public StudentNode[] toArray() {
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

	/**
	 * Realiza una busqueda binaria de un estudiante por su ID.
	 * Internamente ordena el arreglo usando bubble sort antes de buscar.
	 *
	 * @param id la cedula del estudiante a buscar
	 * @return el StudentNode encontrado, o null si no se encuentra
	 */
	public StudentNode binarySearch(int id) throws IllegalArgumentException {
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

	/**
	 * Genera una representacion en texto de todos los estudiantes en la lista.
	 *
	 * @return un String con la informacion formateada de cada estudiante,
	 *         o un mensaje indicando que no hay estudiantes registrados
	 */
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
