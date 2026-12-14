package E8;

/** TypeSystemContext.kt */
public final class p {
    private p() {}

    public static final E8.t a(A8.x0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        int[] array = E8.p$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return E8.t.INV;
        }
        if (value2 == 2) {
            E8.t item2 = E8.t.IN;
            return item2;
        }
        if (value2 != 3) {
            e7.l item3 = new e7.l();
            throw item3;
        }
        E8.t item4 = E8.t.OUT;
        return item4;
    }
}
