import BusinessLogic.StudentList;
import BusinessLogic.GradesTree;
import BusinessLogic.StudentClass;
import DataAccess.StudentDAO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.GradesDTO;
import BusinessLogic.LeaderBoard;
import java.util.List;
public class app {

	void main() {
		GradesTree stm = new GradesTree();
		GradesDAO gd = new GradesDAO();
		StudentList sl = new StudentList();
		StudentDAO sd = new StudentDAO();
		LeaderBoard lb = new LeaderBoard();
		
		try {
			List<StudentDTO> lista = sd.readAll();
			List<GradesDTO> listag = gd.readAll();
			for (int i = 0; i < lista.size(); i++) {
				StudentClass sc = new StudentClass(lista.get(i),listag.get(i)); 
				sl.insert(sc);
				stm.insertNodeFromDB(sc);
			}
//			IO.println(sl.toString());
//			stm.inOrderPrint(stm.getRoot());
			float[][] top = lb.mediaGrades(sl, stm, "Math");
			for (int i = 0; i < top[1].length; i++) {
				IO.println("Estudiante: " + top[0][i] + " Promedio: " + top[1][i]);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
