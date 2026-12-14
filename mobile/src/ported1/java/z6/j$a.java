package z6;

/** IconForm.kt */
public final class j$a {
    public android.graphics.drawable.Drawable a;
    public Integer b;
    public z6.k c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final android.content.Context h;

    public j$a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.h = context;
        z6.k item = z6.k.START;
        this.c = item;
        float value = (float) 28;
        android.content.res.Resources resources = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float value2 = android.util.TypedValue.applyDimension(1, value, displayMetrics);
        int value3 = v7.a.d(value2);
        this.d = value3;
        android.content.res.Resources resources2 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources2, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
        float value4 = android.util.TypedValue.applyDimension(1, value, displayMetrics2);
        int value5 = v7.a.d(value4);
        this.e = value5;
        float value6 = (float) 8;
        android.content.res.Resources resources3 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources3, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics3 = resources3.getDisplayMetrics();
        float value7 = android.util.TypedValue.applyDimension(1, value6, displayMetrics3);
        int value8 = v7.a.d(value7);
        this.f = value8;
        this.g = -1;
    }

    public final z6.j a() {
        return new z6.j(this);
    }

    public final z6.j$a b(android.graphics.drawable.Drawable drawable) {
        this.a = drawable;
        return this;
    }

    public final z6.j$a c(z6.k value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        this.c = value;
        return this;
    }

    public final z6.j$a d(int value) {
        this.g = value;
        return this;
    }

    public final z6.j$a e(int value) {
        this.e = value;
        return this;
    }

    public final z6.j$a f(int value) {
        this.f = value;
        return this;
    }

    public final z6.j$a g(int value) {
        this.d = value;
        return this;
    }
}
