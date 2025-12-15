package utils;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

public final class ImageCache {

    private static final Map<String, ImageIcon> CACHE = new HashMap<>();

    private ImageCache() {}

    public static ImageIcon getResourceImage(String resourcePath, int width, int height) {
        String key = resourcePath + "_" + width + "x" + height;

        if (CACHE.containsKey(key)) {
            return CACHE.get(key);
        }

        try {
            var stream = ImageCache.class.getResourceAsStream(resourcePath);
            if (stream == null) {
                throw new RuntimeException("No se encontró el recurso: " + resourcePath);
            }

            BufferedImage img = ImageIO.read(stream);
            Image scaled = getScaledImage(img, width, height);
            ImageIcon icon = new ImageIcon(scaled);

            CACHE.put(key, icon);
            return icon;

        } catch (IOException e) {
            throw new RuntimeException("Error al cargar la imagen: " + resourcePath, e);
        }
    }

    public static ImageIcon getImage(String path, int width, int height) {
        String key = path + "_" + width + "x" + height;

        if (CACHE.containsKey(key)) {
            return CACHE.get(key);
        }

        ImageIcon icon = new ImageIcon(path);
        Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaled);
        CACHE.put(key, scaledIcon);
        return scaledIcon;
    }

    public static void removeImage(String key) {
        CACHE.remove(key);
    }

    private static Image getScaledImage(BufferedImage srcImg, int maxWidth, int maxHeight) {
        int originalWidth = srcImg.getWidth();
        int originalHeight = srcImg.getHeight();

        double widthRatio = (double) maxWidth / originalWidth;
        double heightRatio = (double) maxHeight / originalHeight;
        double ratio = Math.min(widthRatio, heightRatio);

        int newWidth = (int) (originalWidth * ratio);
        int newHeight = (int) (originalHeight * ratio);

        BufferedImage resized = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = resized.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.drawImage(srcImg, 0, 0, newWidth, newHeight, null);
        g2.dispose();
        return resized;
    }
}
