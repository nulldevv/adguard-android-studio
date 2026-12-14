package o1;

/** LocalizationsStorageKey.kt */
public final class q implements h3.c {
    public static final o1.q$a i;
    public final int e;

    static {
        o1.q$a item = new o1.q$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public q(int value) {
        this.e = value;
    }

    public int a() {
        return this.e;
    }

    public String getValue() {
        int value = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tag_");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
