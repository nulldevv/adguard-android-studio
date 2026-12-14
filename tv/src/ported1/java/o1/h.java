package o1;

/** LocalizationsStorageKey.kt */
public final class h implements h3.c {
    public static final o1.h$a i;
    public final int e;

    static {
        o1.h$a item = new o1.h$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public h(int value) {
        this.e = value;
    }

    public int a() {
        return this.e;
    }

    public String getValue() {
        int value = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("filter_");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
