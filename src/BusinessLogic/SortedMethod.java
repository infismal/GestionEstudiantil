package BusinessLogic;

public class SortedMethod {

	
	public static int[] bubbleSort(int[] array) {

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
	
	public static void bubbleSort(StudentNode[] array) {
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

	public static void quickSort(StudentNode[] array, int left, int right) {

	    if (left < right) {

	        int pivot = partition(array, left, right);

	        quickSort(array, left, pivot - 1);
	        quickSort(array, pivot + 1, right);

	    }
	}


	private static int partition(StudentNode[] array, int left, int right) {

	    int pivot = array[right].getIdStudent();

	    int i = left - 1;

	    for (int j = left; j < right; j++) {

	        if (array[j].getIdStudent() <= pivot) {

	            i++;

	            StudentNode aux = array[i];
	            array[i] = array[j];
	            array[j] = aux;
	        }
	    }

	    StudentNode aux = array[i + 1];
	    array[i + 1] = array[right];
	    array[right] = aux;


	    return i + 1;
	}
}
