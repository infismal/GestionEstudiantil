package DataAccess;

import java.sql.Connection;
import BusinessLogic.StudentClass;
import java.sql.PreparedStatement;
import java.util.List;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
public class GradesDAO implements IDAO<GradesDTO> {

	@Override
	public List<GradesDTO> readAll() throws Exception {
	    List<GradesDTO> list = new ArrayList<>();

	    String query = """
	        SELECT 
	            m.IdGrade,

	            m.Grade1 AS Mate1, m.Grade2 AS Mate2, m.Grade3 AS Mate3, m.Grade4 AS Mate4, m.Grade5 AS Mate5,
	            p.Grade1 AS Physic1, p.Grade2 AS Physic2, p.Grade3 AS Physic3, p.Grade4 AS Physic4, p.Grade5 AS Physic5,
	            a.Grade1 AS Algebra1, a.Grade2 AS Algebra2, a.Grade3 AS Algebra3, a.Grade4 AS Algebra4, a.Grade5 AS Algebra5,
	            q.Grade1 AS Quimic1, q.Grade2 AS Quimic2, q.Grade3 AS Quimic3, q.Grade4 AS Quimic4, q.Grade5 AS Quimic5

	        FROM Mate m
	        INNER JOIN Physic p ON m.IdGrade = p.IdGrade
	        INNER JOIN Algebra a ON m.IdGrade = a.IdGrade
	        INNER JOIN Quimic q ON m.IdGrade = q.IdGrade
	        """;

	    try (
	        Connection conn = ConnectionDB.connect();
	        Statement stmt = conn.createStatement();
	        ResultSet rs = stmt.executeQuery(query)
	    ) {
	        while (rs.next()) {
	            int idGrade = rs.getInt("IdGrade");

	            float[] mate = {
	                rs.getFloat("Mate1"),
	                rs.getFloat("Mate2"),
	                rs.getFloat("Mate3"),
	                rs.getFloat("Mate4"),
	                rs.getFloat("Mate5")
	            };

	            float[] physic = {
	                rs.getFloat("Physic1"),
	                rs.getFloat("Physic2"),
	                rs.getFloat("Physic3"),
	                rs.getFloat("Physic4"),
	                rs.getFloat("Physic5")
	            };

	            float[] algebra = {
	                rs.getFloat("Algebra1"),
	                rs.getFloat("Algebra2"),
	                rs.getFloat("Algebra3"),
	                rs.getFloat("Algebra4"),
	                rs.getFloat("Algebra5")
	            };

	            float[] quimic = {
	                rs.getFloat("Quimic1"),
	                rs.getFloat("Quimic2"),
	                rs.getFloat("Quimic3"),
	                rs.getFloat("Quimic4"),
	                rs.getFloat("Quimic5")
	            };

	            GradesDTO sc = new GradesDTO();

	            sc.setIdStudent(idGrade);
	            sc.setGradesOfMath(mate);
	            sc.setGradesOfPhysic(physic);
	            sc.setGradesOfAlgebra(algebra);
	            sc.setGradesOfQuimic(quimic);

	            list.add(sc);
	        }
	    }

	    return list;
	}

	@Override
	public boolean create(GradesDTO object) throws Exception {
	    String queryMate 	= "INSERT INTO Mate (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) "
	    		+ "VALUES (?,?,?,?,?,?)";
	    String queryPhysic 	= "INSERT INTO Physic (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) "
	    		+ "VALUES (?,?,?,?,?,?)";
	    String queryAlgebra = "INSERT INTO Algebra (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) "
	    		+ "VALUES (?,?,?,?,?,?)";
	    String queryQuimic 	= "INSERT INTO Quimic (IdGrade,Grade1,Grade2,Grade3,Grade4,Grade5) "
	    		+ "VALUES (?,?,?,?,?,?)";

	    try (Connection conn = ConnectionDB.connect()) {
	        insertGrades(conn, queryMate, object.getIdStudent(), object.getGradesOfMath());
	        insertGrades(conn, queryPhysic, object.getIdStudent(), object.getGradesOfPhysic());
	        insertGrades(conn, queryAlgebra, object.getIdStudent(), object.getGradesOfAlgebra());
	        insertGrades(conn, queryQuimic, object.getIdStudent(), object.getGradesOfQuimic());
	    }

	    return true;
	}

