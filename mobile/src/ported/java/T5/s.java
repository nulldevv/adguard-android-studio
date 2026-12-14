package T5;

/** ShapeTrimPath.java */
public class s implements T5.c {
    public final String a;
    public final T5.s$a b;
    public final S5.b c;
    public final S5.b d;
    public final S5.b e;
    public final boolean f;

    public s(String text, T5.s$a item, S5.b item2, S5.b item3, S5.b item4, boolean flag) {
        this.a = text;
        this.b = item;
        this.c = item2;
        this.d = item3;
        this.e = item4;
        this.f = flag;
    }

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        O5.u item3 = new O5.u(item2, this);
        return item3;
    }

    public S5.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public S5.b d() {
        return this.e;
    }

    public S5.b e() {
        return this.c;
    }

    public T5.s$a f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Trim Path: {start: ");
        S5.b item = this.c;
        stringBuilder.append((Object) item);
        stringBuilder.append(", end: ");
        S5.b item2 = this.d;
        stringBuilder.append((Object) item2);
        stringBuilder.append(", offset: ");
        S5.b item3 = this.e;
        stringBuilder.append((Object) item3);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
