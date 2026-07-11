package BusinessLogic;

public class SortedMethod {

	public static int[] bubbleSort(int[] array) throws Exception {
		if (array == null) {
			throw new IllegalArgumentException("El array no puede ser nulo");
		}

		int n = array.length;

		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (array[j] > array[j + 1]) {
					int aux = array[j];
					array[j] = array[j + 1];
					array[j + 1] = aux;
				}
			}
		}
		return array;
	}

	public static void bubbleSort(StudentNode[] array) throws Exception {
		if (array == null) {
			throw new IllegalArgumentException("El array no puede ser nulo");
		}

		int n = array.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (array[j].getIdStudent() > array[j + 1].getIdStudent()) {
					StudentNode aux = array[j];
					array[j] = array[j + 1];
					array[j + 1] = aux;
				}
			}
		}
	}

	public static void quickSort(int[] array, int left, int right) throws Exception {
		if (array == null) {
			throw new IllegalArgumentException("El array no puede ser nulo");
		}

		if (left < 0 || right >= array.length) {
			throw new IllegalArgumentException("Índices fuera de rango");
		}

		if (left < right) {
			int pivot = partition(array, left, right);
			quickSort(array, left, pivot - 1);
			quickSort(array, pivot + 1, right);
		}
	}

	private static int partition(int[] array, int left, int right) {
		int pivot = array[right];
		int i = left - 1;

		for (int j = left; j < right; j++) {
			if (array[j] <= pivot) {
				i++;
				int aux = array[i];
				array[i] = array[j];
				array[j] = aux;
			}
		}

		int aux = array[i + 1];
		array[i + 1] = array[right];
		array[right] = aux;

		return i + 1;
	}
}
