package o;

/** PowerProfileXmlPropertiesCollector.kt */
public final class c$b {
    public final String a;
    public final String b;
    public final int c;

    public c$b(String timeKey, String powerKey, int value) {
        kotlin.jvm.internal.p.f((Object) timeKey, "timeKey");
        kotlin.jvm.internal.p.f((Object) powerKey, "powerKey");
        this.a = timeKey;
        this.b = powerKey;
        this.c = value;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
