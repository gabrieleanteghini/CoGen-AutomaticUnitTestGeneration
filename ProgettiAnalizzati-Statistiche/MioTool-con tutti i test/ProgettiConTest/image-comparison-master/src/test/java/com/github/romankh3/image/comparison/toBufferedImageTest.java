package com.github.romankh3.image.comparison;

@Test
public void testToBufferedImageWithBufferedImage() {
    BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
    BufferedImage result = ImageComparisonUtil.toBufferedImage(bufferedImage);
    assertNotNull(result);
    assertSame(bufferedImage, result);
}

@Test
public void testToBufferedImageWithAnotherImage() {
    Image image = Toolkit.getDefaultToolkit().createImage("path/to/image.png");
    BufferedImage result = ImageComparisonUtil.toBufferedImage(image);
    assertNotNull(result);
    assertNotSame(image, result);
}

@Test
public void testToBufferedImageWithNullImage() {
    assertThrows(NullPointerException.class, () -> {
        ImageComparisonUtil.toBufferedImage(null);
    });
}

@Test
public void testToBufferedImageWithBufferedImageAlphaPremultiplied() {
    BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB_PRE);
    BufferedImage result = ImageComparisonUtil.toBufferedImage(bufferedImage);
    assertNotNull(result);
    assertSame(bufferedImage, result);
}

@Test
public void testToBufferedImageWithBufferedImageByteBinary() {
    BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_BYTE_BINARY);
    BufferedImage result = ImageComparisonUtil.toBufferedImage(bufferedImage);
    assertNotNull(result);
    assertSame(bufferedImage, result);
}

@Test
public void testToBufferedImageWithBufferedImageCustomColorModel() {
    ColorModel colorModel = new DirectColorModel(32, 0xff0000, 0x00ff00, 0x0000ff);
    BufferedImage bufferedImage = new BufferedImage(colorModel, colorModel.createCompatibleWritableRaster(100, 100), colorModel.isAlphaPremultiplied(), null);
    BufferedImage result = ImageComparisonUtil.toBufferedImage(bufferedImage);
    assertNotNull(result);
    assertSame(bufferedImage, result);
}