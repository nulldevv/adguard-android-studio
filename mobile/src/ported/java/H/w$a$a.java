package H;

/** FirewallStrategies.kt */
public final class w$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public w$a$a(String text) {
        super(1);
        this.e = text;
    }

    public final H.w a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("networkType");
        if (text == null) {
            com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
            String text2 = this.e;
            int value = text2.hashCode();
            switch (value) {
                case -2099563904:
                {
                    boolean flag = text2.equals((Object) "blockedByAppRuleOnRoaming");
                    if (flag) {
                        H.m item = new H.m(networkType);
                        return item;
                    }
                    H.s item2 = new H.s(networkType);
                    return item2;
                }
                case -1833550843:
                {
                    boolean flag2 = text2.equals((Object) "blockedGloballyOnCellular");
                    if (flag2) {
                        H.p item3 = new H.p(networkType);
                        return item3;
                    }
                    H.s item4 = new H.s(networkType);
                    return item4;
                }
                case -1615466646:
                {
                    boolean flag3 = text2.equals((Object) "blockedByAppRuleOnCellularWhenScreenTurnedOff");
                    if (flag3) {
                        H.l item5 = new H.l(networkType);
                        return item5;
                    }
                    H.s item6 = new H.s(networkType);
                    return item6;
                }
                case -1572366544:
                {
                    boolean flag4 = text2.equals((Object) "blockedGloballyOnWifi");
                    if (flag4) {
                        H.s item7 = new H.s(networkType);
                        return item7;
                    }
                    H.s item8 = new H.s(networkType);
                    return item8;
                }
                case -1433552354:
                {
                    boolean flag5 = text2.equals((Object) "blockedGloballyOnRoaming");
                    if (flag5) {
                        H.r item9 = new H.r(networkType);
                        return item9;
                    }
                    H.s item10 = new H.s(networkType);
                    return item10;
                }
                case -1005072413:
                {
                    boolean flag6 = text2.equals((Object) "blockedByAppRuleOnCellular");
                    if (flag6) {
                        H.k item11 = new H.k(networkType);
                        return item11;
                    }
                    H.s item12 = new H.s(networkType);
                    return item12;
                }
                case -696761603:
                {
                    boolean flag7 = text2.equals((Object) "blockedGloballyOnWifiWhenScreenTurnedOff");
                    if (flag7) {
                        H.t item13 = new H.t(networkType);
                        return item13;
                    }
                    H.s item14 = new H.s(networkType);
                    return item14;
                }
                case -170084513:
                {
                    boolean flag8 = text2.equals((Object) "blockedByAppRuleOnWifiWhenScreenTurnedOff");
                    if (flag8) {
                        H.o item15 = new H.o(networkType);
                        return item15;
                    }
                    H.s item16 = new H.s(networkType);
                    return item16;
                }
                case 534366734:
                {
                    boolean flag9 = text2.equals((Object) "blockedByAppRuleOnWifi");
                    if (flag9) {
                        H.n item17 = new H.n(networkType);
                        return item17;
                    }
                    H.s item18 = new H.s(networkType);
                    return item18;
                }
                case 1783004168:
                {
                    boolean flag10 = text2.equals((Object) "blockedGloballyOnCellularWhenScreenTurnedOff");
                    if (flag10) {
                        H.q item19 = new H.q(networkType);
                        return item19;
                    }
                    H.s item20 = new H.s(networkType);
                    return item20;
                }
            }
            H.s item21 = new H.s(networkType);
            return item21;
        }
        H.w$a item22 = H.w.k;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
        Enum item23 = H.w$a.b(item22, text, (Enum) networkType2);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType3 = (com.adguard.mobile.multikit.common.management.connectivity.NetworkType) item23;
        if (networkType3 != null) {
            String text3 = this.e;
            int value2 = text3.hashCode();
            switch (value2) {
                case -2099563904:
                {
                    boolean flag11 = text3.equals((Object) "blockedByAppRuleOnRoaming");
                    if (flag11) {
                        H.m item24 = new H.m(networkType3);
                        return item24;
                    }
                    H.s item25 = new H.s(networkType3);
                    return item25;
                }
                case -1833550843:
                {
                    boolean flag12 = text3.equals((Object) "blockedGloballyOnCellular");
                    if (flag12) {
                        H.p item26 = new H.p(networkType3);
                        return item26;
                    }
                    H.s item27 = new H.s(networkType3);
                    return item27;
                }
                case -1615466646:
                {
                    boolean flag13 = text3.equals((Object) "blockedByAppRuleOnCellularWhenScreenTurnedOff");
                    if (flag13) {
                        H.l item28 = new H.l(networkType3);
                        return item28;
                    }
                    H.s item29 = new H.s(networkType3);
                    return item29;
                }
                case -1572366544:
                {
                    boolean flag14 = text3.equals((Object) "blockedGloballyOnWifi");
                    if (flag14) {
                        H.s item30 = new H.s(networkType3);
                        return item30;
                    }
                    H.s item31 = new H.s(networkType3);
                    return item31;
                }
                case -1433552354:
                {
                    boolean flag15 = text3.equals((Object) "blockedGloballyOnRoaming");
                    if (flag15) {
                        H.r item32 = new H.r(networkType3);
                        return item32;
                    }
                    H.s item33 = new H.s(networkType3);
                    return item33;
                }
                case -1005072413:
                {
                    boolean flag16 = text3.equals((Object) "blockedByAppRuleOnCellular");
                    if (flag16) {
                        H.k item34 = new H.k(networkType3);
                        return item34;
                    }
                    H.s item35 = new H.s(networkType3);
                    return item35;
                }
                case -696761603:
                {
                    boolean flag17 = text3.equals((Object) "blockedGloballyOnWifiWhenScreenTurnedOff");
                    if (flag17) {
                        H.t item36 = new H.t(networkType3);
                        return item36;
                    }
                    H.s item37 = new H.s(networkType3);
                    return item37;
                }
                case -170084513:
                {
                    boolean flag18 = text3.equals((Object) "blockedByAppRuleOnWifiWhenScreenTurnedOff");
                    if (flag18) {
                        H.o item38 = new H.o(networkType3);
                        return item38;
                    }
                    H.s item39 = new H.s(networkType3);
                    return item39;
                }
                case 534366734:
                {
                    boolean flag19 = text3.equals((Object) "blockedByAppRuleOnWifi");
                    if (flag19) {
                        H.n item40 = new H.n(networkType3);
                        return item40;
                    }
                    H.s item41 = new H.s(networkType3);
                    return item41;
                }
                case 1783004168:
                {
                    boolean flag20 = text3.equals((Object) "blockedGloballyOnCellularWhenScreenTurnedOff");
                    if (flag20) {
                        H.q item42 = new H.q(networkType3);
                        return item42;
                    }
                    H.s item43 = new H.s(networkType3);
                    return item43;
                }
            }
            H.s item44 = new H.s(networkType3);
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
                    H.m item45 = new H.m(networkType4);
                    return item45;
                }
                H.s item46 = new H.s(networkType4);
                return item46;
            }
            case -1833550843:
            {
                boolean flag22 = text4.equals((Object) "blockedGloballyOnCellular");
                if (flag22) {
                    H.p item47 = new H.p(networkType4);
                    return item47;
                }
                H.s item48 = new H.s(networkType4);
                return item48;
            }
            case -1615466646:
            {
                boolean flag23 = text4.equals((Object) "blockedByAppRuleOnCellularWhenScreenTurnedOff");
                if (flag23) {
                    H.l item49 = new H.l(networkType4);
                    return item49;
                }
                H.s item50 = new H.s(networkType4);
                return item50;
            }
            case -1572366544:
            {
                boolean flag24 = text4.equals((Object) "blockedGloballyOnWifi");
                if (flag24) {
                    H.s item51 = new H.s(networkType4);
                    return item51;
                }
                H.s item52 = new H.s(networkType4);
                return item52;
            }
            case -1433552354:
            {
                boolean flag25 = text4.equals((Object) "blockedGloballyOnRoaming");
                if (flag25) {
                    H.r item53 = new H.r(networkType4);
                    return item53;
                }
                H.s item54 = new H.s(networkType4);
                return item54;
            }
            case -1005072413:
            {
                boolean flag26 = text4.equals((Object) "blockedByAppRuleOnCellular");
                if (flag26) {
                    H.k item55 = new H.k(networkType4);
                    return item55;
                }
                H.s item56 = new H.s(networkType4);
                return item56;
            }
            case -696761603:
            {
                boolean flag27 = text4.equals((Object) "blockedGloballyOnWifiWhenScreenTurnedOff");
                if (flag27) {
                    H.t item57 = new H.t(networkType4);
                    return item57;
                }
                H.s item58 = new H.s(networkType4);
                return item58;
            }
            case -170084513:
            {
                boolean flag28 = text4.equals((Object) "blockedByAppRuleOnWifiWhenScreenTurnedOff");
                if (flag28) {
                    H.o item59 = new H.o(networkType4);
                    return item59;
                }
                H.s item60 = new H.s(networkType4);
                return item60;
            }
            case 534366734:
            {
                boolean flag29 = text4.equals((Object) "blockedByAppRuleOnWifi");
                if (flag29) {
                    H.n item61 = new H.n(networkType4);
                    return item61;
                }
                H.s item62 = new H.s(networkType4);
                return item62;
            }
            case 1783004168:
            {
                boolean flag30 = text4.equals((Object) "blockedGloballyOnCellularWhenScreenTurnedOff");
                if (flag30) {
                    H.q item63 = new H.q(networkType4);
                    return item63;
                }
                H.s item64 = new H.s(networkType4);
                return item64;
            }
        }
        H.s item65 = new H.s(networkType4);
        return item65;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        H.w item2 = this.a(item);
        return item2;
    }
}
