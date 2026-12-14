package androidx.palette.graphics;

/** ColorCutQuantizer.java */
final class ColorCutQuantizer$1 implements java.util.Comparator {
    public ColorCutQuantizer$1() {}

    public int compare(androidx.palette.graphics.ColorCutQuantizer$Vbox vbox, androidx.palette.graphics.ColorCutQuantizer$Vbox vbox2) {
        int value = vbox2.getVolume();
        int value2 = vbox.getVolume();
        return (value - value2);
    }

    public int compare(Object object, Object object2) {
        androidx.palette.graphics.ColorCutQuantizer$Vbox vbox = (androidx.palette.graphics.ColorCutQuantizer$Vbox) object;
        androidx.palette.graphics.ColorCutQuantizer$Vbox vbox2 = (androidx.palette.graphics.ColorCutQuantizer$Vbox) object2;
        return this.compare(vbox, vbox2);
    }
}
