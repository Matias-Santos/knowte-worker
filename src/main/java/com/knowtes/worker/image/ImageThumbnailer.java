package com.knowtes.worker.image;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public final class ImageThumbnailer {

    private ImageThumbnailer() {
    }

    public static byte[] createJpeg(byte[] source, int maximumDimension) {
        if (source == null || source.length == 0 || maximumDimension < 1) {
            throw new IllegalArgumentException("Image bytes and a positive maximum dimension are required.");
        }

        try {
            var image = ImageIO.read(new ByteArrayInputStream(source));
            if (image == null) {
                throw new IllegalArgumentException("The uploaded object is not a supported image.");
            }

            var scale = Math.min(1.0, (double) maximumDimension / Math.max(image.getWidth(), image.getHeight()));
            var width = Math.max(1, (int) Math.round(image.getWidth() * scale));
            var height = Math.max(1, (int) Math.round(image.getHeight() * scale));
            var thumbnail = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = thumbnail.createGraphics();
            try {
                graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                graphics.drawImage(image, 0, 0, width, height, null);
            } finally {
                graphics.dispose();
            }

            var output = new ByteArrayOutputStream();
            if (!ImageIO.write(thumbnail, "jpeg", output)) {
                throw new IllegalStateException("No JPEG image writer is available.");
            }
            return output.toByteArray();
        } catch (IOException exception) {
            throw new IllegalArgumentException("The uploaded image could not be decoded.", exception);
        }
    }
}
