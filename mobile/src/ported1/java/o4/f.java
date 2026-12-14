package o4;

/** SharedPreferencesInfoFactoryImpl.kt */
public final class f implements o4.d {
    public final android.content.Context a;

    public f(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = context;
    }

    public o4.c a(String text) {
        android.content.Context context = this.a;
        o4.c$a item = new o4.c$a(text, context);
        return item;
    }
}
