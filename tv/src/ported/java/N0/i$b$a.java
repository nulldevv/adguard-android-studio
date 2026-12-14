package N0;

/** StateInfo.kt */
public final class i$b$a {
    public i$b$a() {}

    public i$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final N0.i$b a(N0.j vpnPrepareState) {
        kotlin.jvm.internal.p.f((Object) vpnPrepareState, "vpnPrepareState");
        int[] array = N0.i$b$a$a.a;
        int value = ((Enum) vpnPrepareState).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                return N0.i$b.NoCause;
            }
            case 2:
            {
                N0.i$b item = N0.i$b.FirmwareDoesNotSupportVpn;
                return item;
            }
            case 3:
            {
                N0.i$b item2 = N0.i$b.SystemVpnDialogDoesNotSupportByFirmware;
                return item2;
            }
            case 4:
            case 5:
            {
                N0.i$b item3 = N0.i$b.UserCanceledVpnProfileCreation;
                return item3;
            }
            case 6:
            {
                N0.i$b item4 = N0.i$b.VpnProfileNotCreatedByUnknownReason;
                return item4;
            }
        }
        m6.l item5 = new m6.l();
        throw item5;
    }
}
