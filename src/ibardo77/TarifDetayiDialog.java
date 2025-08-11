package ibardo77;

import javax.swing.*;
import java.awt.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.border.MatteBorder;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TarifDetayiDialog extends JDialog {
    private JTextField tarifAdiField;
    private JTextField kategoriField;
    private JSpinner spinnerField;
    private JTextArea talimatlarText;
    protected int tarifId;

    public TarifDetayiDialog(Frame parent, String tarifAdi, DatabaseConnection db, int tarifId) {
        super(parent, "Tarif Detayları", true);
        this.tarifId = tarifId;
        setSize(901, 746);
        getContentPane().setLayout(null);

        JPanel panel = new JPanel();
        panel.setBorder(new MatteBorder(5, 5, 5, 5, new Color(0, 64, 0)));
        panel.setBounds(0, 0, 887, 709);
        getContentPane().add(panel);
        panel.setLayout(null);

        tarifAdiField = new JTextField();
        tarifAdiField.setBounds(347, 176, 243, 28);
        panel.add(tarifAdiField);
        tarifAdiField.setColumns(10);

        kategoriField = new JTextField();
        kategoriField.setBounds(347, 249, 243, 28);
        panel.add(kategoriField);
        kategoriField.setColumns(10);

        spinnerField = new JSpinner(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));
        spinnerField.setBounds(349, 320, 121, 28);
        panel.add(spinnerField);

        // JTextArea oluşturuluyor
        talimatlarText = new JTextArea();
        talimatlarText.setLineWrap(true); // Satırın sonuna gelince otomatik kaydırma
        talimatlarText.setWrapStyleWord(true); // Kelime ortasında kesme yapmaz

        // JScrollPane oluşturuluyor ve JTextArea ekleniyor
        JScrollPane scrollPane = new JScrollPane(talimatlarText);
        scrollPane.setBounds(347, 387, 470, 175);
        panel.add(scrollPane);

        JLabel lbltarifAdi = new JLabel("Tarif Adı: ");
        lbltarifAdi.setHorizontalAlignment(SwingConstants.CENTER);
        lbltarifAdi.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lbltarifAdi.setBounds(221, 172, 101, 28);
        panel.add(lbltarifAdi);

        JLabel lblKategori = new JLabel("Kategori :");
        lblKategori.setHorizontalAlignment(SwingConstants.CENTER);
        lblKategori.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblKategori.setBounds(221, 249, 101, 28);
        panel.add(lblKategori);

        JLabel lblHazrlamaSresi = new JLabel("Hazırlama Süresi : ");
        lblHazrlamaSresi.setHorizontalAlignment(SwingConstants.CENTER);
        lblHazrlamaSresi.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblHazrlamaSresi.setBounds(171, 320, 151, 28);
        panel.add(lblHazrlamaSresi);

        JLabel lblTalimatlar = new JLabel("Talimatlar : ");
        lblTalimatlar.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblTalimatlar.setBounds(221, 467, 101, 28);
        panel.add(lblTalimatlar);

        JPanel panel_1 = new JPanel();
        panel_1.setBackground(new Color(102, 102, 153));
        panel_1.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(0, 64, 0), null, null, null));
        panel_1.setBounds(0, 0, 887, 127);
        panel.add(panel_1);
        panel_1.setLayout(null);

        JLabel lblNewLabel_1 = new JLabel("Tarif Detayları");
        lblNewLabel_1.setForeground(new Color(255, 255, 255));
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 60));
        lblNewLabel_1.setBounds(206, 10, 453, 107);
        panel_1.add(lblNewLabel_1);
        
        JLabel imageLabel = new JLabel("");
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setBounds(22, 10, 159, 107);
        panel_1.add(imageLabel);
        
        ImageIcon icon = new ImageIcon("img/processed-food.png");
		Image img  = icon.getImage();
		Image modifieImage  = img.getScaledInstance(100, 80, ABORT);
		icon = new ImageIcon(modifieImage);
		imageLabel.setIcon(icon);
        
        
        JLabel imageLabel_1 = new JLabel("");
        imageLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel_1.setBounds(718, 10, 159, 107);
        panel_1.add(imageLabel_1);
        
        ImageIcon icon1 = new ImageIcon("img/bibimbap.png");
		Image img1  = icon1.getImage();
		Image modifieImage1  = img1.getScaledInstance(80, 80, ABORT);
		icon1 = new ImageIcon(modifieImage1);
		imageLabel_1.setIcon(icon1);
        
        
		
		
		JButton tarifSilButton = new JButton("Tarifi Sil");
        tarifSilButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
             
            	String tarifAdi = tarifAdiField.getText();

                if (tarifAdi.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Lütfen silmek istediğiniz tarifin adını giriniz.", "Uyarı", JOptionPane.WARNING_MESSAGE);
                    return;
                }

               
                String query = "DELETE FROM tarifler WHERE tarif_adi = ?";

                try (PreparedStatement stmt = db.connect().prepareStatement(query)) {
                    stmt.setString(1, tarifAdi);

                    int affectedRows = stmt.executeUpdate();
                    
                    if (affectedRows > 0) {
                        JOptionPane.showMessageDialog(null, "Tarif başarıyla silindi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                   dispose();
                    
                    } else {
                        JOptionPane.showMessageDialog(null, "Belirtilen isimde bir tarif bulunamadı.", "Hata", JOptionPane.ERROR_MESSAGE);
                    }

                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Tarif silinirken bir hata oluştu.", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        tarifSilButton.setForeground(new Color(255, 255, 255));
        tarifSilButton.setBackground(new Color(255, 0, 0));
        tarifSilButton.setFont(new Font("Tahoma", Font.PLAIN, 25));
        tarifSilButton.setBounds(463, 610, 235, 57);
        panel.add(tarifSilButton);
        
        JButton tarifGuncelleButton = new JButton("Tarifi Güncelle");
        tarifGuncelleButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		
	            GuncelleMalzemeTarifDialog materialDialog = new GuncelleMalzemeTarifDialog(tarifId);
	            materialDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
	            materialDialog.setModal(true); 
	            materialDialog.setVisible(true);
        	}
        });
        tarifGuncelleButton.setForeground(Color.WHITE);
        tarifGuncelleButton.setFont(new Font("Tahoma", Font.PLAIN, 25));
        tarifGuncelleButton.setBackground(new Color(0, 153, 204));
        tarifGuncelleButton.setBounds(145, 610, 225, 57);
        panel.add(tarifGuncelleButton);

        // Veritabanından tarif bilgilerini çek
        String query = "SELECT * FROM tarifler WHERE tarif_adi = ?";
        try (PreparedStatement stmt = db.connect().prepareStatement(query)) {
            stmt.setString(1, tarifAdi);
            ResultSet resultSet = stmt.executeQuery();

            if (resultSet.next()) {
                String kategori = resultSet.getString("kategori");
                int hazirlamaSuresi = resultSet.getInt("hazirlama_suresi"); 
                String talimatlar = resultSet.getString("talimatlar");

              
                tarifAdiField.setText(tarifAdi);
                kategoriField.setText(kategori);
                spinnerField.setValue(hazirlamaSuresi);
                talimatlarText.setText(talimatlar);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Tarif bilgileri yüklenemedi!", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
}
