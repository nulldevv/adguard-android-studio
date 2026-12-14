package R5;

/** Marker.java */
public class h {
    public final String a;
    public final float b;
    public final float c;

    public h(String text, float value, float value2) {
        this.a = text;
        this.c = value2;
        this.b = value;
    }

    public boolean a(String text) {
        String text2 = this.a;
        boolean flag = text2.equalsIgnoreCase(text);
        if (!flag) {
            String text3 = this.a;
            boolean flag2 = text3.endsWith("\r");
            if (!flag2) {
                return false;
            }
            String text4 = this.a;
            int value = text4.length();
            int value2 = (value - 1);
            String text5 = text4.substring(0, value2);
            boolean flag3 = text5.equalsIgnoreCase(text);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return true;
    }
}
