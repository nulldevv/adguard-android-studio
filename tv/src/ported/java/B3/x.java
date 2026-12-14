package B3;

/** ViewInfos.kt */
public abstract class x {
    public final B3.x$a a;
    public int b;

    public x(B3.x$a type, int value) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        this.a = type;
        this.b = value;
    }

    public x(B3.x$a item, int value, int value2, kotlin.jvm.internal.h item2) {
        this(item, ((value2 & 2) != 0 ? 0 : value));
    }

    public final int a() {
        return this.b;
    }

    public final B3.x$a b() {
        return this.a;
    }

    public String toString() {
        B3.x$a item = this.a;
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
