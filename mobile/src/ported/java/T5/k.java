package T5;

/** RectangleShape.java */
public class k implements T5.c {
    public final String a;
    public final S5.m b;
    public final S5.m c;
    public final S5.b d;
    public final boolean e;

    public k(String text, S5.m item, S5.m item2, S5.b item3, boolean flag) {
        this.a = text;
        this.b = item;
        this.c = item2;
        this.d = item3;
        this.e = flag;
    }

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        O5.o item3 = new O5.o(item, item2, this);
        return item3;
    }

    public S5.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public S5.m d() {
        return this.b;
    }

    public S5.m e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RectangleShape{position=");
        S5.m item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(", size=");
        S5.m item2 = this.c;
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
