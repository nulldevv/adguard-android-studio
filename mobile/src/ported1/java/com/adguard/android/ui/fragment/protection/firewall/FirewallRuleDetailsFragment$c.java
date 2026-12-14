package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$c {
    public final android.view.View a;
    public final com.skydoves.balloon.Balloon b;

    public FirewallRuleDetailsFragment$c(android.view.View anchor, com.skydoves.balloon.Balloon balloon) {
        kotlin.jvm.internal.p.g((Object) anchor, "anchor");
        kotlin.jvm.internal.p.g((Object) balloon, "balloon");
        this.a = anchor;
        this.b = balloon;
    }

    public final android.view.View a() {
        return this.a;
    }

    public final com.skydoves.balloon.Balloon b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c;
            if (flag) {
                com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c item = (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) object;
                android.view.View view = this.a;
                android.view.View view2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) view, (Object) view2);
                if (flag2) {
                    com.skydoves.balloon.Balloon balloon = this.b;
                    com.skydoves.balloon.Balloon balloon2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) balloon, (Object) balloon2);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.view.View view = this.a;
        int value = view.hashCode();
        int value2 = (value * 31);
        com.skydoves.balloon.Balloon balloon = this.b;
        int value3 = balloon.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        android.view.View view = this.a;
        com.skydoves.balloon.Balloon balloon = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BalloonBundle(anchor=");
        stringBuilder.append((Object) view);
        stringBuilder.append(", balloon=");
        stringBuilder.append((Object) balloon);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