	private void insertGrades(Connection conn, String query, int idStudent, float[] grades) throws Exception {
		try (PreparedStatement pt = conn.prepareStatement(query)) {
			pt.setInt(1, idStudent);
			
			for (int i = 0; i < grades.length; i++) {
				pt.setFloat(i + 2, grades[i]);
			}
			
			pt.executeUpdate();
		}
	}
	private void updateGrades(Connection conn, String query, int idStudent, float[] grades) throws Exception {
		try (PreparedStatement pt = conn.prepareStatement(query)) {
			pt.setInt(6, idStudent);
			for (int i = 0; i < grades.length; i++) {
				pt.setFloat(i + 1, grades[i]);
			}
			
			pt.executeUpdate();
		}
	}

	@Override
	public boolean update(GradesDTO entity) throws Exception {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean update(GradesDTO object,String subject) throws Exception {
		String queryMates 	= "UPDATE Mate SET Grade1 = ?, Grade2 = ?, Grade3 = ?, Grade4 = ?, Grade5 = ? WHERE IdGrade = ?";
		String queryPhysic 	= "UPDATE Physic SET Grade1 = ?, Grade2 = ?, Grade3 = ?, Grade4 = ?, Grade5 = ? WHERE IdGrade = ?";
		String queryAlgebra = "UPDATE Algebra SET Grade1 = ?, Grade2 = ?, Grade3 = ?, Grade4 = ?, Grade5 = ? WHERE IdGrade = ?";
		String queryQuimic 	= "UPDATE Quimic SET Grade1 = ?, Grade2 = ?, Grade3 = ?, Grade4 = ?, Grade5 = ? WHERE IdGrade = ?";
		try(Connection conn = ConnectionDB.connect()){
			switch(subject) {
			case "Mates" -> updateGrades(conn,queryMates,object.getIdStudent(),object.getGradesOfMath());
			case "Physic" -> updateGrades(conn,queryPhysic,object.getIdStudent(),object.getGradesOfPhysic());
			case "Algebra" -> updateGrades(conn,queryAlgebra,object.getIdStudent(),object.getGradesOfAlgebra());
			case "Quimic" -> updateGrades(conn,queryQuimic,object.getIdStudent(),object.getGradesOfQuimic());
			default -> throw new IllegalArgumentException("Materia no válida: " + subject);
		}
		}
		return true;
	}

	@Override
	public boolean delete(Integer id) throws Exception {
		// TODO Auto-generated method stub
		return false;
	}
	private void deleteGrades(Connection conn, String query, int idStudent) throws Exception {
		try (PreparedStatement pt = conn.prepareStatement(query)) {
			pt.setInt(1, idStudent);
			pt.executeUpdate();
		}
	}
	public boolean delete(GradesDTO object,String subject) throws Exception {
		String queryMates 	= "UPDATE Mate SET State = 'X', ModifiedDate = datetime('now','localtime')"
				+ " WHERE IdGrade = ?";
		String queryPhysic 	= "UPDATE Physic SET State = 'X', ModifiedDate = datetime('now','localtime')"
				+ " WHERE IdGrade = ?";
		String queryAlgebra = "UPDATE Algebra SET State = 'X', ModifiedDate = datetime('now','localtime')"
				+ " WHERE IdGrade = ?";
		String queryQuimic 	= "UPDATE Quimic SET State = 'X', ModifiedDate = datetime('now','localtime')"
				+ " WHERE IdGrade = ?";
		try(Connection conn = ConnectionDB.connect()){
			switch(subject) {
			case "Mates" -> deleteGrades(conn,queryMates,object.getIdStudent());
			case "Physic" -> deleteGrades(conn,queryPhysic,object.getIdStudent());
			case "Algebra" -> deleteGrades(conn,queryAlgebra,object.getIdStudent());
			case "Quimic" -> deleteGrades(conn,queryQuimic,object.getIdStudent());
			default -> throw new IllegalArgumentException("Materia no válida: " + subject);
		}
		}
		return true;
	}



}
