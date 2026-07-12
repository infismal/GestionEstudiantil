package BusinessLogic;

public class SortedMethod {

	public static void bubbleSort(StudentNode[] array) throws Exception {
		if (array == null) {
			throw new IllegalArgumentException("El array no puede ser nulo");
		}

		int n = array.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (array[j].getId() > array[j + 1].getId()) {
					StudentNode aux = array[j];
					array[j] = array[j + 1];
					array[j + 1] = aux;
				}
			}
		}
	}
}
