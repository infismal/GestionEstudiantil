package UserInterface;

import BusinessLogic.*;
import DataAccess.*;
import Criteria.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainFrame extends JFrame {

	private static final Color BG_MAIN = new Color(241, 245, 249);
	private static final Color BG_SIDEBAR = new Color(15, 23, 42);
	private static final Color BG_SIDEBAR_BOTTOM = new Color(30, 41, 59);
	private static final Color BG_CARD = new Color(255, 255, 255);
	private static final Color BORDER_LIGHT = new Color(226, 232, 240);
	private static final Color TEXT_ON_DARK = new Color(226, 232, 240);
	private static final Color TEXT_MUTED = new Color(148, 163, 184);
	private static final Color TEXT_DARK = new Color(30, 41, 59);
	private static final Color ACCENT = new Color(59, 130, 246);
	private static final Color ACCENT_PURPLE = new Color(139, 92, 246);
	private static final Color SIDEBAR_HOVER = new Color(30, 41, 59);
	private static final Color SIDEBAR_ACTIVE = new Color(59, 130, 246);
	private static final Color SHADOW = new Color(0, 0, 0, 25);

	private StudentList list;
	private GradesTree tree;
	private StudentDAO studentDAO;
	private GradesDAO gradesDAO;
	private Reports reports;
	private Averages averages;
	private JLabel statusLabel;
	private JPanel contentArea;
	private int activeOption = -1;

	public MainFrame() {
		list = new StudentList();
		tree = new GradesTree();
		studentDAO = new StudentDAO();
		gradesDAO = new GradesDAO();
		reports = new Reports();
		averages = new Averages();

		setTitle("Sistema de Gestion Estudiantil");
		setSize(920, 640);
		setMinimumSize(new Dimension(780, 520));
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		getContentPane().setBackground(BG_MAIN);
		setLayout(new BorderLayout());

		try {
			loadData();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}

		add(createSidebar(), BorderLayout.WEST);
		add(createMainArea(), BorderLayout.CENTER);
	}

	private JPanel createSidebar() {
		JPanel sidebar = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				GradientPaint gp = new GradientPaint(0, 0, BG_SIDEBAR, 0, getHeight(), BG_SIDEBAR_BOTTOM);
				g2.setPaint(gp);
				g2.fillRect(0, 0, getWidth(), getHeight());
				g2.dispose();
			}
		};
		sidebar.setOpaque(false);
		sidebar.setPreferredSize(new Dimension(224, 0));
		sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

		// Brand
		JPanel brand = new JPanel();
		brand.setOpaque(false);
		brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
		brand.setBorder(new EmptyBorder(24, 20, 20, 20));
		brand.setMaximumSize(new Dimension(224, 100));

		JLabel logo = new JLabel("\u25C6");
		logo.setFont(new Font("SansSerif", Font.PLAIN, 26));
		logo.setForeground(ACCENT);
		logo.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel appName = new JLabel("POLI-GESTION");
		appName.setFont(new Font("SansSerif", Font.BOLD, 15));
		appName.setForeground(TEXT_ON_DARK);
		appName.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel appSub = new JLabel("Escuela Politecnica Nacional");
		appSub.setFont(new Font("SansSerif", Font.PLAIN, 10));
		appSub.setForeground(TEXT_MUTED);
		appSub.setAlignmentX(Component.LEFT_ALIGNMENT);

		brand.add(logo);
		brand.add(Box.createVerticalStrut(10));
		brand.add(appName);
		brand.add(Box.createVerticalStrut(2));
		brand.add(appSub);
		sidebar.add(brand);

		sidebar.add(createSidebarSeparator());
		sidebar.add(Box.createVerticalStrut(8));

		// Section: Gestion
		sidebar.add(createSectionLabel("GESTION"));
		sidebar.add(Box.createVerticalStrut(4));
		sidebar.add(createSidebarButton("  Nuevo Estudiante", 1));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Listar Estudiantes", 2));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Buscar", 3));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Eliminar", 4));

		sidebar.add(Box.createVerticalStrut(8));
		sidebar.add(createSidebarSeparator());
		sidebar.add(Box.createVerticalStrut(8));

		// Section: Notas
		sidebar.add(createSectionLabel("NOTAS"));
		sidebar.add(Box.createVerticalStrut(4));
		sidebar.add(createSidebarButton("  Modificar nota", 5));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Consultar notas", 6));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Calcular promedios", 7));

		sidebar.add(Box.createVerticalStrut(8));
		sidebar.add(createSidebarSeparator());
		sidebar.add(Box.createVerticalStrut(8));

		// Section: Herramientas
		sidebar.add(createSectionLabel("ORDENAMIENTOS"));
		sidebar.add(Box.createVerticalStrut(4));
		sidebar.add(createSidebarButton("  Ordenar", 8));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Mostrar Ranking", 9));

		sidebar.add(Box.createVerticalStrut(8));
		sidebar.add(createSidebarSeparator());
		sidebar.add(Box.createVerticalStrut(8));

		// Section: Datos
		sidebar.add(createSectionLabel("DATOS"));
		sidebar.add(Box.createVerticalStrut(4));
		sidebar.add(createSidebarButton("  Ver arbol", 10));
		sidebar.add(Box.createVerticalStrut(2));
		sidebar.add(createSidebarButton("  Exportar reportes", 11));

		sidebar.add(Box.createVerticalGlue());

		sidebar.add(createSidebarSeparator());

		statusLabel = new JLabel("  " + list.getCount() + " estudiantes");
		statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
		statusLabel.setForeground(TEXT_MUTED);
		statusLabel.setBorder(new EmptyBorder(12, 16, 12, 16));
		statusLabel.setMaximumSize(new Dimension(224, 40));
		sidebar.add(statusLabel);

		return sidebar;
	}

	private JSeparator createSidebarSeparator() {
		JSeparator sep = new JSeparator();
		sep.setMaximumSize(new Dimension(224, 1));
		sep.setForeground(new Color(51, 65, 85));
		return sep;
	}

	private JLabel createSectionLabel(String text) {
		JLabel label = new JLabel(text);
		label.setFont(new Font("SansSerif", Font.BOLD, 9));
		label.setForeground(new Color(100, 116, 139));
		label.setBorder(new EmptyBorder(0, 20, 0, 0));
		label.setAlignmentX(Component.LEFT_ALIGNMENT);
		label.setMaximumSize(new Dimension(224, 16));
		return label;
	}

	private JButton createSidebarButton(String text, int optionIndex) {
		JButton btn = new JButton(text) {
			private boolean hovering = false;

			{
				addMouseListener(new MouseAdapter() {
					@Override
					public void mouseEntered(MouseEvent e) {
						hovering = true;
						repaint();
					}

					@Override
					public void mouseExited(MouseEvent e) {
						hovering = false;
						repaint();
					}
				});
			}

			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

				boolean isActive = optionIndex == activeOption;

				if (isActive) {
					g2.setColor(new Color(59, 130, 246, 30));
					g2.fillRoundRect(4, 2, getWidth() - 8, getHeight() - 4, 8, 8);
					g2.setColor(SIDEBAR_ACTIVE);
					g2.fillRoundRect(0, 6, 3, getHeight() - 12, 2, 2);
				} else if (hovering) {
					g2.setColor(SIDEBAR_HOVER);
					g2.fillRoundRect(4, 2, getWidth() - 8, getHeight() - 4, 8, 8);
				}

				g2.dispose();
				super.paintComponent(g);
			}
		};
		btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
		btn.setForeground(TEXT_ON_DARK);
		btn.setHorizontalAlignment(SwingConstants.LEFT);
		btn.setFocusPainted(false);
		btn.setBorderPainted(false);
		btn.setContentAreaFilled(false);
		btn.setOpaque(false);
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.setMaximumSize(new Dimension(224, 34));
		btn.setPreferredSize(new Dimension(224, 34));
		btn.setBorder(new EmptyBorder(0, 16, 0, 16));
		btn.addActionListener(e -> {
			activeOption = optionIndex;
			executeOption(optionIndex);
		});
		return btn;
	}

	private JPanel createMainArea() {
		JPanel main = new JPanel(new BorderLayout());
		main.setBackground(BG_MAIN);

		main.add(createTopBar(), BorderLayout.NORTH);

		contentArea = new JPanel();
		contentArea.setBackground(BG_MAIN);
		contentArea.setLayout(new GridBagLayout());
		contentArea.setBorder(new EmptyBorder(16, 24, 24, 24));
		showDashboard();
		main.add(contentArea, BorderLayout.CENTER);

		return main;
	}

	private JPanel createTopBar() {
		JPanel bar = new JPanel(new BorderLayout());
		bar.setBackground(BG_CARD);
		bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT));
		bar.setPreferredSize(new Dimension(0, 52));

		JLabel title = new JLabel("  Panel de control");
		title.setFont(new Font("SansSerif", Font.BOLD, 14));
		title.setForeground(TEXT_DARK);
		bar.add(title, BorderLayout.WEST);

		JLabel version = new JLabel("v1.6 Alpha  ");
		version.setFont(new Font("SansSerif", Font.PLAIN, 11));
		version.setForeground(TEXT_MUTED);
		bar.add(version, BorderLayout.EAST);

		return bar;
	}

	private void showDashboard() {
		contentArea.removeAll();
		contentArea.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();

		// Title
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 4;
		gbc.weightx = 1;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.anchor = GridBagConstraints.NORTHWEST;
		gbc.insets = new Insets(0, 0, 16, 0);
		JLabel dashTitle = new JLabel("Resumen");
		dashTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
		dashTitle.setForeground(TEXT_DARK);
		contentArea.add(dashTitle, gbc);

		// Cards vertical
		gbc.gridwidth = 1;
		gbc.gridy = 1;
		gbc.gridx = 0;
		gbc.weightx = 1;
		gbc.insets = new Insets(0, 0, 12, 0);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		contentArea.add(wrapWithShadow(createInfoCard(
				"\u2795", "Estudiantes registrados", String.valueOf(list.getCount()), ACCENT)), gbc);

		gbc.gridy = 2;
		gbc.insets = new Insets(0, 0, 0, 0);
		contentArea.add(wrapWithShadow(createAveragesCard()), gbc);

		contentArea.revalidate();
		contentArea.repaint();
	}

	private JPanel wrapWithShadow(JPanel card) {
		JPanel wrapper = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(SHADOW);
				g2.fill(new RoundRectangle2D.Float(3, 5, getWidth() - 6, getHeight() - 4, 12, 12));
				g2.dispose();
			}
		};
		wrapper.setOpaque(false);
		wrapper.setLayout(new BorderLayout());
		wrapper.setBorder(new EmptyBorder(4, 4, 4, 4));
		wrapper.add(card, BorderLayout.CENTER);
		return wrapper;
	}

	private JPanel createInfoCard(String icon, String label, String value, Color accent) {
		JPanel card = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(BG_CARD);
				g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
				g2.setColor(accent);
				g2.fillRoundRect(0, 0, 4, getHeight(), 2, 2);
				g2.dispose();
			}
		};
		card.setOpaque(false);
		card.setLayout(new BorderLayout());
		card.setBorder(new EmptyBorder(16, 18, 16, 16));
		card.setPreferredSize(new Dimension(200, 110));

		JLabel iconLbl = new JLabel(icon);
		iconLbl.setFont(new Font("SansSerif", Font.PLAIN, 18));
		iconLbl.setForeground(accent);
		card.add(iconLbl, BorderLayout.WEST);

		JPanel textPanel = new JPanel();
		textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
		textPanel.setOpaque(false);

		JLabel valLbl = new JLabel(label);
		valLbl.setFont(new Font("SansSerif", Font.BOLD, 16));
		valLbl.setForeground(TEXT_DARK);
		valLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel lblLbl = new JLabel(value);
		lblLbl.setFont(new Font("SansSerif", Font.PLAIN, 22));
		lblLbl.setForeground(accent);
		lblLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

		textPanel.add(valLbl);
		textPanel.add(Box.createVerticalStrut(2));
		textPanel.add(lblLbl);
		card.add(textPanel, BorderLayout.CENTER);

		return card;
	}

	private JPanel createAveragesCard() {
		String[][] data = calculateSubjectAverages();

		JPanel card = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(BG_CARD);
				g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
				g2.setColor(ACCENT_PURPLE);
				g2.fillRoundRect(0, 0, 4, getHeight(), 2, 2);
				g2.dispose();
			}
		};
		card.setOpaque(false);
		card.setLayout(new BorderLayout());
		card.setBorder(new EmptyBorder(16, 18, 16, 16));
		card.setPreferredSize(new Dimension(340, 140));

		JPanel textPanel = new JPanel();
		textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
		textPanel.setOpaque(false);

		JLabel title = new JLabel("PROMEDIO POR MATERIA");
		title.setFont(new Font("SansSerif", Font.BOLD, 16));
		title.setForeground(TEXT_DARK);
		title.setAlignmentX(Component.LEFT_ALIGNMENT);

		JPanel listPanel = new JPanel();
		listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
		listPanel.setOpaque(false);

		for (int i = 0; i < data.length; i++) {
			JLabel item = new JLabel(data[i][0] + "  " + data[i][1]);
			item.setFont(new Font("SansSerif", Font.PLAIN, 13));
			item.setForeground(TEXT_DARK);
			item.setAlignmentX(Component.LEFT_ALIGNMENT);
			listPanel.add(item);
			listPanel.add(Box.createVerticalStrut(4));
		}

		textPanel.add(title);
		textPanel.add(Box.createVerticalStrut(10));
		textPanel.add(listPanel);
		card.add(textPanel, BorderLayout.CENTER);

		return card;
	}

	private String[][] calculateSubjectAverages() {
		double sumMath = 0, sumPhysic = 0, sumAlgebra = 0, sumChemistry = 0;
		int countMath = 0, countPhysic = 0, countAlgebra = 0, countChemistry = 0;

		StudentNode aux = list.getTop();
		while (aux != null) {
			TreeNode node = tree.findNode(aux.getId());
			if (node != null) {
				if (node.getGradesMath() != null) {
					double avg = 0;
					for (double g : node.getGradesMath())
						avg += g;
					sumMath += avg / node.getGradesMath().length;
					countMath++;
				}
				if (node.getGradesPhysic() != null) {
					double avg = 0;
					for (double g : node.getGradesPhysic())
						avg += g;
					sumPhysic += avg / node.getGradesPhysic().length;
					countPhysic++;
				}
				if (node.getGradesAlgebra() != null) {
					double avg = 0;
					for (double g : node.getGradesAlgebra())
						avg += g;
					sumAlgebra += avg / node.getGradesAlgebra().length;
					countAlgebra++;
				}
				if (node.getGradesChemistry() != null) {
					double avg = 0;
					for (double g : node.getGradesChemistry())
						avg += g;
					sumChemistry += avg / node.getGradesChemistry().length;
					countChemistry++;
				}
			}
			aux = aux.getNext();
		}

		return new String[][] {
				{ "Matematica", countMath > 0 ? String.format("%.2f", sumMath / countMath) : "--" },
				{ "Fisica", countPhysic > 0 ? String.format("%.2f", sumPhysic / countPhysic) : "--" },
				{ "Algebra", countAlgebra > 0 ? String.format("%.2f", sumAlgebra / countAlgebra) : "--" },
				{ "Quimica", countChemistry > 0 ? String.format("%.2f", sumChemistry / countChemistry) : "--" }
		};
	}

	private void loadData() throws Exception {
		list = new StudentList();
		tree = new GradesTree();
		List<StudentDTO> students = studentDAO.readAll();
		List<GradesDTO> gradesList = gradesDAO.readAll();
		for (int i = 0; i < students.size(); i++) {
			StudentClass sc = new StudentClass(students.get(i), gradesList.get(i));
			list.insert(sc);
			tree.insertNodeFromDB(sc);
		}
	}

	private void refreshStatus() {
		if (statusLabel != null) {
			statusLabel.setText("  " + list.getCount() + " estudiantes");
		}
	}

	private StudentNode selectStudent() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes registrados");
			return null;
		}

		StudentNode[] array = list.toArray();
		String[] items = new String[array.length];
		for (int i = 0; i < array.length; i++) {
			items[i] = array[i].getId() + " - " + array[i].getName() + " " + array[i].getLastName();
		}

		JList<String> jlist = new JList<>(items);
		jlist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		jlist.setFont(new Font("Monospaced", Font.PLAIN, 13));
		JScrollPane scrollPane = new JScrollPane(jlist);
		scrollPane.setPreferredSize(new Dimension(380, 280));

		int result = JOptionPane.showConfirmDialog(this, scrollPane, "Seleccione estudiante",
				JOptionPane.OK_CANCEL_OPTION);
		if (result == JOptionPane.OK_OPTION && jlist.getSelectedIndex() >= 0) {
			return array[jlist.getSelectedIndex()];
		}
		return null;
	}

	private String[] getFaculties() {
		Set<String> faculties = new HashSet<>();
		StudentNode aux = list.getTop();
		while (aux != null) {
			faculties.add(aux.getFaculty());
			aux = aux.getNext();
		}
		return faculties.toArray(new String[0]);
	}

	private String[] getCareers() {
		Set<String> careers = new HashSet<>();
		StudentNode aux = list.getTop();
		while (aux != null) {
			careers.add(aux.getCareer());
			aux = aux.getNext();
		}
		return careers.toArray(new String[0]);
	}

	private String selectFaculty() {
		String[] faculties = getFaculties();
		if (faculties.length == 0) {
			JOptionPane.showMessageDialog(this, "No hay facultades registradas");
			return null;
		}
		String selected = (String) JOptionPane.showInputDialog(this, "Seleccione facultad:",
				"Facultad", JOptionPane.QUESTION_MESSAGE, null, faculties, faculties[0]);
		return selected;
	}

	private String selectCareer() {
		String[] careers = getCareers();
		if (careers.length == 0) {
			JOptionPane.showMessageDialog(this, "No hay carreras registradas");
			return null;
		}
		String selected = (String) JOptionPane.showInputDialog(this, "Seleccione carrera:",
				"Carrera", JOptionPane.QUESTION_MESSAGE, null, careers, careers[0]);
		return selected;
	}

	private Map<String, String[]> getFacultiesCareersEPN() {
		Map<String, String[]> map = new HashMap<>();
		map.put("Ciencias", new String[] { "Economia", "Fisica", "Matematica", "Matematica Aplicada" });
		map.put("Ciencias Administrativas",
				new String[] { "Administracion de Empresas", "Ingenieria de la Produccion" });
		map.put("Geologia y Petroleos", new String[] { "Geologia", "Petroleos" });
		map.put("Ingenieria Civil y Ambiental", new String[] { "Ingenieria Ambiental", "Ingenieria Civil" });
		map.put("Ingenieria Electrica y Electronica", new String[] { "Electricidad", "Electronica y Automatizacion",
				"Tecnologias de la Informacion", "Telecomunicaciones" });
		map.put("Ingenieria Mecanica", new String[] { "Materiales", "Mecanica", "Mecatronica" });
		map.put("Ingenieria Quimica y Agroindustria", new String[] { "Agroindustria", "Ingenieria Quimica" });
		map.put("Ingenieria de Sistemas", new String[] { "Computacion", "Ciencia de Datos e Inteligencia Artificial",
				"Software", "Sistemas de Informacion" });
		return map;
	}

	private void executeOption(int option) {
		try {
			switch (option) {
				case 1 -> registerStudent();
				case 2 -> showStudents();
				case 3 -> searchStudent();
				case 4 -> deleteStudent();
				case 5 -> updateGrade();
				case 6 -> consultGrades();
				case 7 -> calculateAverage();
				case 8 -> sortStudents();
				case 9 -> compareSorts();
				case 10 -> showTree();
				case 11 -> showReports();
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
		}
	}

	private void registerStudent() throws Exception {
		JTextField idCardField = new JTextField();
		JTextField nameField = new JTextField();
		JTextField lastNameField = new JTextField();

		Map<String, String[]> facultiesCareers = getFacultiesCareersEPN();
		String[] faculties = facultiesCareers.keySet().toArray(new String[0]);

		JComboBox<String> facultyCombo = new JComboBox<>(faculties);
		JComboBox<String> careerCombo = new JComboBox<>(facultiesCareers.get(faculties[0]));

		facultyCombo.addActionListener(e -> {
			String selectedFaculty = (String) facultyCombo.getSelectedItem();
			String[] careers = facultiesCareers.get(selectedFaculty);
			careerCombo.removeAllItems();
			for (String c : careers) {
				careerCombo.addItem(c);
			}
		});

		Object[] message = {
				"Cedula:", idCardField,
				"Nombre:", nameField,
				"Apellido:", lastNameField,
				"Facultad:", facultyCombo,
				"Carrera:", careerCombo
		};

		int option = JOptionPane.showConfirmDialog(this, message, "Registrar Estudiante", JOptionPane.OK_CANCEL_OPTION);
		if (option == JOptionPane.OK_OPTION) {
			String cedulaStr = idCardField.getText().trim();
			String name = nameField.getText().trim();
			String lastName = lastNameField.getText().trim();

			if (name.isEmpty() || lastName.isEmpty()) {
				throw new IllegalArgumentException("El nombre y el apellido no pueden ser vacios");
			}

			if (!name.matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00f1\u00c1\u00c9\u00cd\u00d3\u00da\u00d1 ]+")
					|| !lastName.matches(
							"[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00f1\u00c1\u00c9\u00cd\u00d3\u00da\u00d1 ]+")) {
				throw new IllegalArgumentException("El nombre y el apellido solo deben contener letras");
			}

			int id;
			try {
				id = Integer.parseInt(cedulaStr);
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("La cedula debe ser un numero entero valido");
			}

			if (cedulaStr.length() != 10) {
				throw new IllegalArgumentException("La cedula debe tener exactamente 10 digitos");
			}

			String career = careerCombo.getSelectedItem().toString();
			String faculty = facultyCombo.getSelectedItem().toString();

			StudentDTO sDto = new StudentDTO(0, id, name, lastName, career, faculty);
			GradesDTO gDto = new GradesDTO();
			gDto.setGradesOfMath(new Double[] { 0.0, 0.0, 0.0, 0.0, 0.0 });
			gDto.setGradesOfPhysic(new Double[] { 0.0, 0.0, 0.0, 0.0, 0.0 });
			gDto.setGradesOfAlgebra(new Double[] { 0.0, 0.0, 0.0, 0.0, 0.0 });
			gDto.setGradesOfChemistry(new Double[] { 0.0, 0.0, 0.0, 0.0, 0.0 });

			StudentClass sc = new StudentClass(sDto, gDto);
			sc.createStudent(list, tree);
			loadData();
			refreshStatus();
			showDashboard();
			JOptionPane.showMessageDialog(this, "Estudiante registrado exitosamente.");
		}
	}

	private void showStudents() throws Exception {
		String content = reports.listAllStudents(list);
		JTextArea textArea = new JTextArea(content);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Lista de Estudiantes", JOptionPane.INFORMATION_MESSAGE);
	}

	private void searchStudent() throws Exception {
		String[] options = { "Por facultad", "Por carrera", "Por ID" };
		int type = JOptionPane.showOptionDialog(this, "Seleccione tipo de busqueda:", "Buscar Estudiante",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (type < 0)
			return;

		if (type == 2) {
			String input = JOptionPane.showInputDialog(this, "Ingrese el ID (cedula):", "Buscar por ID",
					JOptionPane.QUESTION_MESSAGE);
			if (input == null || input.trim().isEmpty())
				return;

			int id;
			try {
				id = Integer.parseInt(input.trim());
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("El ID debe ser un numero entero valido");
			}

			StudentNode result = list.binarySearch(id);
			if (result == null) {
				JOptionPane.showMessageDialog(this, "No se encontro ningun estudiante con ese ID.");
			} else {
				String info = "ID: " + result.getId() + "\n"
						+ "Nombre: " + result.getName() + " " + result.getLastName() + "\n"
						+ "Facultad: " + result.getFaculty() + "\n"
						+ "Carrera: " + result.getCareer() + "\n"
						+ "Fecha de creacion: " + result.getCreationDate() + "\n"
						+ "Fecha de modificacion: " + result.getModifiedDate();
				JOptionPane.showMessageDialog(this, info, "Estudiante Encontrado", JOptionPane.INFORMATION_MESSAGE);
			}
			return;
		}

		Criterion criterion = null;
		switch (type) {
			case 0 -> {
				String faculty = selectFaculty();
				if (faculty == null)
					return;
				criterion = new FacultyCriterion(faculty);
			}
			case 1 -> {
				String career = selectCareer();
				if (career == null)
					return;
				criterion = new ProgramCriterion(career);
			}
		}

		StudentList result = list.search(criterion);
		if (result.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No se encontraron estudiantes.");
		} else {
			JTextArea textArea = new JTextArea(result.toString());
			textArea.setEditable(false);
			textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
			JScrollPane scrollPane = new JScrollPane(textArea);
			scrollPane.setPreferredSize(new Dimension(500, 400));
			JOptionPane.showMessageDialog(this, scrollPane, "Resultados de Busqueda", JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private void deleteStudent() throws Exception {
		StudentNode selected = selectStudent();
		if (selected == null)
			return;

		int confirm = JOptionPane.showConfirmDialog(this,
				"Eliminar a " + selected.getName() + " " + selected.getLastName() + "?",
				"Confirmar eliminacion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (confirm != JOptionPane.YES_OPTION)
			return;

		StudentClass sc = new StudentClass();
		sc.deleteStudent(selected.getId(), list, tree);
		loadData();
		refreshStatus();
		showDashboard();
		JOptionPane.showMessageDialog(this, "Estudiante eliminado exitosamente.");
	}

	private void updateGrade() throws Exception {
		StudentNode selected = selectStudent();
		if (selected == null)
			return;

		TreeNode node = tree.findNode(selected.getId());
		if (node == null) {
			JOptionPane.showMessageDialog(this, "Estudiante no encontrado.");
			return;
		}

		String[] subjects = { "Matematica", "Fisica", "Algebra", "Quimica" };
		int subjectOpt = JOptionPane.showOptionDialog(this, "Seleccione materia:", "Modificar Nota",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, subjects, subjects[0]);

		if (subjectOpt < 0)
			return;

		String subject;
		Double[] currentGrades;
		switch (subjectOpt) {
			case 0 -> {
				subject = "Math";
				currentGrades = node.getGradesMath();
			}
			case 1 -> {
				subject = "Physic";
				currentGrades = node.getGradesPhysic();
			}
			case 2 -> {
				subject = "Algebra";
				currentGrades = node.getGradesAlgebra();
			}
			default -> {
				subject = "Chemistry";
				currentGrades = node.getGradesChemistry();
			}
		}

		String[] gradeItems = new String[currentGrades.length];
		for (int i = 0; i < currentGrades.length; i++) {
			gradeItems[i] = "Nota " + (i + 1) + ": " + currentGrades[i];
		}

		String selectedGrade = (String) JOptionPane.showInputDialog(this, "Seleccione nota a modificar:",
				"Notas", JOptionPane.QUESTION_MESSAGE, null, gradeItems, gradeItems[0]);

		if (selectedGrade == null)
			return;
		int gradeIndex = Integer.parseInt(selectedGrade.split(":")[0].replace("Nota ", "")) - 1;

		String newGradeStr = JOptionPane.showInputDialog(this, "Nueva nota (0.0 - 10.0):");
		if (newGradeStr == null || newGradeStr.trim().isEmpty())
			return;

		double newGrade;
		try {
			newGrade = Double.parseDouble(newGradeStr.trim());
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Debe ingresar un numero valido");
		}

		if (newGrade < 0.0 || newGrade > 10.0) {
			throw new IllegalArgumentException("La nota debe estar entre 0.0 y 10.0");
		}

		Double[] updatedGrades = currentGrades.clone();
		updatedGrades[gradeIndex] = newGrade;

		StudentClass sc = new StudentClass();
		sc.updateGrades(selected.getId(), subject, updatedGrades, list, tree);
		JOptionPane.showMessageDialog(this, "Nota modificada exitosamente.");
	}

	private void consultGrades() throws Exception {
		StudentNode selected = selectStudent();
		if (selected == null)
			return;

		StudentClass sc = new StudentClass();
		String result = sc.consultGrades(selected.getId(), tree);

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Notas del Estudiante", JOptionPane.INFORMATION_MESSAGE);
	}

	private void calculateAverage() throws Exception {
		String[] options = { "Promedios individuales", "Mejor promedio", "Peor promedio" };
		int sub = JOptionPane.showOptionDialog(this, "Seleccione opcion:", "Calcular Promedio",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (sub < 0)
			return;

		String result;
		switch (sub) {
			case 0 -> result = averages.individualAverages(list, tree);
			case 1 -> result = averages.bestAverage(list, tree);
			default -> result = averages.worstAverage(list, tree);
		}

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Promedios", JOptionPane.INFORMATION_MESSAGE);
	}

	private void sortStudents() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes para ordenar");
			return;
		}

		StudentNode[] array = list.toArray();
		long start = System.nanoTime();
		SortedMethod.bubbleSort(array);
		long end = System.nanoTime();

		StringBuilder sb = new StringBuilder();
		sb.append("Ordenados por bubble sort en ").append(end - start).append(" ns:\n\n");
		for (int i = array.length - 1; i >= 0; i--) {
			sb.append(array[i].getId()).append(" - ")
					.append(array[i].getName()).append(" ").append(array[i].getLastName()).append("\n");
		}

		JTextArea textArea = new JTextArea(sb.toString());
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Estudiantes Ordenados", JOptionPane.INFORMATION_MESSAGE);
	}

	private void compareSorts() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes para comparar");
			return;
		}

		String[] sortOptions = { "Promedio general", "Por materia" };
		int sortType = JOptionPane.showOptionDialog(this, "Seleccione tipo de promedio:", "Comparar Ordenamientos",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, sortOptions, sortOptions[0]);

		if (sortType < 0)
			return;

		String subject = null;
		if (sortType == 1) {
			String[] subjects = { "Matematica", "Fisica", "Algebra", "Quimica" };
			int subjectOpt = JOptionPane.showOptionDialog(this, "Seleccione materia:", "Comparar Ordenamientos",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, subjects, subjects[0]);
			if (subjectOpt < 0)
				return;
			subject = subjects[subjectOpt];
		}

		StudentNode[] nodes = list.toArray();
		int n = nodes.length;
		int[] ids = new int[n];
		String[] names = new String[n];
		double[] avgs = new double[n];

		for (int i = 0; i < n; i++) {
			ids[i] = nodes[i].getId();
			names[i] = nodes[i].getName() + " " + nodes[i].getLastName();
			TreeNode node = tree.findNode(ids[i]);
			if (node == null) {
				avgs[i] = 0;
				continue;
			}
			if (sortType == 0) {
				avgs[i] = calculateGeneralAverage(node);
			} else {
				avgs[i] = calculateSubjectAverage(node, subject);
			}
		}

		double[] arrBubble = avgs.clone();
		double[] arrQuick = avgs.clone();
		int[] compBubble = { 0 };
		int[] compQuick = { 0 };

		long startBubble = System.nanoTime();
		SortedMethod.bubbleSort(arrBubble, compBubble);
		long endBubble = System.nanoTime();
		long timeBubble = endBubble - startBubble;

		long startQuick = System.nanoTime();
		SortedMethod.quickSort(arrQuick, compQuick);
		long endQuick = System.nanoTime();
		long timeQuick = endQuick - startQuick;

		StringBuilder sb = new StringBuilder();
		sb.append("=== Comparacion de ordenamientos ===\n");
		sb.append("Tipo: ").append(sortType == 0 ? "Promedio general" : subject).append("\n\n");

		sb.append("Bubble Sort:\n");
		sb.append("  Tiempo:       ").append(timeBubble).append(" ns\n");
		sb.append("  Comparaciones: ").append(compBubble[0]).append("\n\n");

		sb.append("Quick Sort:\n");
		sb.append("  Tiempo:       ").append(timeQuick).append(" ns\n");
		sb.append("  Comparaciones: ").append(compQuick[0]).append("\n\n");

		if (timeQuick > 0)
			sb.append("Quick Sort fue ").append(timeBubble / timeQuick).append("x mas rapido\n");
		if (compBubble[0] > 0)
			sb.append("Bubble Sort hizo ").append(compBubble[0] / Math.max(compQuick[0], 1))
					.append("x mas comparaciones\n");

		sb.append("--- Orden Bubble Sort (mayor a menor) ---\n");
		for (int i = arrBubble.length - 1; i >= 0; i--) {
			for (int j = 0; j < n; j++) {
				if (avgs[j] == arrBubble[i]) {
					sb.append(ids[j]).append(" - ").append(names[j])
							.append(" | Promedio: ").append(String.format("%.2f", arrBubble[i])).append("\n");
					break;
				}
			}
		}

		sb.append("\n--- Orden Quick Sort (mayor a menor) ---\n");
		for (int i = arrQuick.length - 1; i >= 0; i--) {
			for (int j = 0; j < n; j++) {
				if (avgs[j] == arrQuick[i]) {
					sb.append(ids[j]).append(" - ").append(names[j])
							.append(" | Promedio: ").append(String.format("%.2f", arrQuick[i])).append("\n");
					break;
				}
			}
		}

		JTextArea textArea = new JTextArea(sb.toString());
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Comparacion de Ordenamientos",
				JOptionPane.INFORMATION_MESSAGE);
	}

	private double calculateGeneralAverage(TreeNode node) {
		double sum = 0;
		int count = 0;

		if (node.getGradesMath() != null) {
			for (double g : node.getGradesMath())
				sum += g;
			count++;
		}
		if (node.getGradesPhysic() != null) {
			for (double g : node.getGradesPhysic())
				sum += g;
			count++;
		}
		if (node.getGradesAlgebra() != null) {
			for (double g : node.getGradesAlgebra())
				sum += g;
			count++;
		}
		if (node.getGradesChemistry() != null) {
			for (double g : node.getGradesChemistry())
				sum += g;
			count++;
		}

		return (count > 0) ? sum / (count * 5) : 0;
	}

	private double calculateSubjectAverage(TreeNode node, String subject) {
		Double[] grades = null;
		switch (subject) {
			case "Matematica" -> grades = node.getGradesMath();
			case "Fisica" -> grades = node.getGradesPhysic();
			case "Algebra" -> grades = node.getGradesAlgebra();
			case "Quimica" -> grades = node.getGradesChemistry();
		}
		if (grades == null)
			return 0;
		double sum = 0;
		for (double g : grades)
			sum += g;
		return sum / grades.length;
	}

	private void showTree() throws Exception {
		if (tree.isEmpty()) {
			JOptionPane.showMessageDialog(this, "El arbol esta vacio");
			return;
		}

		StringBuilder sb = new StringBuilder();
		appendInOrder(tree.getRoot(), sb);

		JTextArea textArea = new JTextArea(sb.toString());
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Arbol de Notas", JOptionPane.INFORMATION_MESSAGE);
	}

	private void appendInOrder(TreeNode node, StringBuilder sb) {
		if (node != null) {
			appendInOrder(node.getLeft(), sb);
			sb.append("ID: ").append(node.getId()).append("\n");
			sb.append("Matematica: ");
			for (double g : node.getGradesMath())
				sb.append(String.format("%.2f", g)).append(" ");
			sb.append("\nFisica: ");
			for (double g : node.getGradesPhysic())
				sb.append(String.format("%.2f", g)).append(" ");
			sb.append("\nAlgebra: ");
			for (double g : node.getGradesAlgebra())
				sb.append(String.format("%.2f", g)).append(" ");
			sb.append("\nQuimica: ");
			for (double g : node.getGradesChemistry())
				sb.append(String.format("%.2f", g)).append(" ");
			sb.append("\n\n");
			appendInOrder(node.getRight(), sb);
		}
	}

	private void showReports() throws Exception {
		String[] options = {
				"Listado completo",
				"Promedios individuales",
				"Mejor promedio",
				"Peor promedio",
				"Ranking general"
		};

		int sub = JOptionPane.showOptionDialog(this, "Seleccione reporte:", "Reportes",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (sub < 0)
			return;

		String content;
		String fileName;
		switch (sub) {
			case 0 -> {
				content = reports.listAllStudents(list);
				fileName = "reporte1_listado_completo.txt";
			}
			case 1 -> {
				content = reports.individualAverages(list, tree);
				fileName = "reporte2_promedios.txt";
			}
			case 2 -> {
				content = reports.bestAverage(list, tree);
				fileName = "reporte3_mejor.txt";
			}
			case 3 -> {
				content = reports.worstAverage(list, tree);
				fileName = "reporte4_peor.txt";
			}
			default -> {
				content = reports.rankingByAverage(list, tree);
				fileName = "reporte5_ranking.txt";
			}
		}

		JTextArea textArea = new JTextArea(content);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));

		JLabel questionLabel = new JLabel("Desea exportar el reporte a un archivo .txt?");
		questionLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
		questionLabel.setBorder(new EmptyBorder(8, 0, 8, 0));

		JPanel panel = new JPanel(new BorderLayout());
		panel.add(questionLabel, BorderLayout.NORTH);
		panel.add(scrollPane, BorderLayout.CENTER);

		String[] exportOptions = { "Si", "No" };
		int exportChoice = JOptionPane.showOptionDialog(this, panel, "Reporte",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, exportOptions, exportOptions[0]);
		if (exportChoice == 0) {
			reports.exportToTxt(content, fileName);
			JOptionPane.showMessageDialog(this, "Reporte exportado: " + fileName);
		}
	}
}
