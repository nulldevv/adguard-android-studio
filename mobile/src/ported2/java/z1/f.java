package z1;

/** LocalizationsStorageKey.kt */
public final class f implements e4.c {
    public static final z1.f$a i;
    public final int e;

    static {
        z1.f$a item = new z1.f$a((kotlin.jvm.internal.h) null);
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
