package T0;

/** StateInfo.kt */
public final class i$b$a {
    public i$b$a() {}

    public i$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final T0.i$b a(T0.j vpnPrepareState) {
        kotlin.jvm.internal.p.g((Object) vpnPrepareState, "vpnPrepareState");
        int[] array = T0.i$b$a$a.a;
        int value = ((Enum) vpnPrepareState).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                return T0.i$b.NoCause;
            }
            case 2:
            {
                T0.i$b item = T0.i$b.FirmwareDoesNotSupportVpn;
                return item;
            }
            case 3:
            {
                T0.i$b item2 = T0.i$b.SystemVpnDialogDoesNotSupportByFirmware;
                return item2;
            }
            case 4:
            case 5:
            {
                T0.i$b item3 = T0.i$b.UserCanceledVpnProfileCreation;
                return item3;
            }
            case 6:
            {
                T0.i$b item4 = T0.i$b.VpnProfileNotCreatedByUnknownReason;
                return item4;
            }
        }
        e7.l item5 = new e7.l();
        throw item5;
    }
}
