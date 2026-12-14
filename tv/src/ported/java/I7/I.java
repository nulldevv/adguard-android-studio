package I7;

/** KotlinType.kt */
public final class I {
    private I() {}

    public static final boolean a(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.w0 item2 = item.M0();
        boolean flag = item2 instanceof K7.h;
        if (flag) {
            return true;
        }
        boolean flag2 = item2 instanceof I7.A;
        if (!flag2) {
            return false;
        }
        I7.A item3 = (I7.A) item2;
        I7.O item4 = item3.Q0();
        boolean flag3 = item4 instanceof K7.h;
        if (!flag3) {
            return false;
        }
        return true;
    }

    public static final boolean b(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        return I7.t0.l(item);
    }
}
