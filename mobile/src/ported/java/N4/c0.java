package N4;

/** SwipeHandlers.kt */
public class c0 extends N4.a0 {
    public kotlin.jvm.functions.Function1 h;
    public kotlin.jvm.functions.Function1 i;
    public final android.graphics.drawable.Drawable j;
    public final int k;

    public c0(N4.Z direction, android.content.Context context) {
        super(direction, context);
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        kotlin.jvm.internal.p.g((Object) context, "context");
        N4.c0$a item = new N4.c0$a(this);
        this.h = item;
        N4.c0$b item2 = new N4.c0$b(this);
        this.i = item2;
        int value = i3.b.a0;
        int value2 = y3.j.a(context, value);
        android.graphics.drawable.Drawable drawable = androidx.core.content.ContextCompat.getDrawable(context, value2);
        this.j = drawable;
        int value3 = i3.b.Z;
        int value4 = y3.c.a(context, value3);
        this.k = value4;
    }

    public static final int k(N4.c0 item) {
        return item.k;
    }

    public static final android.graphics.drawable.Drawable l(N4.c0 item) {
        return item.j;
    }

    public kotlin.jvm.functions.Function1 m() {
        return this.h;
    }

    public kotlin.jvm.functions.Function1 n() {
        return this.i;
    }
}
