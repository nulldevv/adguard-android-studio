package j8;

/** Bracket.java */
public class e {
    public final m8.w a;
    public final int b;
    public final boolean c;
    public final j8.e d;
    public final j8.f e;
    public boolean f;
    public boolean g;

    public e(m8.w item, int value, j8.e item2, j8.f item3, boolean flag) {
        this.f = true;
        this.g = false;
        this.a = item;
        this.b = value;
        this.c = flag;
        this.d = item2;
        this.e = item3;
    }

    public static j8.e a(m8.w item, int value, j8.e item2, j8.f item3) {
        j8.e item4 = new j8.e(item, value, item2, item3, true);
        return item4;
    }

    public static j8.e b(m8.w item, int value, j8.e item2, j8.f item3) {
        j8.e item4 = new j8.e(item, value, item2, item3, false);
        return item4;
    }
}
