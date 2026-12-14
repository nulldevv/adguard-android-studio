package i5;

/** ColorHolder.kt */
public final class a extends C5.b {
    public final android.content.Context i;

    public a(android.content.Context context) {
        super((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.i = context;
    }

    public final void g(int value) {
        android.content.Context context = this.i;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        this.f((Object) integer);
    }
}
