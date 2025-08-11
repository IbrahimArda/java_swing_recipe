package ibardo77;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.border.MatteBorder;

public class ArttirDialog extends JDialog {

    private String secilenMalzeme;

    public ArttirDialog(JFrame parent, String secilenMalzeme) {
        super(parent, "Malzeme Miktarını Arttır", true);
        this.secilenMalzeme = secilenMalzeme;
        initializeDialog();
    }

    private void initializeDialog() {
        // Pencere ayarları
        setSize(300, 250);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel oluşturma ve ayarlama
        JPanel panel = new JPanel();
        panel.setBorder(new MatteBorder(4, 4, 4, 4, new Color(255, 99, 71)));
        panel.setLayout(null);
        getContentPane().add(panel, BorderLayout.CENTER);

        // "Arttırılacak Miktar" etiketi
        JLabel lblNewLabel = new JLabel("Arttırılacak Miktar :");
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(10, 30, 120, 30);
        panel.add(lblNewLabel);

        // Spinner oluşturma ve ayarlama
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(0, 0, Double.MAX_VALUE, 0.1));
        spinner.setFont(new Font("Arial Black", Font.PLAIN, 12));
        spinner.setBounds(140, 35, 120, 30);
        panel.add(spinner);

        // Kaydet butonu oluşturma ve ayarlama
        JButton kaydetButton = new JButton("Kaydet");
        kaydetButton.setBackground(new Color(95, 158, 160));
        kaydetButton.setForeground(new Color(255, 255, 240));
        kaydetButton.setFont(new Font("Arial Black", Font.PLAIN, 12));
        kaydetButton.setBounds(90, 100, 100, 30);
        panel.add(kaydetButton);

        // Kaydet butonu tıklama olayı
        kaydetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               
                Number arttirMiktar = (Number) spinner.getValue();

               
                if (arttirMiktar == null || arttirMiktar.doubleValue() <= 0) {
                    JOptionPane.showMessageDialog(null, "Geçerli bir miktar girin.", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                
                boolean basarili = malzemeninToplamMiktariGuncelle(secilenMalzeme, arttirMiktar.doubleValue());
                if (basarili) {
                    JOptionPane.showMessageDialog(null, "Malzeme miktarı başarıyla güncellendi!", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                    dispose(); 
                } else {
                    JOptionPane.showMessageDialog(null, "Miktar güncellenemedi.", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private boolean malzemeninToplamMiktariGuncelle(String malzemeAdi, double miktarArttir) {
        String updateQuery = "UPDATE malzemeler SET toplam_miktar = toplam_miktar + ? WHERE malzeme_adi = ?";
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)) {

            
            preparedStatement.setDouble(1, miktarArttir);
            preparedStatement.setString(2, malzemeAdi);

         
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; 

        } catch (SQLException e) {
            e.printStackTrace();
            return false; 
        }
    }
}
