import BusinessLogic.StudentList;
import BusinessLogic.GradesTree;
import BusinessLogic.StudentClass;
import DataAccess.StudentDAO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.GradesDTO;
import java.util.List;
public class app {

	void main() {
		GradesTree stm = new GradesTree();
		GradesDAO gd = new GradesDAO();
		StudentList sl = new StudentList();
		StudentDAO sd = new StudentDAO();
		Float[] x = {0.0f,0.0f,0.0f,0.0f};
		
		try {
			List<StudentDTO> lista = sd.readAll();
			List<GradesDTO> listag = gd.readAll();
			for (int i = 0; i < lista.size(); i++) {
				StudentClass sc = new StudentClass(lista.get(i),listag.get(i)); 
				sl.insert(sc);
				stm.insertNodeFromDB(sc);
			}
			IO.println(sl.toString());
			stm.inOrder(stm.getRoot());
			StudentClass sc = new StudentClass();
			sc.updateStudent(sl, stm, 22,"Math",x);
			IO.println("==================");
			IO.println(sl.toString());
			stm.inOrder(stm.getRoot());
			
			stm.inOrder(stm.getRoot());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
