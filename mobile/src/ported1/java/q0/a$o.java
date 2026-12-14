package q0;

/** LogDataManager.kt */
public final class a$o implements q0.a$p {
    public final String a;
    public final String b;

    public a$o(String key, String string) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) string, "string");
        this.a = key;
        this.b = string;
    }

    public long a() {
        String text = this.b;
        return x3.e.b((CharSequence) text, 0, 0, 3, (Object) null);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }
}
