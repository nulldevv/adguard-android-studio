package M7;

/** TypeSystemContext.kt */
public final class p {
    private p() {}

    public static final M7.t a(I7.x0 item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        int[] array = M7.p$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return M7.t.INV;
        }
        if (value2 == 2) {
            M7.t item2 = M7.t.IN;
            return item2;
        }
        if (value2 != 3) {
            m6.l item3 = new m6.l();
            throw item3;
        }
        M7.t item4 = M7.t.OUT;
        return item4;
    }
}
