package N0;

/** VpnPrepareState.kt */
public final class j$a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final N0.j a(S3.a$a errorType) {
        kotlin.jvm.internal.p.f((Object) errorType, "errorType");
        int[] array = N0.j$a$a.a;
        int value = ((Enum) errorType).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return N0.j.Canceled;
        }
        if (value2 == 2) {
            N0.j item = N0.j.NoFirmwareSupport;
            return item;
        }
        if (value2 == 3) {
            N0.j item2 = N0.j.SystemDialogDoesNotSupport;
            return item2;
        }
        if (value2 != 4) {
            m6.l item3 = new m6.l();
            throw item3;
        }
        N0.j item4 = N0.j.NotReady;
        return item4;
    }
}
