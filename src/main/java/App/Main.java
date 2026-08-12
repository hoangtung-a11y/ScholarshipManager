package App;

import lib.DataSeeder;
import lib.JsonStorage;
import lib.Repository;
import model.Bill;
import model.Offer;
import model.Sponsorship;
import ui.MainFrame;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        System.setProperty("file.encoding", "UTF-8");
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // fallback system default
        }

        UIManager.put("control", new Color(0xF0F2F5));
        UIManager.put("nimbusBase", new Color(0x4361EE));
        UIManager.put("nimbusBlueGrey", new Color(0x8892B0));
        UIManager.put("nimbusFocus", new Color(0x4361EE));
        UIManager.put("nimbusLightBackground", Color.WHITE);
        UIManager.put("text", new Color(0x1D1D1F));
        UIManager.put("ScrollBar.thumbHighlight", new Color(0xCCCCCC));
        UIManager.put("ScrollBar.width", 12);
        UIManager.put("defaultFont", new Font("SansSerif", Font.PLAIN, 14));

        SwingUtilities.invokeLater(() -> {
            Repository<Offer> offerRepo = new Repository<>( // con trỏ vào file json để đọc giữ liệu
                "data/offers.json",
                JsonStorage.getListType(Offer.class),
                Offer::getId
            );
            Repository<Sponsorship> sponsorRepo = new Repository<>(
                "data/sponsorships.json",
                JsonStorage.getListType(Sponsorship.class),
                Sponsorship::getId
            );
            Repository<Bill> billRepo = new Repository<>(
                "data/bills.json",
                JsonStorage.getListType(Bill.class),
                Bill::getId
            );

            DataSeeder.seed(offerRepo, sponsorRepo, billRepo);

            MainFrame frame = new MainFrame(offerRepo, sponsorRepo, billRepo);// màn hình chính giao diện
            frame.setVisible(true);
        });
    }
}
