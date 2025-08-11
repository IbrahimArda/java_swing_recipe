package ibardo77;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
import javax.swing.border.MatteBorder;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

public class MalzemeSecDialog extends JDialog {

    private static final long serialVersionUID = 1L;
    private JTextField malzemeField;
    private JComboBox<String> materialComboBox; // JComboBox tanımlaması
    private static int tarifId;
    private JSpinner spinner; // Spinner sınıf seviyesinde tanımlandı
    private JComboBox<String> comboBox; // JComboBox sınıf seviyesinde tanımlandı

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            MalzemeSecDialog dialog = new MalzemeSecDialog(tarifId);
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Create the dialog.
     */
    public MalzemeSecDialog(int tarifId) {
        this.tarifId = tarifId;
        setBounds(100, 100, 811, 658);
        getContentPane().setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(153, 153, 204));
        panel.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        panel.setBounds(0, 0, 797, 112);
        getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lblNewLabel = new JLabel("Malzeme Ekleyin");
        lblNewLabel.setForeground(new Color(51, 102, 0));
        lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(161, 10, 437, 92);
        panel.add(lblNewLabel);
        
        JLabel imgLabel = new JLabel("");
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imgLabel.setBounds(10, 10, 141, 92);
        panel.add(imgLabel);
        
        ImageIcon icon = new ImageIcon("img/groceries.png");
		Image img  = icon.getImage();
		Image modifieImage  = img.getScaledInstance(100, 80, ABORT);
		icon = new ImageIcon(modifieImage);
		imgLabel.setIcon(icon);
        
        JLabel imgLabel_1 = new JLabel("");
        imgLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        imgLabel_1.setBounds(626, 10, 141, 92);
        panel.add(imgLabel_1);
        
        ImageIcon icon1 = new ImageIcon("img/fruit-salad.png");
		Image img1  = icon1.getImage();
		Image modifieImage1  = img1.getScaledInstance(80, 80, ABORT);
		icon1 = new ImageIcon(modifieImage1);
		imgLabel_1.setIcon(icon1);
		

        JPanel panel2 = new JPanel();
        panel2.setBorder(new MatteBorder(5, 5, 5, 5, (Color) new Color(128, 64, 0)));
        panel2.setBounds(0, 110, 797, 511);
        getContentPane().add(panel2);
        panel2.setLayout(null);

        malzemeField = new JTextField();
        malzemeField.setFont(new Font("Tahoma", Font.PLAIN, 18));
        malzemeField.setBounds(281, 44, 293, 35);
        panel2.add(malzemeField);
        malzemeField.setColumns(10);

        // Veritabanından malzeme isimlerini çeken JComboBox
        materialComboBox = new JComboBox<>();
        materialComboBox.setFont(new Font("Tahoma", Font.PLAIN, 18));
        materialComboBox.setBounds(281, 328, 204, 35);
        panel2.add(materialComboBox);

        // Veritabanından malzemeleri yükle
        veritabanındanMalzmeleriYukle();

        // Spinner tanımlaması
        spinner = new JSpinner();
        spinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
        spinner.setBounds(281, 186, 204, 35);
        panel2.add(spinner);

        JSpinner miktarSpinner = new JSpinner();
        miktarSpinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
        miktarSpinner.setBounds(583, 327, 204, 35);
        panel2.add(miktarSpinner);
        
