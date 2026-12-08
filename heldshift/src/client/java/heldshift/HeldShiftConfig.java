package heldshift;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class HeldShiftConfig {
    public static int x = 0;      // positif geser ke kanan
    public static int y = -20;    // negatif geser ke atas
    public static int size = 100; // ukuran dalam persen
    public static int align = 1;  // 0 kiri, 1 tengah, 2 kanan

    private static final Path FILE =
            FabricLoader.getInstance().getConfigDir().resolve("heldshift.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        try (var in = Files.newInputStream(FILE)) {
            Properties p = new Properties();
            p.load(in);
            x = Integer.parseInt(p.getProperty("x", "0"));
            y = Integer.parseInt(p.getProperty("y", "-20"));
            size = Integer.parseInt(p.getProperty("size", "100"));
            align = Integer.parseInt(p.getProperty("align", "1"));
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try (var out = Files.newOutputStream(FILE)) {
            Properties p = new Properties();
            p.setProperty("x", String.valueOf(x));
            p.setProperty("y", String.valueOf(y));
            p.setProperty("size", String.valueOf(size));
            p.setProperty("align", String.valueOf(align));
            p.store(out, "Held Shift");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
