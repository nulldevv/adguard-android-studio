package I2;
import i2.j;
import X4.a;
import I2.E$c;
import I2.E$a;
import H.u;
import H.B;

/** FirewallRuleDetailsViewModel.kt */
public final class E$c$c extends E$c {
    public final String v;
    public final String w;
    public final E$a x;

    public E$c$c(String text, String text2, E$a item, boolean flag, u item2, int value, boolean flag2, boolean flag3, boolean flag4, boolean flag5, boolean flag6, boolean flag7, B item3, boolean flag8, boolean flag9, boolean flag10, boolean flag11, String text3, a item4, j item5, j item6, j item7, j item8, j item9) {
        super(value, flag, item2, flag2, flag3, flag4, flag5, flag6, flag7, item3, flag8, flag9, flag10, flag11, text3, item4, item5, item6, item7, item8, item9, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "packageName");
        kotlin.jvm.internal.p.g((Object) text2, "appName");
        kotlin.jvm.internal.p.g((Object) item3, "globalFirewallRule");
        kotlin.jvm.internal.p.g((Object) text3, "privacyUrl");
        kotlin.jvm.internal.p.g((Object) item4, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) item5, "iconForWifiInternetAccessState");
        kotlin.jvm.internal.p.g((Object) item6, "iconForCellularInternetAccessState");
        kotlin.jvm.internal.p.g((Object) item7, "iconForWifiInternetAccessWhenScreenTurnedOffState");
        kotlin.jvm.internal.p.g((Object) item8, "iconForCellularInternetAccessWhenScreenTurnedOffState");
        kotlin.jvm.internal.p.g((Object) item9, "iconForRoamingInternetState");
        this.v = text;
        this.w = text2;
        this.x = item;
    }

    public final E$a p() {
        return this.x;
    }

    public final String q() {
        return this.w;
    }

    public final String r() {
        return this.v;
    }
}
