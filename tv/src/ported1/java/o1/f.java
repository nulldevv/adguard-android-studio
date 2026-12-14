package o1;

/** LocalizationsStorageKey.kt */
public final class f implements h3.c {
    public static final o1.f$a i;
    public final int e;

    static {
        o1.f$a item = new o1.f$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public f(int value) {
        this.e = value;
    }

    public int a() {
        return this.e;
    }

    public String getValue() {
        int value = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dns_tag_");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
