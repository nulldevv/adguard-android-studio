package P4;

/** ShapeFill.java */
public class o implements P4.c {
    public final boolean a;
    public final android.graphics.Path.FillType b;
    public final String c;
    public final O4.a d;
    public final O4.d e;
    public final boolean f;

    public o(String text, boolean flag, android.graphics.Path.FillType fillType, O4.a item, O4.d item2, boolean flag2) {
        this.c = text;
        this.a = flag;
        this.b = fillType;
        this.d = item;
        this.e = item2;
        this.f = flag2;
    }

    public K4.c a(com.airbnb.lottie.D item, Q4.b item2) {
        K4.g item3 = new K4.g(item, item2, this);
        return item3;
    }

    public O4.a b() {
        return this.d;
    }

    public android.graphics.Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public O4.d e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShapeFill{color=, fillEnabled=");
        boolean flag = this.a;
        stringBuilder.append(flag);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
