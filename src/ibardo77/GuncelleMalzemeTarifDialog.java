package ibardo77;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import java.awt.Color;
import javax.swing.border.MatteBorder;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class GuncelleMalzemeTarifDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField malzemeField;
    private static int tarifId;
    private JComboBox<String> depoComboBox;
    private JComboBox<String> tarifComboBox;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuncelleMalzemeTarifDialog dialog = new GuncelleMalzemeTarifDialog(tarifId);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuncelleMalzemeTarifDialog(int tarifId) {
		super();
		this.tarifId = tarifId;
		setModal(true);
		setBounds(100, 100, 903, 757);
		getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new MatteBorder(7, 7, 7, 7, (Color) new Color(153, 0, 204)));
		panel.setBounds(0, 0, 889, 720);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Malzeme Adı : ");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(20, 63, 130, 27);
		panel.add(lblNewLabel);
		
		JLabel lblMalzemeMiktar = new JLabel("Malzeme Miktarı : ");
		lblMalzemeMiktar.setHorizontalAlignment(SwingConstants.CENTER);
		lblMalzemeMiktar.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblMalzemeMiktar.setBounds(431, 63, 147, 27);
		panel.add(lblMalzemeMiktar);
		
		JSpinner malzemeSpinner = new JSpinner();
		malzemeSpinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
		malzemeSpinner.setBounds(576, 62, 147, 27);
		panel.add(malzemeSpinner);
		
		JLabel lblDepodakiMalzeme = new JLabel("Depodaki Malzeme :");
		lblDepodakiMalzeme.setHorizontalAlignment(SwingConstants.CENTER);
		lblDepodakiMalzeme.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblDepodakiMalzeme.setBounds(20, 148, 163, 27);
		panel.add(lblDepodakiMalzeme);
		
		JLabel lblMalzemeMiktar_1 = new JLabel("Malzeme Miktarı : ");
		lblMalzemeMiktar_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblMalzemeMiktar_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblMalzemeMiktar_1.setBounds(431, 148, 147, 27);
		panel.add(lblMalzemeMiktar_1);
		
		JSpinner depoMalzemeSpinner = new JSpinner();
		depoMalzemeSpinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
		depoMalzemeSpinner.setBounds(576, 147, 147, 27);
		panel.add(depoMalzemeSpinner);
		
	
		JLabel lblTarifteBulunanMalzemeler = new JLabel("Tarifte Bulunan Malzemeler :");
		lblTarifteBulunanMalzemeler.setHorizontalAlignment(SwingConstants.CENTER);
		lblTarifteBulunanMalzemeler.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblTarifteBulunanMalzemeler.setBounds(121, 247, 232, 27);
		panel.add(lblTarifteBulunanMalzemeler);
		
		 tarifComboBox = new JComboBox<>();
		tarifComboBox.setBounds(363, 250, 206, 27);
		panel.add(tarifComboBox);
		
		
		
		depoComboBox = new JComboBox<>(); 
        depoComboBox.setBounds(193, 151, 206, 27);
        panel.add(depoComboBox);
		
		veritabanınaMalzemeleriKaydet();
		
		JSpinner sureSpinner = new JSpinner();
		sureSpinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
		sureSpinner.setBounds(363, 319, 147, 27);
		panel.add(sureSpinner);
		
		JLabel lblHazrlamaSresi = new JLabel("Hazırlama Süresi :");
		lblHazrlamaSresi.setHorizontalAlignment(SwingConstants.CENTER);
		lblHazrlamaSresi.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblHazrlamaSresi.setBounds(193, 320, 160, 27);
		panel.add(lblHazrlamaSresi);
		
		
		JLabel lblTalimatlar = new JLabel("Talimatlar : ");
		lblTalimatlar.setHorizontalAlignment(SwingConstants.CENTER);
		lblTalimatlar.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblTalimatlar.setBounds(20, 481, 130, 27);
		panel.add(lblTalimatlar);
		
		JTextArea textArea = new JTextArea();
		textArea.setBounds(193, 390, 487, 196);
		panel.add(textArea);
		
	
		
		malzemeField = new JTextField();
		malzemeField.setBounds(141, 67, 270, 26);
		panel.add(malzemeField);
		malzemeField.setColumns(10);
		
	    // Tarife ait malzemeleri yükle
        tarifMalzemelerYukle(tarifId);
		
		JButton malzemeButton = new JButton("Ekle");
		malzemeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String malzemeAdi =  malzemeField.getText().trim();
				Number malzemeMiktar = (Number)malzemeSpinner.getValue();
				
				if(malzemeVarMi(malzemeAdi)) {
					javax.swing.JOptionPane.showMessageDialog(null, "Bu malzeme depoda zaten mevcut. Lütfen depodakinden farklı bir malzeme girin.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
				}
				
				try {
					double toplamMiktar = malzemeMiktar.doubleValue();
					
					if(!malzemeAdi.isEmpty()) {
						int yeniMalzemeId = veritabanınaMalzemeleriKaydet(malzemeAdi, toplamMiktar);
						
						if(yeniMalzemeId > 0) {
							tarifMalzemeIliskisiniKaydet(tarifId, yeniMalzemeId, toplamMiktar );
							javax.swing.JOptionPane.showMessageDialog(null, "Yeni malzeme başarıyla kaydedildi ve tarif ile ilişkilendirildi.", "Başarılı", javax.swing.JOptionPane.INFORMATION_MESSAGE);
						}
						else {
                            javax.swing.JOptionPane.showMessageDialog(null, "Yeni malzeme kaydedilemedi.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                        }
						
					}
				}
				catch (NumberFormatException ex) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Lütfen geçerli bir miktar girin.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
			}

		    // Tarif ile malzemeyi ilişkilendiren metod
		    private void tarifMalzemeIliskisiniKaydet(int tarifId, int malzemeId, double malzemeMiktar  ) {
		        String insertRecipeMaterialQuery = "INSERT INTO tarifmalzeme (tarif_id, malzeme_id, malzeme_miktar) VALUES (?, ?, ?)";
		        try (Connection connection = DatabaseConnection.connect();
		             PreparedStatement preparedStatement = connection.prepareStatement(insertRecipeMaterialQuery)) {

		          
		            preparedStatement.setInt(1, tarifId);
		            preparedStatement.setInt(2, malzemeId);
		            preparedStatement.setDouble(3, malzemeMiktar);

		           
		            int rowsAffected = preparedStatement.executeUpdate();
		            if (rowsAffected > 0) {
		                javax.swing.JOptionPane.showMessageDialog(null, "Malzeme başarıyla tarif ile ilişkilendirildi!");
		            }
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }

	
    private int veritabanınaMalzemeleriKaydet(String malzemeAdi, double toplamMiktar) {
        String insertMaterialQuery = "INSERT INTO malzemeler (malzeme_adi, toplam_miktar, malzeme_birim, birim_fiyat) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(insertMaterialQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, malzemeAdi);
            preparedStatement.setDouble(2, toplamMiktar);
            
            
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                // Oluşan malzeme ID'sini al
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);  // Malzeme ID'sini döndür
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;  
    }
    
    
    

			
    private boolean malzemeVarMi(String malzemeAdi) {
        String query = "SELECT COUNT(*) FROM malzemeler WHERE malzeme_adi = ?";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, malzemeAdi);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; 
    }
		});
		
		malzemeButton.setForeground(new Color(255, 255, 255));
		malzemeButton.setBackground(new Color(51, 255, 0));
		malzemeButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		malzemeButton.setBounds(759, 63, 77, 27);
		panel.add(malzemeButton);
		
		
		
		JButton depoMalzemeButton = new JButton("Ekle");
		depoMalzemeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				
				String secilenMalzeme = (String) depoComboBox.getSelectedItem();
				Number depoMalzemeMiktar = (Number) depoMalzemeSpinner.getValue();
			
			
            try {
                double toplamMiktar = depoMalzemeMiktar.doubleValue(); 
                

                
                if (secilenMalzeme != null) {
                    int malzemeId = malzemAdindanIdyiAl(secilenMalzeme);

                    if (malzemeId > 0) {
                        double depoMiktar = malzemeToplamMiktariniAl(secilenMalzeme); 

                       
                        if (toplamMiktar > depoMiktar) {
                            javax.swing.JOptionPane.showMessageDialog(null, "Girilen miktar depodaki toplam miktarı aşamaz. İsterseniz Arttır butonundan malzemeyi arttırabilirsiniz. Depodaki mevcut miktar: " + depoMiktar, "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                       
                        tarifMalzemeIliskisiniKaydet(tarifId, malzemeId, toplamMiktar);
                        javax.swing.JOptionPane.showMessageDialog(null, "Seçilen malzeme tarif ile başarıyla ilişkilendirildi!", "Başarılı", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        javax.swing.JOptionPane.showMessageDialog(null, "Seçilen malzeme bulunamadı.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
            catch (NumberFormatException ex) {
                javax.swing.JOptionPane.showMessageDialog(null, "Lütfen geçerli bir miktar girin.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
			
			}
			 
    private void tarifMalzemeIliskisiniKaydet(int tarifId, int malzemeId, double malzemeMiktar  ) {
        String insertRecipeMaterialQuery = "INSERT INTO tarifmalzeme (tarif_id, malzeme_id, malzeme_miktar) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(insertRecipeMaterialQuery)) {

            
            preparedStatement.setInt(1, tarifId);
            preparedStatement.setInt(2, malzemeId);
            preparedStatement.setDouble(3, malzemeMiktar);

            
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                javax.swing.JOptionPane.showMessageDialog(null, "Malzeme başarıyla tarif ile ilişkilendirildi!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

			
            private double malzemeToplamMiktariniAl(String malzemeAdi) {
                String query = "SELECT toplam_miktar FROM malzemeler WHERE malzeme_adi = ?";
                try (Connection connection = DatabaseConnection.connect();
                     PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                    
                    preparedStatement.setString(1, malzemeAdi);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    
                    if (resultSet.next()) {
                        return resultSet.getDouble("toplam_miktar");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                return 0.0; 
            }

			
    private int malzemAdindanIdyiAl(String malzemeAdi) {
        String query = "SELECT malzeme_id FROM malzemeler WHERE malzeme_adi = ?";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, malzemeAdi);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return resultSet.getInt("malzeme_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; 
    }
				
		});
	

		depoMalzemeButton.setForeground(new Color(255, 255, 255));
		depoMalzemeButton.setBackground(new Color(51, 255, 51));
		depoMalzemeButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		depoMalzemeButton.setBounds(759, 148, 77, 27);
		panel.add(depoMalzemeButton);
		
		
		JButton cikarButton = new JButton("Çıkar");
		cikarButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		       
		        String selectedMalzeme = (String) tarifComboBox.getSelectedItem();

		        if (selectedMalzeme != null && !selectedMalzeme.equals("Malzeme bulunamadı")) {
		            try (Connection connection = DatabaseConnection.connect()) {
		             
		                String malzemeQuery = "SELECT malzeme_id FROM malzemeler WHERE malzeme_adi = ?";
		                PreparedStatement malzemeStatement = connection.prepareStatement(malzemeQuery);
		                malzemeStatement.setString(1, selectedMalzeme);
		                ResultSet malzemeResultSet = malzemeStatement.executeQuery();

		                if (malzemeResultSet.next()) {
		                    int malzemeId = malzemeResultSet.getInt("malzeme_id");

		                  
		                    String deleteQuery = "DELETE FROM tarifmalzeme WHERE tarif_id = ? AND malzeme_id = ?";
		                    PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery);
		                    deleteStatement.setInt(1, tarifId); 
		                    deleteStatement.setInt(2, malzemeId);
		                    
		                    int deletedRows = deleteStatement.executeUpdate();
		                    if (deletedRows > 0) {
		                    	javax.swing.JOptionPane.showMessageDialog(null, "Tarifteki malzeme başarıyla çıkarıldı.", "Başarılı", javax.swing.JOptionPane.INFORMATION_MESSAGE);
		                        System.out.println(selectedMalzeme + " malzemesi tariften kaldırıldı.");
		                    } else {
		                        System.out.println("Malzeme bulunamadı ya da silme işlemi başarısız.");
		                    }
		                } else {
		                    System.out.println("Seçilen malzeme bulunamadı.");
		                }

		            } catch (SQLException ex) {
		                ex.printStackTrace();
		            }
		        } else {
		            System.out.println("Geçerli bir malzeme seçin.");
		        }
		    }
		});

		cikarButton.setBackground(new Color(255, 0, 51));
		cikarButton.setForeground(new Color(255, 255, 255));
		cikarButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		cikarButton.setBounds(593, 247, 77, 27);
		panel.add(cikarButton);
		
		
		JButton kaydetButton = new JButton("Kaydet");
		kaydetButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String talimat = textArea.getText(); // TextArea'dan talimatları al
               Number hazirlamaSuresi = (Number) sureSpinner.getValue();
		      
		        if (tarifId > 0 && talimat != null && !talimat.trim().isEmpty() && hazirlamaSuresi != null) {
		            try (Connection connection = DatabaseConnection.connect()) {
		                
		                String updateQuery = "UPDATE tarifler SET hazirlama_suresi = ?, talimatlar = ? WHERE tarif_id = ?";
		                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
		                updateStatement.setDouble(1, hazirlamaSuresi.doubleValue());
		                updateStatement.setString(2, talimat);
		                updateStatement.setInt(3, tarifId); 

		                int updatedRows = updateStatement.executeUpdate(); 
		                if (updatedRows > 0) {
		                	javax.swing.JOptionPane.showMessageDialog(null, "Tarifiniz Güncellendi", "Başarılı", javax.swing.JOptionPane.INFORMATION_MESSAGE);
		                    System.out.println("Talimatlar başarıyla güncellendi."); 
		                } else {
		                    System.out.println("Güncelleme işlemi başarısız."); 
		                }
		            } catch (SQLException ex) {
		                ex.printStackTrace(); 
		            }
		        } else {
		        	javax.swing.JOptionPane.showMessageDialog(null, "Lütfen Talimatları Giriniz", "Başarılı", javax.swing.JOptionPane.ERROR_MESSAGE);
		            System.out.println("Geçersiz tarif ID veya boş talimat."); 
		        }
		    }
		});

		kaydetButton.setForeground(new Color(255, 255, 255));
		kaydetButton.setBackground(new Color(0, 102, 204));
		kaydetButton.setFont(new Font("Tahoma", Font.PLAIN, 25));
		kaydetButton.setBounds(206, 626, 147, 51);
		panel.add(kaydetButton);
		
		JButton btnk = new JButton("Çık");
		btnk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnk.setForeground(Color.WHITE);
		btnk.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnk.setBackground(new Color(255, 0, 0));
		btnk.setBounds(477, 626, 147, 51);
		panel.add(btnk);
		
		JLabel imgLabel = new JLabel("");
		imgLabel.setBounds(20, 518, 144, 137);
		panel.add(imgLabel);
		
		ImageIcon icon = new ImageIcon("img/catering.png");
		Image img  = icon.getImage();
		Image modifieImage  = img.getScaledInstance(100, 80, ABORT);
		icon = new ImageIcon(modifieImage);
		imgLabel.setIcon(icon);
		
		JLabel imgLabel1 = new JLabel("");
		imgLabel1.setBounds(717, 527, 144, 137);
		panel.add(imgLabel1);
		
		ImageIcon icon1 = new ImageIcon("img/food.png");
		Image img1  = icon1.getImage();
		Image modifieImage1  = img1.getScaledInstance(100, 80, ABORT);
		icon1 = new ImageIcon(modifieImage1);
		imgLabel1.setIcon(icon1);
		
		  JButton arttirButton = new JButton("Arttır");
	            arttirButton.addActionListener(new ActionListener() {
	                public void actionPerformed(ActionEvent e) {
	                 
	                   
	                    String secilenMalzeme = (String) depoComboBox.getSelectedItem(); 

	                    if (secilenMalzeme == null) {
	                        JOptionPane.showMessageDialog(null, "Lütfen önce bir malzeme seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
	                        return;
	                    }

	                    JFrame parentFrame = new JFrame("Parent Frame"); 
	                    parentFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	                    parentFrame.setSize(800, 600);
	                    parentFrame.setLocationRelativeTo(null); 
	                    parentFrame.getContentPane().setLayout(new BorderLayout());
						// Arttırma penceresini aç
	                    ArttirDialog arttirDialog = new ArttirDialog(parentFrame, secilenMalzeme); 
	                    arttirDialog.setVisible(true); 
	                }
	            });
		arttirButton.setBackground(new Color(255, 153, 51));
		arttirButton.setForeground(new Color(255, 255, 255));
		arttirButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		arttirButton.setBounds(759, 185, 77, 27);
		panel.add(arttirButton);
		
		
		
		
		
	
	}
	
	 
    private void veritabanınaMalzemeleriKaydet() {
        try (Connection connection = DatabaseConnection.connect()) {
            String query = "SELECT malzeme_adi FROM malzemeler"; // SQL sorgusu
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String materialName = resultSet.getString("malzeme_adi");
                depoComboBox.addItem(materialName); // Malzeme adını JComboBox'a ekle
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    

 
    private void tarifMalzemelerYukle(int tarifId) {
        System.out.println("Yüklenen Tarif ID: " + tarifId);

        try (Connection connection = DatabaseConnection.connect()) { 
            String query = "SELECT m.malzeme_adi FROM malzemeler m JOIN tarifmalzeme tm ON m.malzeme_id = tm.malzeme_id WHERE tm.tarif_id = ?"; // SQL sorgusu
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, tarifId); 

            System.out.println("PreparedStatement Sorgusu: " + preparedStatement); // PreparedStatement'ı yazdır

            ResultSet resultSet = preparedStatement.executeQuery();

          
            tarifComboBox.removeAllItems(); 

            if (!resultSet.isBeforeFirst()) { 
                System.out.println("Sonuç yok, malzeme bulunamadı.");
                tarifComboBox.addItem("Malzeme bulunamadı"); 
            } else {
                while (resultSet.next()) {
                    String malzemeAdi = resultSet.getString("malzeme_adi");
                    tarifComboBox.addItem(malzemeAdi);
                    System.out.println("Eklendi: " + malzemeAdi); 
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        
        
    }
}
