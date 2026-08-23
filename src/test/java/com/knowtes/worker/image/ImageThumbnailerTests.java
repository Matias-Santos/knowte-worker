package com.knowtes.worker.image;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ImageThumbnailerTests {

    @Test
    void createsAThumbnailWithoutStretchingTheImage() throws Exception {
        var source = new BufferedImage(1_000, 500, BufferedImage.TYPE_INT_RGB);
        var bytes = new ByteArrayOutputStream();
        ImageIO.write(source, "png", bytes);

        var thumbnailBytes = ImageThumbnailer.createJpeg(bytes.toByteArray(), 200);
        var thumbnail = ImageIO.read(new ByteArrayInputStream(thumbnailBytes));

        assertThat(thumbnail.getWidth()).isEqualTo(200);
        assertThat(thumbnail.getHeight()).isEqualTo(100);
    }

    @Test
    void rejectsNonImageContent() {
        assertThatThrownBy(() -> ImageThumbnailer.createJpeg(new byte[]{1, 2, 3}, 200))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("supported image");
    }
}
