package T0;

/** VpnPrepareState.kt */
public final class j$a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final T0.j a(V4.a$a errorType) {
        kotlin.jvm.internal.p.g((Object) errorType, "errorType");
        int[] array = T0.j$a$a.a;
        int value = ((Enum) errorType).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return T0.j.Canceled;
        }
        if (value2 == 2) {
            T0.j item = T0.j.NoFirmwareSupport;
            return item;
        }
        if (value2 == 3) {
            T0.j item2 = T0.j.SystemDialogDoesNotSupport;
            return item2;
        }
        if (value2 != 4) {
            e7.l item3 = new e7.l();
            throw item3;
        }
        T0.j item4 = T0.j.NotReady;
        return item4;
    }
}
