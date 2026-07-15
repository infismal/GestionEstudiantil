package DataAccess;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO implements IDAO<StudentDTO> {

	/**
	 * Crea un nuevo registro de estudiante en la base de datos.
	 *
	 * @param id      la cedula del estudiante
	 * @param name    el nombre del estudiante
	 * @param lastName el apellido del estudiante
	 * @param career  la carrera del estudiante
	 * @param faculty la facultad del estudiante
	 * @return la cedula del estudiante insertado
	 * @throws SQLException si ocurre un error al acceder a la base de datos
	 */
	public int createStudent(Integer id, String name, String lastName, String career, String faculty)
			throws SQLException {
		String sql = "INSERT INTO Student (Name, LastName, IdCard, Career, Faculty) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = ConnectionDB.connect();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, name);
			stmt.setString(2, lastName);
			stmt.setInt(3, id);
			stmt.setString(4, career);
			stmt.setString(5, faculty);
			stmt.executeUpdate();
			return id;
		}
	}

	@Override
	public List<StudentDTO> readAll() throws SQLException {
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

	public String updateDate(int id) throws SQLException {
		String query = "SELECT ModifiedDate FROM Student WHERE IdCard = ? AND State = 'A'";
		try (Connection conn = ConnectionDB.connect();
				PreparedStatement stmt = conn.prepareStatement(query)) {
			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next())
					return rs.getString("ModifiedDate");
				return null;
			}
		}
	}

	public boolean update(int id) throws SQLException {
		String sql = "UPDATE Student SET ModifiedDate = datetime('now','localtime') WHERE IdCard = ?";
		try (Connection conn = ConnectionDB.connect();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			return stmt.executeUpdate() > 0;
		}
	}

	@Override
	public boolean delete(Integer id) throws SQLException {
		String sql = "UPDATE Student SET State = 'X', ModifiedDate = datetime('now','localtime') WHERE IdCard = ?";
		try (Connection conn = ConnectionDB.connect();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			return stmt.executeUpdate() > 0;
		}
	}

	@Override
	public boolean create(StudentDTO entity) throws SQLException {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'create'");
	}

}
