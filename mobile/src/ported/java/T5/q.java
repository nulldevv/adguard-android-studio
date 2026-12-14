package T5;

/** ShapePath.java */
public class q implements T5.c {
    public final String a;
    public final int b;
    public final S5.h c;
    public final boolean d;

    public q(String text, int value, S5.h item, boolean flag) {
        this.a = text;
        this.b = value;
        this.c = item;
        this.d = flag;
    }

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        O5.r item3 = new O5.r(item, item2, this);
        return item3;
    }

    public String b() {
        return this.a;
    }

    public S5.h c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShapePath{name=");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append(", index=");
        int value = this.b;
        stringBuilder.append(value);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
