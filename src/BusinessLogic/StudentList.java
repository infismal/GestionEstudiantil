package BusinessLogic;
import DataAccess.StudentDTO;
import Criteria.Criterion;


public class StudentList {
	
	private StudentNode Top, Bottom; 
	private int count;
	
	public StudentList()
	{
		Top = Bottom = null;
		count = 0;
	}
	
	public int getCount() {return count;}

	public StudentNode getTop() {return Top;}

	public boolean isEmpty() {return Top == null;}
	
	public void insert(StudentClass sc) {
		
		if(isEmpty())
		{
			Top = Bottom = new StudentNode(sc);
			count++;
			return;
		}
			
		Bottom = Bottom.Next = new StudentNode(sc);
		count++;
		
	}
	public void updateStudent(Integer idCard, String date) {   
		
	// Is necessary to replace strings types with enum ones in order not to mess up things when modifying ._.
		
		if (idCard == null || date == null){
	        throw new IllegalArgumentException("Datos inválidos");
	    }
		
		StudentNode aux = Top;
		
		while(aux != null)
		{
			if(idCard.equals(aux.getIdStudent()))
			{
				aux.setModifiedDate(date);
				return;
			}
			
			aux = aux.Next;
		}
		
		throw new IllegalArgumentException("Estudiante no encontrado");
	}
	
	public String search(Integer id) throws Exception {  // just some linear search
		
		if (id == null)
			throw new IllegalArgumentException("La cédula no puede ser nula.");
		   
		StudentNode aux = Top;
		
		while(aux != null)
		{
			if(id.equals(aux.getIdStudent()))
				return aux.getName();
			
			aux = aux.Next;
		}
		
		throw new Exception("El estudiante buscado no se encuentra registrado");
	}
	
	public StudentList search(Criterion myCriterion) {   //  need to use strategy ??
		
		StudentList list = new StudentList();
		
		StudentNode aux = Top;
		
		while(aux != null) {
			
			if(myCriterion.conditionIsSatisfied(aux.getStudentDTO()))
				list.insert(aux.getStudentDTO());
			
			aux = aux.Next;
		}
		
		return list;
		
	}
	public void delete(Integer id) throws Exception {
		
		if (id == null)
			throw new IllegalArgumentException("La cédula no puede ser nula.");
		
		if(isEmpty())
			throw new Exception("No se encuentra registrado ningún estudiante");
		
		if(Top.getIdStudent() == id)
		{
			if(Top == Bottom)
			{
				Top = Bottom = null;
				count = 0;
				return;
			}
			
			Top = Top.Next;
			count--;
			return;
		}
		
		StudentNode prev = Top, aux = Top.Next;
		
		while(aux != null)
		{
			if(aux.getIdStudent() == id)
			{
				prev.Next = aux.Next;
				count--;
				if(aux == Bottom)
					Bottom = prev;
				
				return;
			}
			prev = aux;
			aux = aux.Next;
		}
		
		throw new Exception("El estudiante requerido no se encuentra registrado");
		
	}
	
	public StudentNode[] toArray() {
		StudentNode[] array = new StudentNode[count];
		StudentNode aux = Top;
		for (int i = 0; i < count; i++) {
			array[i] = aux;
			aux = aux.Next;
		}
		return array;
	}

	public StudentNode binarySearch(int id) {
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

	public String compareSearches(int id) {
		long startLinear, endLinear, startBinary, endBinary;

		startLinear = System.nanoTime();
		try {
			search(id);
		} catch (Exception e) {}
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
		
		if(isEmpty())
			return "Actualmente no hay estudiantes registrados";
		
		StringBuilder sb = new StringBuilder();

		StudentNode aux = Top;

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
		    
		    

		    aux = aux.Next;
		}
		
		return sb.toString();
		
	}
	
}
