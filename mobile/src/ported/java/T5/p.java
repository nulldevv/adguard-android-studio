package T5;

/** ShapeGroup.java */
public class p implements T5.c {
    public final String a;
    public final java.util.List b;
    public final boolean c;

    public p(String text, java.util.List list, boolean flag) {
        this.a = text;
        this.b = list;
        this.c = flag;
    }

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        O5.d item3 = new O5.d(item, item2, this);
        return item3;
    }

    public java.util.List b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShapeGroup{name=\'");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append("\' Shapes: ");
        java.util.List list = this.b;
        Object[] array = list.toArray();
        String text2 = java.util.Arrays.toString(array);
        stringBuilder.append(text2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
