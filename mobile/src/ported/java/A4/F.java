package A4;

/** ViewInfos.kt */
public abstract class F {
    public final A4.F$a a;
    public int b;

    public F(A4.F$a type, int value) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        this.a = type;
        this.b = value;
    }

    public F(A4.F$a item, int value, int value2, kotlin.jvm.internal.h item2) {
        this(item, ((value2 & 2) != 0 ? 0 : value));
    }

    public final int a() {
        return this.b;
    }

    public final A4.F$a b() {
        return this.a;
    }

    public final void c(int value) {
        this.b = value;
    }

    public String toString() {
        A4.F$a item = this.a;
        int value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ViewInfo[type=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", topMargin=");
        stringBuilder.append(value);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
