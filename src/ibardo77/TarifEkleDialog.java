package ibardo77;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.Color;
import javax.swing.border.BevelBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Frame;
import java.awt.Image;

import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

public class TarifEkleDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldTarifAdi;
	protected int tarifId;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			TarifEkleDialog dialog = new TarifEkleDialog();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public TarifEkleDialog() {
		setBounds(100, 100, 853, 750);
		getContentPane().setLayout(null);
		{
			JPanel panel = new JPanel();
			panel.setBackground(new Color(204, 255, 102));
			panel.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
			panel.setBounds(0, 0, 839, 107);
			getContentPane().add(panel);
			panel.setLayout(null);
			{
				JLabel headerLabel = new JLabel("Tarif Ekleyin");
				headerLabel.setForeground(new Color(0, 102, 102));
				headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
				headerLabel.setFont(new Font("Tahoma", Font.BOLD, 50));
				headerLabel.setBounds(206, 10, 414, 79);
				panel.add(headerLabel);
			}
			
			JLabel imgLabel = new JLabel("");
			imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
			imgLabel.setBounds(10, 10, 166, 79);
			panel.add(imgLabel);
			
			ImageIcon icon = new ImageIcon("img/vegetables.png");
			Image img  = icon.getImage();
			Image modifieImage  = img.getScaledInstance(100, 80, ABORT);
			icon = new ImageIcon(modifieImage);
			imgLabel.setIcon(icon);
			
			JLabel imgLabel_1 = new JLabel("");
			imgLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
			imgLabel_1.setBounds(645, 10, 166, 79);
			panel.add(imgLabel_1);
			
			ImageIcon icon1 = new ImageIcon("img/vegetabless.png");
			Image img1  = icon1.getImage();
			Image modifieImage1  = img1.getScaledInstance(80, 80, ABORT);
			icon1 = new ImageIcon(modifieImage1);
			imgLabel_1.setIcon(icon1);
			
		}
		{
			textFieldTarifAdi = new JTextField();
			textFieldTarifAdi.setFont(new Font("Tahoma", Font.PLAIN, 18));
			textFieldTarifAdi.setBounds(321, 134, 278, 36);
			getContentPane().add(textFieldTarifAdi);
			textFieldTarifAdi.setColumns(10);
		}
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBackground(new Color(255, 255, 255));
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 20));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Çorba\t", "Ana Yemek\t", "Hamur", "Salata", "Tatlı\t"}));
		comboBox.setBounds(321, 191, 278, 32);
		getContentPane().add(comboBox);
		
		JSpinner spinnerSuresi = new JSpinner();
		spinnerSuresi.setFont(new Font("Arial", Font.PLAIN, 25));
		spinnerSuresi.setBounds(321, 262, 134, 27);
		getContentPane().add(spinnerSuresi);
		
		JTextArea textArea = new JTextArea();
		textArea.setFont(new Font("Arial", Font.PLAIN, 18));
		textArea.setBounds(151, 341, 634, 271);
		getContentPane().add(textArea);
		
		JLabel tarifAdiLabel = new JLabel("Tarif Adi :");
		tarifAdiLabel.setHorizontalAlignment(SwingConstants.CENTER);
		tarifAdiLabel.setFont(new Font("Arial", Font.PLAIN, 20));
		tarifAdiLabel.setBounds(194, 134, 117, 36);
		getContentPane().add(tarifAdiLabel);
		
		JLabel lblKategori = new JLabel("Kategori :\r\n");
		lblKategori.setFont(new Font("Arial", Font.PLAIN, 20));
		lblKategori.setHorizontalAlignment(SwingConstants.CENTER);
		lblKategori.setBounds(194, 191, 117, 36);
		getContentPane().add(lblKategori);
		
		JLabel lblHazirlamaSresi = new JLabel("Hazirlama Süresi :");
		lblHazirlamaSresi.setFont(new Font("Arial", Font.PLAIN, 20));
		lblHazirlamaSresi.setBounds(138, 259, 166, 36);
		getContentPane().add(lblHazirlamaSresi);
		
		JLabel lblTalimatlar = new JLabel("Talimatlar :");
		lblTalimatlar.setFont(new Font("Arial", Font.PLAIN, 20));
		lblTalimatlar.setBounds(37, 455, 134, 36);
		getContentPane().add(lblTalimatlar);
		
		JButton kaydetButton = new JButton("Tarifi Kaydet\r\n");
		kaydetButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		       
		        String tarifAdi = textFieldTarifAdi.getText();
		        String kategori = (String) comboBox.getSelectedItem();  // ComboBox'tan seçilen kategori
		        int hazirlamaSuresi = (int) spinnerSuresi.getValue();  // JSpinner'dan değer al
		        String talimat = textArea.getText();

		        
		        
		        
		        if (tarifAdi.isEmpty() || kategori.isEmpty() || talimat.isEmpty()) {
		            JOptionPane.showMessageDialog(TarifEkleDialog.this, "Lütfen tüm alanları doldurun!", "Hata", JOptionPane.ERROR_MESSAGE);
		            return; 
		        }

		        veritabanınaTarifiKaydet(tarifAdi, kategori, hazirlamaSuresi, talimat);

		        
		        if (tarifId > 0) {
		            JOptionPane.showMessageDialog(TarifEkleDialog.this, "Tarif başarıyla kaydedildi. Tarif ID: " + tarifId);

		            // Malzeme ekleme dialog'unu aç
		            MalzemeSecDialog materialDialog = new MalzemeSecDialog(tarifId);
		            materialDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		            materialDialog.setVisible(true);
		        } 

		        dispose(); // Dialog'u kapat
		    }
	


		    private void veritabanınaTarifiKaydet(String tarifAdi, String kategori, int hazirlamaSuresi, String talimat) {
		        String query = "INSERT INTO tarifler (tarif_adi, kategori, hazirlama_Suresi, talimatlar) VALUES (?, ?, ?, ?)";
		        try (Connection connection = DatabaseConnection.connect();
		             PreparedStatement preparedStatement = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {

		            
		            preparedStatement.setString(1, tarifAdi);
		            preparedStatement.setString(2, kategori);
		            preparedStatement.setInt(3, hazirlamaSuresi);
		            preparedStatement.setString(4, talimat);

		           
		            int rowsAffected = preparedStatement.executeUpdate();
		            if (rowsAffected > 0) {
		               
		                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
		                    if (generatedKeys.next()) {
		                        int tarifId = generatedKeys.getInt(1);
		                        System.out.println("Tarif başarıyla kaydedildi. Tarif ID: " + tarifId);

		                       
		                        MalzemeSecDialog materialDialog = new MalzemeSecDialog(tarifId);
		                        materialDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		                        materialDialog.setVisible(true);
		                    }
		                }
		            } else {
		                System.out.println("Tarif kaydedilemedi.");
		            }

		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }
		});

		kaydetButton.setBackground(new Color(128, 128, 255));
		kaydetButton.setFont(new Font("Arial", Font.PLAIN, 20));
		kaydetButton.setBounds(308, 639, 211, 64);
		getContentPane().add(kaydetButton);
		
		
	}
}
