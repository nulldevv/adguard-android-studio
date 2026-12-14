package x4;

/** MarkerHandler.kt */
public final class b extends x4.f {
    public b(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.g((Object) context, "context");
    }

    public final int e() {
        Integer integer = this.a();
        if (integer == null) {
            android.content.Context context = this.b();
            int value = i3.b.H0;
            return y3.c.a(context, value);
        }
        int value2 = integer.intValue();
        return value2;
    }

    public final float f() {
        i5.b item = this.d();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.I0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final float g() {
        i5.b item = this.c();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.J0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }
}
