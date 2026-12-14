package p2;

/** BusImpl.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final p2.d a() {
        return p2.f.f();
    }

    public final String b() {
        p2.d item = this.a();
        long value = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bus-#");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
