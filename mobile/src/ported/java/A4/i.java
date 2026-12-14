package A4;

/** ViewInfos.kt */
public abstract class i extends A4.F {
    public i(A4.F$a type) {
        super(type, 0, 2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) type, "type");
    }

    public String toString() {
        A4.F$a item = this.b();
        int value = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActViewInfo[type=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", topMargin=");
        stringBuilder.append(value);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
