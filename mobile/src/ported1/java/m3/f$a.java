package m3;

/** BusImpl.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final m3.d a() {
        return m3.f.f();
    }

    public final String b() {
        m3.d item = this.a();
        long value = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bus-#");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
