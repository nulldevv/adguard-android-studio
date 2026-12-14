package e4;

/** ColorHolder.kt */
public final class a extends y4.b {
    public final android.content.Context i;

    public a(android.content.Context context) {
        super((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.i = context;
    }

    public final void f(int value) {
        android.content.Context context = this.i;
        int value2 = B2.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        this.e((Object) integer);
    }
}
