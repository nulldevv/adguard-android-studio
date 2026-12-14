package B3;

/** ViewInfos.kt */
public abstract class i extends B3.x {
    public i(B3.x$a type) {
        super(type, 0, 2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) type, "type");
    }

    public String toString() {
        B3.x$a item = this.b();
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
