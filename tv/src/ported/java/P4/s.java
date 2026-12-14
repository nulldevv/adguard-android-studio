package P4;

/** ShapeTrimPath.java */
public class s implements P4.c {
    public final String a;
    public final P4.s$a b;
    public final O4.b c;
    public final O4.b d;
    public final O4.b e;
    public final boolean f;

    public s(String text, P4.s$a item, O4.b item2, O4.b item3, O4.b item4, boolean flag) {
        this.a = text;
        this.b = item;
        this.c = item2;
        this.d = item3;
        this.e = item4;
        this.f = flag;
    }

    public K4.c a(com.airbnb.lottie.D item, Q4.b item2) {
        K4.u item3 = new K4.u(item2, this);
        return item3;
    }

    public O4.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public O4.b d() {
        return this.e;
    }

    public O4.b e() {
        return this.c;
    }

    public P4.s$a f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Trim Path: {start: ");
        O4.b item = this.c;
        stringBuilder.append((Object) item);
        stringBuilder.append(", end: ");
        O4.b item2 = this.d;
        stringBuilder.append((Object) item2);
        stringBuilder.append(", offset: ");
        O4.b item3 = this.e;
        stringBuilder.append((Object) item3);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
