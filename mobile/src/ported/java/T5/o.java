package T5;

/** ShapeFill.java */
public class o implements T5.c {
    public final boolean a;
    public final android.graphics.Path.FillType b;
    public final String c;
    public final S5.a d;
    public final S5.d e;
    public final boolean f;

    public o(String text, boolean flag, android.graphics.Path.FillType fillType, S5.a item, S5.d item2, boolean flag2) {
        this.c = text;
        this.a = flag;
        this.b = fillType;
        this.d = item;
        this.e = item2;
        this.f = flag2;
    }

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        O5.g item3 = new O5.g(item, item2, this);
        return item3;
    }

    public S5.a b() {
        return this.d;
    }

    public android.graphics.Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public S5.d e() {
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
