package DataAccess;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO implements IDAO<StudentDTO> {

	@Override
	public boolean create(StudentDTO st) throws Exception {
		String sql = "INSERT INTO Student (Name, LastName, IdCard, Career, Faculty) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = ConnectionDB.connect();
			 PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			stmt.setString(1, st.getName());
			stmt.setString(2, st.getLastName());
			stmt.setInt(3, st.getId());
			stmt.setString(4, st.getCareer());
			stmt.setString(5, st.getFaculty());
			stmt.executeUpdate();
			try (ResultSet keys = stmt.getGeneratedKeys()) {
				if (keys.next()) st.setIdStudent(keys.getInt(1));
			}
			return true;
		}
	}

	public int createStudent(Integer id, String name, String lastName, String career, String faculty) throws Exception {
		String sql = "INSERT INTO Student (Name, LastName, IdCard, Career, Faculty) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = ConnectionDB.connect();
			 PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			stmt.setString(1, name);
			stmt.setString(2, lastName);
			stmt.setInt(3, id);
			stmt.setString(4, career);
			stmt.setString(5, faculty);
			stmt.executeUpdate();
			try (ResultSet keys = stmt.getGeneratedKeys()) {
				if (keys.next()) return keys.getInt(1);
			}
			throw new Exception("No se pudo obtener el ID generado");
		}
	}

	@Override
	public List<StudentDTO> readAll() throws Exception {
		List<StudentDTO> lista = new ArrayList<>();
		String sql = "SELECT * FROM Student WHERE State = 'A'";
		try (Connection conn = ConnectionDB.connect();
			 Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				StudentDTO st = new StudentDTO();
				st.setIdStudent(rs.getInt("IdStudent"));
				st.setId(rs.getInt("IdCard"));
				st.setName(rs.getString("Name"));
				st.setLastName(rs.getString("LastName"));
				st.setCareer(rs.getString("Career"));
				st.setFaculty(rs.getString("Faculty"));
				st.setState(rs.getString("State"));
				st.setCreationDate(rs.getString("CreationDate"));
				st.setModifiedDate(rs.getString("ModifiedDate"));
				lista.add(st);
			}
		}
		return lista;
	}

	public String updateDate(int id) throws Exception {
		String query = "SELECT ModifiedDate FROM Student WHERE IdStudent = ? AND State = 'A'";
		try (Connection conn = ConnectionDB.connect();
			 PreparedStatement stmt = conn.prepareStatement(query)) {
			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) return rs.getString("ModifiedDate");
				return null;
			}
		}
	}

	public boolean update(int id) throws Exception {
		String sql = "UPDATE Student SET ModifiedDate = datetime('now','localtime') WHERE IdStudent = ?";
		try (Connection conn = ConnectionDB.connect();
			 PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			return stmt.executeUpdate() > 0;
		}
	}

	@Override
	public boolean delete(Integer id) throws Exception {
		String sql = "UPDATE Student SET State = 'X', ModifiedDate = datetime('now','localtime') WHERE IdStudent = ?";
		try (Connection conn = ConnectionDB.connect();
			 PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			return stmt.executeUpdate() > 0;
		}
	}

	@Override
	public boolean update(StudentDTO entity) throws Exception {
		return false;
	}

}
