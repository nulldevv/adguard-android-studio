package x4;

/** LineHandler.kt */
public final class a extends x4.e {
    public a(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.g((Object) context, "context");
    }

    public final int d() {
        Integer integer = this.a();
        if (integer == null) {
            android.content.Context context = this.b();
            int value = i3.b.F0;
            return y3.c.a(context, value);
        }
        int value2 = integer.intValue();
        return value2;
    }

    public final float e() {
        i5.b item = this.c();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.G0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }
}
