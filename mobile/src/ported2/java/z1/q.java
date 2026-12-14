package z1;

/** LocalizationsStorageKey.kt */
public final class q implements e4.c {
    public static final z1.q$a i;
    public final int e;

    static {
        z1.q$a item = new z1.q$a((kotlin.jvm.internal.h) null);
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
