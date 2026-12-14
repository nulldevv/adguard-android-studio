package R5;

/** DocumentData.java */
public class b {
    public String a;
    public String b;
    public float c;
    public R5.b$a d;
    public int e;
    public float f;
    public float g;
    public int h;
    public int i;
    public float j;
    public boolean k;

    public b() {}

    public b(String text, String text2, float value, R5.b$a item, int value2, float value3, float value4, int value5, int value6, float value7, boolean flag) {
        this.a(text, text2, value, item, value2, value3, value4, value5, value6, value7, flag);
    }

    public void a(String text, String text2, float value, R5.b$a item, int value2, float value3, float value4, int value5, int value6, float value7, boolean flag) {
        this.a = text;
        this.b = text2;
        this.c = value;
        this.d = item;
        this.e = value2;
        this.f = value3;
        this.g = value4;
        this.h = value5;
        this.i = value6;
        this.j = value7;
        this.k = flag;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        float value6 = (float) value5;
        float value7 = this.c;
        float value8 = (value6 + value7);
        int value9 = (int) value8;
        int value10 = (value9 * 31);
        R5.b$a item = this.d;
        int value11 = ((Enum) item).ordinal();
        int value12 = (value10 + value11);
        int value13 = (value12 * 31);
        int value14 = this.e;
        int value15 = (value13 + value14);
        float value16 = this.f;
        int value17 = Float.floatToRawIntBits(value16);
        long value18 = (long) value17;
        int value19 = (value15 * 31);
        long value20 = (value18 >>> 32);
        long value21 = (value18 ^ value20);
        int value22 = (int) value21;
        int value23 = (value19 + value22);
        int value24 = (value23 * 31);
        int value25 = this.h;
        return (value24 + value25);
    }
}
