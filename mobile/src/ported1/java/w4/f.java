package w4;

/** VerticalOffsetHandler.kt */
public final class f extends w4.h {
    public f(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.g((Object) context, "context");
    }

    public final float d() {
        i5.b item = this.a();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.E0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final float e() {
        i5.b item = this.c();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.V0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }
}
