package w4;

/** LegendHandler.kt */
public final class e extends w4.g {
    public e(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.g((Object) context, "context");
    }

    public final String k() {
        String text = this.b();
        if (text != null) {
            return text;
        }
        return "";
    }

    public final String l() {
        String text = this.e();
        if (text != null) {
            return text;
        }
        return "";
    }

    public final int m() {
        Integer integer = this.f();
        if (integer == null) {
            android.content.Context context = this.a();
            int value = i3.b.N0;
            return y3.c.a(context, value);
        }
        int value2 = integer.intValue();
        return value2;
    }

    public final float n() {
        i5.b item = this.c();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.a();
            int value = i3.b.O0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final float o() {
        i5.b item = this.d();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.a();
            int value = i3.b.P0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final float p() {
        i5.b item = this.g();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.a();
            int value = i3.b.Q0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final android.graphics.Typeface q() {
        android.graphics.Typeface typeface = this.h();
        if (typeface != null) {
            return typeface;
        }
        android.graphics.Typeface typeface2 = android.graphics.Typeface.SANS_SERIF;
        kotlin.jvm.internal.p.f((Object) typeface2, "SANS_SERIF");
        return typeface2;
    }
}
