package F;

/** FirewallStrategies.kt */
public final class w$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public w$a$a(String text) {
        super(1);
        this.e = text;
    }

    public final F.w a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("networkType");
        if (text == null) {
            com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
            String text2 = this.e;
            int value = text2.hashCode();
            switch (value) {
                case -2099563904:
                {
                    boolean flag = text2.equals((Object) "blockedByAppRuleOnRoaming");
                    if (flag) {
                        F.m item = new F.m(networkType);
                        return item;
                    }
                    F.s item2 = new F.s(networkType);
                    return item2;
                }
                case -1833550843:
                {
                    boolean flag2 = text2.equals((Object) "blockedGloballyOnCellular");
                    if (flag2) {
                        F.p item3 = new F.p(networkType);
                        return item3;
                    }
                    F.s item4 = new F.s(networkType);
                    return item4;
                }
                case -1615466646:
                {
                    boolean flag3 = text2.equals((Object) "blockedByAppRuleOnCellularWhenScreenTurnedOff");
                    if (flag3) {
                        F.l item5 = new F.l(networkType);
                        return item5;
                    }
                    F.s item6 = new F.s(networkType);
                    return item6;
                }
                case -1572366544:
                {
                    boolean flag4 = text2.equals((Object) "blockedGloballyOnWifi");
                    if (flag4) {
                        F.s item7 = new F.s(networkType);
                        return item7;
                    }
                    F.s item8 = new F.s(networkType);
                    return item8;
                }
                case -1433552354:
                {
                    boolean flag5 = text2.equals((Object) "blockedGloballyOnRoaming");
                    if (flag5) {
                        F.r item9 = new F.r(networkType);
                        return item9;
                    }
                    F.s item10 = new F.s(networkType);
                    return item10;
                }
                case -1005072413:
                {
                    boolean flag6 = text2.equals((Object) "blockedByAppRuleOnCellular");
                    if (flag6) {
                        F.k item11 = new F.k(networkType);
                        return item11;
                    }
                    F.s item12 = new F.s(networkType);
                    return item12;
                }
                case -696761603:
                {
                    boolean flag7 = text2.equals((Object) "blockedGloballyOnWifiWhenScreenTurnedOff");
                    if (flag7) {
                        F.t item13 = new F.t(networkType);
                        return item13;
                    }
                    F.s item14 = new F.s(networkType);
                    return item14;
                }
                case -170084513:
                {
                    boolean flag8 = text2.equals((Object) "blockedByAppRuleOnWifiWhenScreenTurnedOff");
                    if (flag8) {
                        F.o item15 = new F.o(networkType);
                        return item15;
                    }
                    F.s item16 = new F.s(networkType);
                    return item16;
                }
                case 534366734:
                {
                    boolean flag9 = text2.equals((Object) "blockedByAppRuleOnWifi");
                    if (flag9) {
                        F.n item17 = new F.n(networkType);
                        return item17;
                    }
                    F.s item18 = new F.s(networkType);
                    return item18;
                }
                case 1783004168:
                {
                    boolean flag10 = text2.equals((Object) "blockedGloballyOnCellularWhenScreenTurnedOff");
                    if (flag10) {
                        F.q item19 = new F.q(networkType);
                        return item19;
                    }
                    F.s item20 = new F.s(networkType);
                    return item20;
                }
            }
            F.s item21 = new F.s(networkType);
            return item21;
        }
        F.w$a item22 = F.w.k;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
        Enum item23 = F.w$a.b(item22, text, (Enum) networkType2);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType3 = (com.adguard.mobile.multikit.common.management.connectivity.NetworkType) item23;
        if (networkType3 != null) {
            String text3 = this.e;
            int value2 = text3.hashCode();
            switch (value2) {
                case -2099563904:
                {
                    boolean flag11 = text3.equals((Object) "blockedByAppRuleOnRoaming");
                    if (flag11) {
                        F.m item24 = new F.m(networkType3);
                        return item24;
                    }
                    F.s item25 = new F.s(networkType3);
                    return item25;
                }
                case -1833550843:
                {
                    boolean flag12 = text3.equals((Object) "blockedGloballyOnCellular");
                    if (flag12) {
                        F.p item26 = new F.p(networkType3);
                        return item26;
                    }
                    F.s item27 = new F.s(networkType3);
                    return item27;
                }
                case -1615466646:
                {
                    boolean flag13 = text3.equals((Object) "blockedByAppRuleOnCellularWhenScreenTurnedOff");
                    if (flag13) {
                        F.l item28 = new F.l(networkType3);
                        return item28;
                    }
                    F.s item29 = new F.s(networkType3);
                    return item29;
                }
                case -1572366544:
                {
                    boolean flag14 = text3.equals((Object) "blockedGloballyOnWifi");
                    if (flag14) {
                        F.s item30 = new F.s(networkType3);
                        return item30;
                    }
                    F.s item31 = new F.s(networkType3);
                    return item31;
                }
                case -1433552354:
                {
                    boolean flag15 = text3.equals((Object) "blockedGloballyOnRoaming");
                    if (flag15) {
                        F.r item32 = new F.r(networkType3);
                        return item32;
                    }
                    F.s item33 = new F.s(networkType3);
                    return item33;
                }
                case -1005072413:
                {
                    boolean flag16 = text3.equals((Object) "blockedByAppRuleOnCellular");
                    if (flag16) {
                        F.k item34 = new F.k(networkType3);
                        return item34;
                    }
                    F.s item35 = new F.s(networkType3);
                    return item35;
                }
                case -696761603:
                {
                    boolean flag17 = text3.equals((Object) "blockedGloballyOnWifiWhenScreenTurnedOff");
                    if (flag17) {
                        F.t item36 = new F.t(networkType3);
                        return item36;
                    }
                    F.s item37 = new F.s(networkType3);
                    return item37;
                }
                case -170084513:
                {
                    boolean flag18 = text3.equals((Object) "blockedByAppRuleOnWifiWhenScreenTurnedOff");
                    if (flag18) {
                        F.o item38 = new F.o(networkType3);
                        return item38;
                    }
                    F.s item39 = new F.s(networkType3);
                    return item39;
                }
                case 534366734:
                {
                    boolean flag19 = text3.equals((Object) "blockedByAppRuleOnWifi");
                    if (flag19) {
                        F.n item40 = new F.n(networkType3);
                        return item40;
                    }
                    F.s item41 = new F.s(networkType3);
                    return item41;
                }
                case 1783004168:
                {
                    boolean flag20 = text3.equals((Object) "blockedGloballyOnCellularWhenScreenTurnedOff");
                    if (flag20) {
                        F.q item42 = new F.q(networkType3);
                        return item42;
                    }
                    F.s item43 = new F.s(networkType3);
                    return item43;
                }
            }
            F.s item44 = new F.s(networkType3);
            return item44;
        }
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType4 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
        String text4 = this.e;
        int value3 = text4.hashCode();
        switch (value3) {
            case -2099563904:
            {
                boolean flag21 = text4.equals((Object) "blockedByAppRuleOnRoaming");
                if (flag21) {
                    F.m item45 = new F.m(networkType4);
                    return item45;
                }
                F.s item46 = new F.s(networkType4);
                return item46;
            }
            case -1833550843:
            {
                boolean flag22 = text4.equals((Object) "blockedGloballyOnCellular");
                if (flag22) {
                    F.p item47 = new F.p(networkType4);
                    return item47;
                }
                F.s item48 = new F.s(networkType4);
                return item48;
            }
            case -1615466646:
            {
                boolean flag23 = text4.equals((Object) "blockedByAppRuleOnCellularWhenScreenTurnedOff");
                if (flag23) {
                    F.l item49 = new F.l(networkType4);
                    return item49;
                }
                F.s item50 = new F.s(networkType4);
                return item50;
            }
            case -1572366544:
            {
                boolean flag24 = text4.equals((Object) "blockedGloballyOnWifi");
                if (flag24) {
                    F.s item51 = new F.s(networkType4);
                    return item51;
                }
                F.s item52 = new F.s(networkType4);
                return item52;
            }
            case -1433552354:
            {
                boolean flag25 = text4.equals((Object) "blockedGloballyOnRoaming");
                if (flag25) {
                    F.r item53 = new F.r(networkType4);
                    return item53;
                }
                F.s item54 = new F.s(networkType4);
                return item54;
            }
            case -1005072413:
            {
                boolean flag26 = text4.equals((Object) "blockedByAppRuleOnCellular");
                if (flag26) {
                    F.k item55 = new F.k(networkType4);
                    return item55;
                }
                F.s item56 = new F.s(networkType4);
                return item56;
            }
            case -696761603:
            {
                boolean flag27 = text4.equals((Object) "blockedGloballyOnWifiWhenScreenTurnedOff");
                if (flag27) {
                    F.t item57 = new F.t(networkType4);
                    return item57;
                }
                F.s item58 = new F.s(networkType4);
                return item58;
            }
            case -170084513:
            {
                boolean flag28 = text4.equals((Object) "blockedByAppRuleOnWifiWhenScreenTurnedOff");
                if (flag28) {
                    F.o item59 = new F.o(networkType4);
                    return item59;
                }
                F.s item60 = new F.s(networkType4);
                return item60;
            }
            case 534366734:
            {
                boolean flag29 = text4.equals((Object) "blockedByAppRuleOnWifi");
                if (flag29) {
                    F.n item61 = new F.n(networkType4);
                    return item61;
                }
                F.s item62 = new F.s(networkType4);
                return item62;
            }
            case 1783004168:
            {
                boolean flag30 = text4.equals((Object) "blockedGloballyOnCellularWhenScreenTurnedOff");
                if (flag30) {
                    F.q item63 = new F.q(networkType4);
                    return item63;
                }
                F.s item64 = new F.s(networkType4);
                return item64;
            }
        }
        F.s item65 = new F.s(networkType4);
        return item65;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        F.w item2 = this.a(item);
        return item2;
    }
}
