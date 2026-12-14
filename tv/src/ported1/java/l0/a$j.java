package l0;

/** LogDataManager.kt */
public final class a$j implements l0.a$k {
    public final String a;
    public final String b;

    public a$j(String key, String string) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) string, "string");
        this.a = key;
        this.b = string;
    }

    public long a() {
        String text = this.b;
        return A2.e.b((CharSequence) text, 0, 0, 3, (Object) null);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }
}
