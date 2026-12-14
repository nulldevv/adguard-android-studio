package w4;

/** ChartHandler.kt */
public final class d extends w4.a {
    public d(java.util.Collection points, android.content.Context context) {
        super(points, context);
        kotlin.jvm.internal.p.g((Object) points, "points");
        kotlin.jvm.internal.p.g((Object) context, "context");
    }

    public final int h() {
        Integer integer = this.a();
        if (integer == null) {
            android.content.Context context = this.b();
            int value = i3.b.T0;
            return y3.c.a(context, value);
        }
        int value2 = integer.intValue();
        return value2;
    }

    public final boolean i() {
        Boolean item = this.d();
        if (item == null) {
            android.content.Context context = this.b();
            int value = i3.b.R0;
            return y3.b.a(context, value, false);
        }
        boolean flag = item.booleanValue();
        return flag;
    }

    public final float j() {
        i5.b item = this.e();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.S0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }

    public final float k() {
        i5.b item = this.f();
        Object object = ((C5.b) item).a();
        Float item2 = (Float) object;
        if (item2 == null) {
            android.content.Context context = this.b();
            int value = i3.b.U0;
            return y3.f.b(context, value);
        }
        float value2 = item2.floatValue();
        return value2;
    }
}
