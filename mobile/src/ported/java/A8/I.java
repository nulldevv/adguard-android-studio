package A8;

/** KotlinType.kt */
public final class I {
    private I() {}

    public static final boolean a(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.w0 item2 = item.M0();
        boolean flag = item2 instanceof C8.h;
        if (flag) {
            return true;
        }
        boolean flag2 = item2 instanceof A8.A;
        if (!flag2) {
            return false;
        }
        A8.A item3 = (A8.A) item2;
        A8.O item4 = item3.Q0();
        boolean flag3 = item4 instanceof C8.h;
        if (!flag3) {
            return false;
        }
        return true;
    }

    public static final boolean b(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        return A8.t0.l(item);
    }
}
