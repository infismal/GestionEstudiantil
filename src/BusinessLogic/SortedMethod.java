package BusinessLogic;

public class SortedMethod {

	public static void bubbleSort(StudentNode[] array) throws IllegalArgumentException {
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

	public static void bubbleSort(double[] array) throws IllegalArgumentException {
		bubbleSort(array, null);
	}

	public static void bubbleSort(double[] array, int[] counter) throws IllegalArgumentException {
		if (array == null) {
			throw new IllegalArgumentException("El array no puede ser nulo");
		}

		int n = array.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (counter != null) counter[0]++;
				if (array[j] > array[j + 1]) {
					double aux = array[j];
					array[j] = array[j + 1];
					array[j + 1] = aux;
				}
			}
		}
	}

	public static void quickSort(double[] array) throws IllegalArgumentException {
		quickSort(array, null);
	}

	public static void quickSort(double[] array, int[] counter) throws IllegalArgumentException {
		if (array == null) {
			throw new IllegalArgumentException("El array no puede ser nulo");
		}
		quickSort(array, 0, array.length - 1, counter);
	}

	private static void quickSort(double[] array, int low, int high, int[] counter) {
		if (low < high) {
			int pivotIndex = partition(array, low, high, counter);
			quickSort(array, low, pivotIndex - 1, counter);
			quickSort(array, pivotIndex + 1, high, counter);
		}
	}

	private static int partition(double[] array, int low, int high, int[] counter) {
		double pivot = array[high];
		int i = low - 1;

		for (int j = low; j < high; j++) {
			if (counter != null) counter[0]++;
			if (array[j] <= pivot) {
				i++;
				double temp = array[i];
				array[i] = array[j];
				array[j] = temp;
			}
		}

		double temp = array[i + 1];
		array[i + 1] = array[high];
		array[high] = temp;

		return i + 1;
	}
}
