package P4;

/** RectangleShape.java */
public class k implements P4.c {
    public final String a;
    public final O4.m b;
    public final O4.m c;
    public final O4.b d;
    public final boolean e;

    public k(String text, O4.m item, O4.m item2, O4.b item3, boolean flag) {
        this.a = text;
        this.b = item;
        this.c = item2;
        this.d = item3;
        this.e = flag;
    }

    public K4.c a(com.airbnb.lottie.D item, Q4.b item2) {
        K4.o item3 = new K4.o(item, item2, this);
        return item3;
    }

    public O4.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public O4.m d() {
        return this.b;
    }

    public O4.m e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RectangleShape{position=");
        O4.m item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(", size=");
        O4.m item2 = this.c;
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
