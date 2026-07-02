import BusinessLogic.StudentList;
import BusinessLogic.StudentTreeMate;
import DataAccess.StudentDAO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.GradesDTO;
import java.util.List;
public class app {

	void main() {
		StudentList sl = new StudentList();
		StudentTreeMate stm = new StudentTreeMate();
		StudentDAO sd = new StudentDAO();
		GradesDAO gd = new GradesDAO();
		
		try {
			List<StudentDTO> lista = sd.readAll();
			List<GradesDTO> listaGrades = gd.readAll();
			for (int i = 0; i < lista.size(); i++) {
				sl.insert(lista.get(i));;
			}
			for (int i = 0; i < listaGrades.size(); i++) {
				stm.insertNodeFromDB(listaGrades.get(i));
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		IO.println(sl.toString());
		stm.inOrder(stm.getRoot());
		
		
	}
}
