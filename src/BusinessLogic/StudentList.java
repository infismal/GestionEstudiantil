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
	public void updateStudent(Integer idCard, StudentClass student) {   
		
	// Is necessary to replace strings types with enum ones in order not to mess up things when modifying ._.
		
		if (idCard == null || student == null) {
	        throw new IllegalArgumentException("Datos inválidos");
	    }
		
		StudentNode aux = Top;
		
		while(aux != null)
		{
			if(idCard.equals(aux.getIdCard()))
			{
				aux.setIdStudent(student.getIdStudent());
				aux.setName(student.getName());
				aux.setLastName(student.getLastName());
				aux.setIdCard(student.getIdCard());
				aux.setCareer(student.getCareer());
				aux.setState(student.getState());
				aux.setCreationDate(student.getCreationDate());
				aux.setModifiedDate(student.getModifiedDate());
				return;
			}
			
			aux = aux.Next;
		}
		
		throw new IllegalArgumentException("Estudiante no encontrado");
	}
	
	public int search(Integer idCard) throws Exception {  // just some linear search
		
		if (idCard == null)
			throw new IllegalArgumentException("La cédula no puede ser nula.");
		   
		StudentNode aux = Top;
		
		while(aux != null)
		{
			if(idCard.equals(aux.getIdCard()))
				return aux.getIdStudent();
			
			aux = aux.Next;
		}
		
		throw new Exception("El estudiante buscado no se encuentra registrado");
	}
	
	public StudentList search(Criterion myCriterion) {   //  need to use strategy ??
		
		StudentList list = new StudentList();
		
		StudentNode aux = Top;
		
		while(aux != null) {
			
			StudentClass myStudent = aux.getStudentClass();
			
			if(myCriterion.conditionIsSatisfied(myStudent))
				list.insert(myStudent);
			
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
		      .append("\n");

		    aux = aux.Next;
		}
		
		return sb.toString();
		
	}
	
}
