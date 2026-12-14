package N5;

/** LPaint.java */
public class a extends android.graphics.Paint {
    public a() {
        super();
    }

    public a(int value) {
        super(value);
    }

    public a(int value, android.graphics.PorterDuff.Mode mode) {
        super(value);
        android.graphics.PorterDuffXfermode porterDuffXfermode = new android.graphics.PorterDuffXfermode(mode);
        this.setXfermode((android.graphics.Xfermode) porterDuffXfermode);
    }

    public a(android.graphics.PorterDuff.Mode mode) {
        super();
        android.graphics.PorterDuffXfermode porterDuffXfermode = new android.graphics.PorterDuffXfermode(mode);
        this.setXfermode((android.graphics.Xfermode) porterDuffXfermode);
    }

    public void setAlpha(int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 >= 30) {
            int value3 = Y5.g.c(value, 0, 255);
            super.setAlpha(value3);
            return;
        }
        int value4 = this.getColor();
        int value5 = Y5.g.c(value, 0, 255);
        int value6 = (value5 << 24);
        int value7 = (value4 & 0xffffff);
        int value8 = (value6 | value7);
        this.setColor(value8);
    }

    public void setTextLocales(android.os.LocaleList localeList) {

    }
}
