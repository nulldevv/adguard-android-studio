package h3;

/** StorageKeyImpl.kt */
public final class d implements h3.c, a3.b {
    public static final h3.d$a i;
    public final String e;

    static {
        h3.d$a item = new h3.d$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public d(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        this.e = value;
    }

    public String getValue() {
        return this.e;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.getValue();
        view.h(text);
    }
}
