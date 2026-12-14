package R4;

/** SwipeContent.kt */
public final class i {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final android.text.TextPaint f;

    public i(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        int value = i3.b.d1;
        float value2 = y3.f.b(context, value);
        this.a = value2;
        int value3 = i3.b.b1;
        float value4 = y3.f.b(context, value3);
        this.b = value4;
        int value5 = i3.b.c1;
        float value6 = y3.f.b(context, value5);
        this.c = value6;
        int value7 = i3.b.e1;
        float value8 = y3.f.b(context, value7);
        this.d = value8;
        int value9 = i3.b.f1;
        float value10 = y3.f.b(context, value9);
        this.e = value10;
        android.text.TextPaint textPaint = new android.text.TextPaint(1);
        int value11 = i3.b.h0;
        float value12 = y3.f.b(context, value11);
        ((android.graphics.Paint) textPaint).setTextSize(value12);
        int value13 = i3.b.g0;
        int value14 = y3.j.a(context, value13);
        android.graphics.Typeface typeface = androidx.core.content.res.ResourcesCompat.getFont(context, value14);
        ((android.graphics.Paint) textPaint).setTypeface(typeface);
        this.f = textPaint;
    }

    public final float a() {
        return this.b;
    }

    public final float b() {
        return this.c;
    }

    public final float c() {
        return this.a;
    }
}
