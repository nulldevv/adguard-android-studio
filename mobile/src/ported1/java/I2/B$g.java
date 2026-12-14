package I2;

/** FirewallAppRulesViewModel.kt */
public final class B$g {
    public final boolean a;
    public final i2.j b;
    public final i2.j c;
    public final i2.j d;
    public final i2.j e;
    public final i2.j f;

    public B$g(boolean flag, i2.j iconForWifiInternetAccessState, i2.j iconForCellularInternetAccessState, i2.j iconForWifiInternetAccessWhenScreenTurnedOffState, i2.j iconForCellularInternetAccessWhenScreenTurnedOffState, i2.j iconForRoamingInternetState) {
        kotlin.jvm.internal.p.g((Object) iconForWifiInternetAccessState, "iconForWifiInternetAccessState");
        kotlin.jvm.internal.p.g((Object) iconForCellularInternetAccessState, "iconForCellularInternetAccessState");
        kotlin.jvm.internal.p.g((Object) iconForWifiInternetAccessWhenScreenTurnedOffState, "iconForWifiInternetAccessWhenScreenTurnedOffState");
        kotlin.jvm.internal.p.g((Object) iconForCellularInternetAccessWhenScreenTurnedOffState, "iconForCellularInternetAccessWhenScreenTurnedOffState");
        kotlin.jvm.internal.p.g((Object) iconForRoamingInternetState, "iconForRoamingInternetState");
        this.a = flag;
        this.b = iconForWifiInternetAccessState;
        this.c = iconForCellularInternetAccessState;
        this.d = iconForWifiInternetAccessWhenScreenTurnedOffState;
        this.e = iconForCellularInternetAccessWhenScreenTurnedOffState;
        this.f = iconForRoamingInternetState;
    }

    public final i2.j a() {
        return this.c;
    }

    public final i2.j b() {
        return this.e;
    }

    public final i2.j c() {
        return this.f;
    }

    public final i2.j d() {
        return this.b;
    }

    public final i2.j e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.B$g;
            if (flag) {
                I2.B$g item = (I2.B$g) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    i2.j item2 = this.b;
                    i2.j item3 = item.b;
                    if (item2 == item3) {
                        i2.j item4 = this.c;
                        i2.j item5 = item.c;
                        if (item4 == item5) {
                            i2.j item6 = this.d;
                            i2.j item7 = item.d;
                            if (item6 == item7) {
                                i2.j item8 = this.e;
                                i2.j item9 = item.e;
                                if (item8 == item9) {
                                    i2.j item10 = this.f;
                                    i2.j item11 = item.f;
                                    if (item10 == item11) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.a;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        i2.j item = this.b;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        i2.j item2 = this.c;
        int value6 = item2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        i2.j item3 = this.d;
        int value9 = item3.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        i2.j item4 = this.e;
        int value12 = item4.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        i2.j item5 = this.f;
        int value15 = item5.hashCode();
        return (value14 + value15);
    }

    public String toString() {
        boolean flag = this.a;
        i2.j item = this.b;
        i2.j item2 = this.c;
        i2.j item3 = this.d;
        i2.j item4 = this.e;
        i2.j item5 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FirewallAppSettings(trafficFilteringAllowed=");
        stringBuilder.append(flag);
        stringBuilder.append(", iconForWifiInternetAccessState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", iconForCellularInternetAccessState=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", iconForWifiInternetAccessWhenScreenTurnedOffState=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", iconForCellularInternetAccessWhenScreenTurnedOffState=");
        stringBuilder.append((Object) item4);
        stringBuilder.append(", iconForRoamingInternetState=");
        stringBuilder.append((Object) item5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
