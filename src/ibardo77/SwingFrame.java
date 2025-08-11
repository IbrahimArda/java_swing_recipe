package ibardo77;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.CardLayout;
import javax.swing.SpringLayout;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.border.CompoundBorder;
import javax.swing.border.MatteBorder;
import javax.swing.event.MouseInputAdapter;

import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

import java.awt.Label;

public class SwingFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField searchField;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SwingFrame frame = new SwingFrame();
					frame.setVisible(true);
					
					// İkonu yükleme koduuuuu
			        ImageIcon originalIcon = new ImageIcon("img/food.png");

			        
			        Image scaledImage = originalIcon.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
			        ImageIcon resizedIcon = new ImageIcon(scaledImage);

			        // ikonu frame e ayarlayan kod
			        frame.setIconImage(resizedIcon.getImage());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		
		

	}

	
	// Veritabanı verilerini tabloya yazdıran metodu oluşturun

	public void veriyiTabloyaYukle() {
	    DatabaseConnection db = new DatabaseConnection();
	    ResultSet resultSet = db.getAllRecipes();

	    DefaultTableModel model = (DefaultTableModel) table.getModel();
	    model.setRowCount(0); // Önceki verileri temizle

	    try {
	        while (resultSet.next()) {
	            String tarifAdi = resultSet.getString("tarif_adi");
	            String hazirlamaSuresi = resultSet.getString("hazirlama_suresi");
	            String maliyet = resultSet.getString("maliyet");
	            String kategori = resultSet.getString("kategori");

	            // Malzeme miktarını kontrol etmek için sorgu oluştur
	            String checkQuery = "SELECT " +
	                    "tm.malzeme_id, " +
	                    "SUM(tm.malzeme_miktar) AS tarif_miktar, " +
	                    "COALESCE(m.toplam_miktar, 0) AS malzeme_toplam_miktar " +
	                    "FROM " +
	                    "tarifmalzeme tm " +
	                    "LEFT JOIN " +
	                    "malzemeler m ON tm.malzeme_id = m.malzeme_id " +
	                    "WHERE " +
	                    "tm.tarif_id = (SELECT tarif_id FROM tarifler WHERE tarif_adi = '" + tarifAdi + "') " +
	                    "GROUP BY " +
	                    "tm.malzeme_id";

	            ResultSet checkResult = db.executeQuery(checkQuery);
	            boolean isEnough = true; // Malzeme yeterli mi kontrolü

	            // Malzeme kontrolü
	            while (checkResult.next()) {
	                int tarifMiktar = checkResult.getInt("tarif_miktar");
	                int toplamMiktar = checkResult.getInt("malzeme_toplam_miktar");

	                // Eğer tarif miktarı toplam miktardan fazla ise isEnough false olur
	                if (tarifMiktar > toplamMiktar) {
	                    isEnough = false;
	                    break;
	                }
	            }

	            // Durumu kontrol et ve tabloya ekle
	            Object[] rowData = new Object[]{tarifAdi, hazirlamaSuresi, maliyet, kategori, isEnough};
	            model.addRow(rowData);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    
	}


	public SwingFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1028, 787);
		getContentPane().setLayout(null);
		setResizable(false);
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(new Color(204, 102, 102));
		headerPanel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		headerPanel.setBounds(0, 0, 1025, 149);
		getContentPane().add(headerPanel);
		headerPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Tarif Uygulaması\r\n");
		lblNewLabel.setForeground(new Color(0, 51, 204));
		lblNewLabel.setFont(new Font("Arial Black", Font.BOLD, 40));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(271, 29, 469, 77);
		headerPanel.add(lblNewLabel);
		
		JLabel imglabel = new JLabel("");
		imglabel.setBounds(69, 10, 192, 129);
		headerPanel.add(imglabel);
		
		ImageIcon icon = new ImageIcon("img/cooking.png");
		Image img  = icon.getImage();
		Image modifieImage  = img.getScaledInstance(100, 80, ABORT);
		icon = new ImageIcon(modifieImage);
		imglabel.setIcon(icon);
		
		JLabel imglabel_1 = new JLabel("");
		imglabel_1.setBounds(823, 10, 192, 129);
		headerPanel.add(imglabel_1);
		
		ImageIcon icon1 = new ImageIcon("img/diet.png");
		Image img1  = icon1.getImage();
		Image modifieImage1  = img1.getScaledInstance(80, 80, ABORT);
		icon1 = new ImageIcon(modifieImage1);
		imglabel_1.setIcon(icon1);
		
		JPanel panel = new JPanel();
		panel.setBorder(new MatteBorder(4, 4, 4, 4, (Color) new Color(128, 128, 64)));
		panel.setBounds(0, 148, 1014, 602);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		searchField = new JTextField();
		searchField.setBounds(142, 31, 249, 31);
		searchField.setFont(new Font("Arial", Font.PLAIN, 15));
		panel.add(searchField);
		searchField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Tarif Ara :");
		lblNewLabel_1.setBounds(66, 31, 66, 31);
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 15));
		panel.add(lblNewLabel_1);
		
		JButton araButton = new JButton("Ara");
		araButton.setBounds(401, 30, 66, 32);
		araButton.setBackground(new Color(128, 128, 255));
		araButton.setFont(new Font("Arial", Font.PLAIN, 15));
		panel.add(araButton);
		
		
		araButton.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        String searchText = searchField.getText();
		        aramayaGoreTabloyuFiltrele(searchText);
		    }
		});
		
		
		
		JComboBox comboBox = new JComboBox();
		comboBox.setForeground(new Color(255, 255, 255));
		comboBox.setBackground(new Color(153, 0, 153));
		comboBox.setBounds(532, 31, 126, 31);
		comboBox.setFont(new Font("Arial", Font.PLAIN, 15));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"HazirSuresi", "Maliyet", "Ana Yemek", "Tatlı", "Corba", "Salata", "Hamur"}));
		panel.add(comboBox);
		
		// JComboBox için ActionListener ekle
		comboBox.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        String selectedFilter = (String) comboBox.getSelectedItem();
		        secimeGoreTabloyuFiltrele(selectedFilter);
		    }
		});

		
		JButton addButton = new JButton("Tarif Ekle");
		addButton.setForeground(new Color(255, 255, 255));
		addButton.setBackground(new Color(0, 204, 51));
		addButton.setFont(new Font("Arial", Font.PLAIN, 20));
		addButton.setBounds(716, 29, 126, 31);
		panel.add(addButton);
		
		// Add ActionListener to "Tarif Ekle" button
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Create and show the AddRecipeDialog
                TarifEkleDialog dialog = new TarifEkleDialog();
                dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                dialog.setVisible(true);
            }
        });
		
		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(57, 102, 890, 451);
		panel.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				 "Tarif Adi", "HazirlamaSuresi", "Maliyet","Kategori"
			}
		));
		
		
		table.addMouseListener(new MouseInputAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        int selectedRow = table.getSelectedRow();  
		        if (selectedRow >= 0) {
		            String tarifAdi = (String) table.getValueAt(selectedRow, 0);  
		            tarifDetaylariniGoster(tarifAdi);  
		        }
		    }
		});
		
	
		
		veriyiTabloyaYukle();
	}
		
		private void tarifDetaylariniGoster(String tarifAdi) {
		    DatabaseConnection db = new DatabaseConnection();
		    
		   
		    int tarifId = tarifAdindanIdyiAl(tarifAdi, db); 
		    
		    TarifDetayiDialog dialog = new TarifDetayiDialog(this, tarifAdi, db, tarifId);  
		    dialog.setVisible(true);
	}	
	


	
	
	
		private int tarifAdindanIdyiAl(String tarifAdi, DatabaseConnection db) {
		    int id = 0;
		    // Veritabanından tarif adından tarif ID'sini al
		    try (Connection connection = db.connect()) {
		        String query = "SELECT tarif_id FROM tarifler WHERE tarif_adi = ?";
		        PreparedStatement preparedStatement = connection.prepareStatement(query);
		        preparedStatement.setString(1, tarifAdi);
		        
		        ResultSet resultSet = preparedStatement.executeQuery();

		        if (resultSet.next()) {
		            id = resultSet.getInt("tarif_id");
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    return id;
		}


	// Seçime göre tabloyu filtreleme metodu
			private void secimeGoreTabloyuFiltrele(String filter) {
			    DatabaseConnection db = new DatabaseConnection();
			    ResultSet resultSet = null;

			    String query = "SELECT t.tarif_adi, t.hazirlama_suresi, t.kategori, SUM(m.birim_fiyat * tm.malzeme_miktar) AS Maliyet " +
			               "FROM tarifler t " +
			               "JOIN tarifmalzeme tm ON t.tarif_id = tm.tarif_id " +
			               "JOIN malzemeler m ON tm.malzeme_id = m.malzeme_id ";

			
			if ("HazirSuresi".equals(filter)) {
			    query += "GROUP BY t.tarif_id, t.tarif_adi, t.hazirlama_suresi, t.kategori " +
			             "ORDER BY t.hazirlama_suresi";
			} else if ("Maliyet".equals(filter)) {
			    query += "GROUP BY t.tarif_id, t.tarif_adi, t.hazirlama_suresi, t.kategori " +
			             "ORDER BY Maliyet";
			} else if (filter != null && !filter.isEmpty()) {
			    query += "WHERE t.kategori = '" + filter + "' " +
			             "GROUP BY t.tarif_id, t.tarif_adi, t.hazirlama_suresi, t.kategori";
			} else {
			    query += "GROUP BY t.tarif_id, t.tarif_adi, t.hazirlama_suresi, t.kategori";
			}


			    try {
			        // Verileri çek ve tabloyu güncelle
			        resultSet = db.executeQuery(query);
			        DefaultTableModel model = (DefaultTableModel) table.getModel();
			        model.setRowCount(0); // Mevcut tabloyu temizle

			        while (resultSet.next()) {
			            String tarifAdi = resultSet.getString("tarif_adi");
			            String hazirlamaSuresi = resultSet.getString("hazirlama_suresi");
			            String maliyet = resultSet.getString("Maliyet");
			            String kategori = resultSet.getString("kategori");
			            model.addRow(new Object[]{tarifAdi, hazirlamaSuresi, maliyet, kategori});
			        }
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}
			
			// Arama fonksiyonu
			private void aramayaGoreTabloyuFiltrele(String searchText) {
			    DatabaseConnection db = new DatabaseConnection();
			    String query = "SELECT t.tarif_adi, t.hazirlama_suresi, t.kategori, SUM(m.birim_fiyat * tm.malzeme_miktar) AS Maliyet " +
			                   "FROM tarifler t " +
			                   "JOIN tarifmalzeme tm ON t.tarif_id = tm.tarif_id " +
			                   "JOIN malzemeler m ON tm.malzeme_id = m.malzeme_id " +
			                   "WHERE t.tarif_adi LIKE '%" + searchText + "%' OR m.malzeme_adi LIKE '%" + searchText + "%' " + // Arama koşulları
			                   "GROUP BY t.tarif_id, t.tarif_adi, t.hazirlama_suresi, t.kategori";

			    // Tabloda filtreleme yapmak için uygun metodu çağır
			    sorguylaTabloyuGuncelle(query);
			}


			
			private void sorguylaTabloyuGuncelle(String query) {
			    DatabaseConnection db = new DatabaseConnection();
			    ResultSet resultSet;

			    try {
			        // Verileri çek ve tabloyu güncelle
			        resultSet = db.executeQuery(query);
			        DefaultTableModel model = (DefaultTableModel) table.getModel();
			        model.setRowCount(0); // Mevcut tabloyu temizle

			        while (resultSet.next()) {
			            String tarifAdi = resultSet.getString("tarif_adi");
			            String hazirlamaSuresi = resultSet.getString("hazirlama_suresi");
			            String maliyet = resultSet.getString("Maliyet");
			            String kategori = resultSet.getString("kategori");
			            model.addRow(new Object[]{tarifAdi, hazirlamaSuresi, maliyet, kategori});
			        }
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}
}
