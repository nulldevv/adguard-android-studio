package I2;
import i2.j;
import X4.a;
import I2.E$c;
import H.u;
import H.B;

/** FirewallRuleDetailsViewModel.kt */
public final class E$c$a extends E$c {
    public final java.util.List v;
    public final java.util.List w;

    public E$c$a(java.util.List list, java.util.List list2, boolean flag, u item, int value, boolean flag2, boolean flag3, boolean flag4, boolean flag5, boolean flag6, boolean flag7, B item2, boolean flag8, boolean flag9, boolean flag10, boolean flag11, String text, a item3, j item4, j item5, j item6, j item7, j item8) {
        super(value, flag, item, flag2, flag3, flag4, flag5, flag6, flag7, item2, flag8, flag9, flag10, flag11, text, item3, item4, item5, item6, item7, item8, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) list, "appNames");
        kotlin.jvm.internal.p.g((Object) item2, "globalFirewallRule");
        kotlin.jvm.internal.p.g((Object) text, "privacyUrl");
        kotlin.jvm.internal.p.g((Object) item3, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) item4, "iconForWifiInternetAccessState");
        kotlin.jvm.internal.p.g((Object) item5, "iconForCellularInternetAccessState");
        kotlin.jvm.internal.p.g((Object) item6, "iconForWifiInternetAccessWhenScreenTurnedOffState");
        kotlin.jvm.internal.p.g((Object) item7, "iconForCellularInternetAccessWhenScreenTurnedOffState");
        kotlin.jvm.internal.p.g((Object) item8, "iconForRoamingInternetState");
        this.v = list;
        this.w = list2;
    }

    public final java.util.List p() {
        return this.w;
    }

    public final java.util.List q() {
        return this.v;
    }
}
