package b9;

/** Bracket.java */
public class e {
    public final e9.w a;
    public final int b;
    public final boolean c;
    public final b9.e d;
    public final b9.f e;
    public boolean f;
    public boolean g;

    public e(e9.w item, int value, b9.e item2, b9.f item3, boolean flag) {
        this.f = true;
        this.g = false;
        this.a = item;
        this.b = value;
        this.c = flag;
        this.d = item2;
        this.e = item3;
    }

    public static b9.e a(e9.w item, int value, b9.e item2, b9.f item3) {
        b9.e item4 = new b9.e(item, value, item2, item3, true);
        return item4;
    }

    public static b9.e b(e9.w item, int value, b9.e item2, b9.f item3) {
        b9.e item4 = new b9.e(item, value, item2, item3, false);
        return item4;
    }
}
