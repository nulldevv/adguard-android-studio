package x4;

/** TextHandler.kt */
public final class c extends x4.g {
    public final android.graphics.Typeface g;

    public c(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.g((Object) context, "context");
        android.graphics.Typeface typeface = this.f();
        if (typeface != null) {
            this.g = typeface;
            return;
        }
        android.graphics.Typeface typeface2 = android.graphics.Typeface.SANS_SERIF;
        kotlin.jvm.internal.p.f((Object) typeface2, "SANS_SERIF");
        this.g = typeface2;
    }

    public final int h() {
        Integer integer = this.a();
        if (integer == null) {
            android.content.Context context = this.b();
            int value = i3.b.K0;
            return y3.c.a(context, value);
        }
        int value2 = integer.intValue();
        return value2;
    }

    public final float i() {
        i5.b item = this.c();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.L0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final float j() {
        i5.b item = this.d();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.M0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final android.graphics.Typeface k() {
        return this.g;
    }
}