        JLabel lblNewLabel_3 = new JLabel("Miktar : ");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_3.setBounds(512, 328, 72, 35);
        panel2.add(lblNewLabel_3);
        
        
        JButton bitirButton = new JButton("Bitir");
        bitirButton.setForeground(new Color(255, 255, 255));
        bitirButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // Sayfayı kapatır
            }
        });
        
        bitirButton.setBackground(new Color(102, 0, 0));
        bitirButton.setFont(new Font("Tahoma", Font.PLAIN, 36));
        bitirButton.setBounds(134, 436, 204, 65);
        panel2.add(bitirButton);

        JLabel lblNewLabel_1 = new JLabel("Malzeme Adi :");
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_1.setBounds(129, 44, 142, 35);
        panel2.add(lblNewLabel_1);

        JLabel lblNewLabel_1_1 = new JLabel("Toplam Miktar : ");
        lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_1_1.setBounds(129, 121, 143, 35);
        panel2.add(lblNewLabel_1_1);

        JLabel lblNewLabel_1_2 = new JLabel("Depoda Bulunan Malzemeler : ");
        lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_1_2.setBounds(23, 328, 259, 35);
        panel2.add(lblNewLabel_1_2);

        JLabel lblNewLabel_1_3 = new JLabel("Birim Fiyat :");
        lblNewLabel_1_3.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_1_3.setBounds(134, 187, 122, 35);
        panel2.add(lblNewLabel_1_3);
        
        JSpinner toplamMiktarSpinner = new JSpinner();
        toplamMiktarSpinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
        toplamMiktarSpinner.setBounds(281, 121, 204, 35);
        panel2.add(toplamMiktarSpinner);

        // JComboBox tanımlaması
        comboBox = new JComboBox<>();
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 18));
        comboBox.setModel(new DefaultComboBoxModel<>(new String[] {"gram", "litre"}));
        comboBox.setBounds(281, 264, 204, 30);
        panel2.add(comboBox);

        JLabel lblNewLabel_2 = new JLabel("Birimi :");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_2.setBounds(171, 264, 85, 30);
        panel2.add(lblNewLabel_2);

        JButton ekleButton = new JButton("Ekle");
        ekleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Kullanıcıdan malzeme bilgilerini al
                String malzemeAdi = malzemeField.getText().trim();
                Number yeniMalzemeMiktar = (Number)toplamMiktarSpinner.getValue();
                Number toplamMiktarValue = (Number) miktarSpinner.getValue(); // Spinner'dan miktar değerini al
                String birim = (String) comboBox.getSelectedItem();
                Number spinnerValue = (Number) spinner.getValue(); // Fiyat spinner'ından gelen değer
                String secilenMalzeme = (String) materialComboBox.getSelectedItem(); // Seçilen malzeme

                // Boş alanların kontrolü
                if ((malzemeAdi.isEmpty() && secilenMalzeme == null) && toplamMiktarValue == null && toplamMiktarValue.doubleValue() <= 0 && spinnerValue == null || spinnerValue.doubleValue() <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Lütfen tüm alanları doldurun ve geçerli değerler girin.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Veritabanında malzeme adı kontrolü
                if (malzemeVarMi(malzemeAdi)) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Bu malzeme depoda zaten mevcut. Lütfen depodakinden farklı bir malzeme girin.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    double toplamMiktar = toplamMiktarValue.doubleValue(); // Spinner'dan alınan miktar
                    double birimFiyat = spinnerValue.doubleValue(); // Spinner değerini al
                    double yeniToplam = yeniMalzemeMiktar.doubleValue();

                    // ComboBox'tan bir malzeme seçildiyse
                    if (secilenMalzeme != null) {
                        int malzemeId = malzemAdindanIdyiAl(secilenMalzeme);

                        if (malzemeId > 0) {
                            double depoMiktar = malzemeToplamMiktariniAl(secilenMalzeme); // Seçilen malzemenin depo miktarını al

                            // Miktar kontrolü
                            if (toplamMiktar > depoMiktar) {
                                javax.swing.JOptionPane.showMessageDialog(null, "Girilen miktar depodaki toplam miktarı aşamaz. İsterseniz Arttır butonundan malzemeyi arttırabilirsini. Depodaki mevcut miktar: " + depoMiktar, "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                                return;
                            }

                            // Tarif ile seçilen malzemeyi ilişkilendir
                            tarifMalzemeIliskisiniKaydet(tarifId, malzemeId, toplamMiktar);
                            javax.swing.JOptionPane.showMessageDialog(null, "Seçilen malzeme tarif ile başarıyla ilişkilendirildi!", "Başarılı", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            javax.swing.JOptionPane.showMessageDialog(null, "Seçilen malzeme bulunamadı.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                        }
                    }

                    // Eğer malzemeField'a bir malzeme girildiyse
                    if (!malzemeAdi.isEmpty()) {
                        int yeniMalzemeId = veritabanınaMalzemeleriKaydet(malzemeAdi, yeniToplam, birim, birimFiyat);

                        if (yeniMalzemeId > 0) {
                            tarifMalzemeIliskisiniKaydet(tarifId, yeniMalzemeId, toplamMiktar);
                            javax.swing.JOptionPane.showMessageDialog(null, "Yeni malzeme başarıyla kaydedildi ve tarif ile ilişkilendirildi.", "Başarılı", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            javax.swing.JOptionPane.showMessageDialog(null, "Yeni malzeme kaydedilemedi.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                        }
                    }

                } catch (NumberFormatException ex) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Lütfen geçerli bir miktar girin.", "Hata", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }
		// Veritabanından seçilen malzemenin toplam miktarını döndüren metod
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
                return 0.0; // Hata durumunda veya malzeme bulunmazsa 0 döndür
            }

        });


            
            
            ekleButton.setBackground(new Color(128, 255, 0));
            ekleButton.setFont(new Font("Tahoma", Font.PLAIN, 36));
            ekleButton.setBounds(443, 436, 204, 65);
            panel2.add(ekleButton);
            
        

            JButton arttırButton = new JButton("Arttır");
         // Arttır butonu için event listener ekleme
            arttırButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // Seçilen malzemeyi al
                   
                    String secilenMalzeme = (String) materialComboBox.getSelectedItem(); // Seçimi al

                    if (secilenMalzeme == null) {
                        JOptionPane.showMessageDialog(null, "Lütfen önce bir malzeme seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    JFrame parentFrame = new JFrame("Parent Frame"); // Ana pencereyi burada oluşturabilirsiniz
                    parentFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    parentFrame.setSize(800, 600);
                    parentFrame.setLocationRelativeTo(null); // Pencereyi ekranın ortasına ayarlar
                    parentFrame.getContentPane().setLayout(new BorderLayout());
					// Arttırma penceresini aç
                    ArttirDialog arttirDialog = new ArttirDialog(parentFrame, secilenMalzeme); // Parent pencereyi doğru şekilde kullan
                    arttirDialog.setVisible(true); // Dialog penceresini göster
                }
            });


                   

                     

            
            
            arttırButton.setBackground(new Color(255, 165, 0));
            arttırButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
            arttırButton.setBounds(644, 373, 85, 21);
            panel2.add(arttırButton);
            
         
            
           
        }
    

    // Veritabanından malzeme isimlerini yükleyen yöntem
    private void veritabanındanMalzmeleriYukle() {
        try (Connection connection = DatabaseConnection.connect()) {
            String query = "SELECT malzeme_adi FROM malzemeler"; // SQL sorgusu
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String materialName = resultSet.getString("malzeme_adi");
                materialComboBox.addItem(materialName); 
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
 // Malzemeyi malzemeler tablosuna kaydeden metod
    private int veritabanınaMalzemeleriKaydet(String malzemeAdi, double toplamMiktar, String birim, double birimFiyat) {
        String insertMaterialQuery = "INSERT INTO malzemeler (malzeme_adi, toplam_miktar, malzeme_birim, birim_fiyat) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(insertMaterialQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {

         
            preparedStatement.setString(1, malzemeAdi);
            preparedStatement.setDouble(2, toplamMiktar);
            preparedStatement.setString(3, birim);
            preparedStatement.setDouble(4, birimFiyat);

            //sorguyu çalıştırma yeri 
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
    
    
    
 // Malzeme adından ID alma metodu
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

    // Malzeme adının veritabanında var olup olmadığını kontrol eden metot
    private boolean malzemeVarMi(String malzemeAdi) {
        String query = "SELECT COUNT(*) FROM malzemeler WHERE malzeme_adi = ?";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, malzemeAdi);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0; // Eğer 1'den fazla kayıt varsa, malzeme adı mevcuttur
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // Malzeme adı yok
    }
}
    
    
    
    

