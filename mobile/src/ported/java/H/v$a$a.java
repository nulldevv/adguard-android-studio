package H;

/** FirewallStrategies.kt */
public final class v$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public v$a$a(String text) {
        super(1);
        this.e = text;
    }

    public final H.v a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("networkType");
        if (text == null) {
            com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
            String text2 = this.e;
            int value = text2.hashCode();
            switch (value) {
                case -1917023774:
                {
                    boolean flag = text2.equals((Object) "allowedGloballyOnRoaming");
                    if (flag) {
                        H.h item = new H.h(networkType);
                        return item;
                    }
                    H.i item2 = new H.i(networkType);
                    return item2;
                }
                case -1764639065:
                {
                    boolean flag2 = text2.equals((Object) "allowedByAppRuleOnCellular");
                    if (flag2) {
                        H.a item3 = new H.a(networkType);
                        return item3;
                    }
                    H.i item4 = new H.i(networkType);
                    return item4;
                }
                case -1119765806:
                {
                    boolean flag3 = text2.equals((Object) "allowedByAppRuleOnWifi");
                    if (flag3) {
                        H.d item5 = new H.d(networkType);
                        return item5;
                    }
                    H.i item6 = new H.i(networkType);
                    return item6;
                }
                case 92691260:
                {
                    boolean flag4 = text2.equals((Object) "allowedByAppRuleOnRoaming");
                    if (flag4) {
                        H.c item7 = new H.c(networkType);
                        return item7;
                    }
                    H.i item8 = new H.i(networkType);
                    return item8;
                }
                case 281945613:
                {
                    boolean flag5 = text2.equals((Object) "allowedByAppRuleOnWifiWhenScreenIsOff");
                    if (flag5) {
                        H.e item9 = new H.e(networkType);
                        return item9;
                    }
                    H.i item10 = new H.i(networkType);
                    return item10;
                }
                case 358704321:
                {
                    boolean flag6 = text2.equals((Object) "allowedGloballyOnCellular");
                    if (flag6) {
                        H.f item11 = new H.f(networkType);
                        return item11;
                    }
                    H.i item12 = new H.i(networkType);
                    return item12;
                }
                case 729578988:
                {
                    boolean flag7 = text2.equals((Object) "allowedGloballyOnWifi");
                    if (flag7) {
                        H.i item13 = new H.i(networkType);
                        return item13;
                    }
                    H.i item14 = new H.i(networkType);
                    return item14;
                }
                case 740658099:
                {
                    boolean flag8 = text2.equals((Object) "allowedGloballyOnWifiWhenScreenIsOff");
                    if (flag8) {
                        H.j item15 = new H.j(networkType);
                        return item15;
                    }
                    H.i item16 = new H.i(networkType);
                    return item16;
                }
                case 1228234136:
                {
                    boolean flag9 = text2.equals((Object) "allowedByAppRuleOnCellularWhenScreenIsOff");
                    if (flag9) {
                        H.b item17 = new H.b(networkType);
                        return item17;
                    }
                    H.i item18 = new H.i(networkType);
                    return item18;
                }
                case 2037743678:
                {
                    boolean flag10 = text2.equals((Object) "allowedGloballyOnCellularWhenScreenIsOff");
                    if (flag10) {
                        H.g item19 = new H.g(networkType);
                        return item19;
                    }
                    H.i item20 = new H.i(networkType);
                    return item20;
                }
            }
            H.i item21 = new H.i(networkType);
            return item21;
        }
        H.v$a item22 = H.v.j;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
        Enum item23 = H.v$a.b(item22, text, (Enum) networkType2);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType3 = (com.adguard.mobile.multikit.common.management.connectivity.NetworkType) item23;
        if (networkType3 != null) {
            String text3 = this.e;
            int value2 = text3.hashCode();
            switch (value2) {
                case -1917023774:
                {
                    boolean flag11 = text3.equals((Object) "allowedGloballyOnRoaming");
                    if (flag11) {
                        H.h item24 = new H.h(networkType3);
                        return item24;
                    }
                    H.i item25 = new H.i(networkType3);
                    return item25;
                }
                case -1764639065:
                {
                    boolean flag12 = text3.equals((Object) "allowedByAppRuleOnCellular");
                    if (flag12) {
                        H.a item26 = new H.a(networkType3);
                        return item26;
                    }
                    H.i item27 = new H.i(networkType3);
                    return item27;
                }
                case -1119765806:
                {
                    boolean flag13 = text3.equals((Object) "allowedByAppRuleOnWifi");
                    if (flag13) {
                        H.d item28 = new H.d(networkType3);
                        return item28;
                    }
                    H.i item29 = new H.i(networkType3);
                    return item29;
                }
                case 92691260:
                {
                    boolean flag14 = text3.equals((Object) "allowedByAppRuleOnRoaming");
                    if (flag14) {
                        H.c item30 = new H.c(networkType3);
                        return item30;
                    }
                    H.i item31 = new H.i(networkType3);
                    return item31;
                }
                case 281945613:
                {
                    boolean flag15 = text3.equals((Object) "allowedByAppRuleOnWifiWhenScreenIsOff");
                    if (flag15) {
                        H.e item32 = new H.e(networkType3);
                        return item32;
                    }
                    H.i item33 = new H.i(networkType3);
                    return item33;
                }
                case 358704321:
                {
                    boolean flag16 = text3.equals((Object) "allowedGloballyOnCellular");
                    if (flag16) {
                        H.f item34 = new H.f(networkType3);
                        return item34;
                    }
                    H.i item35 = new H.i(networkType3);
                    return item35;
                }
                case 729578988:
                {
                    boolean flag17 = text3.equals((Object) "allowedGloballyOnWifi");
                    if (flag17) {
                        H.i item36 = new H.i(networkType3);
                        return item36;
                    }
                    H.i item37 = new H.i(networkType3);
                    return item37;
                }
                case 740658099:
                {
                    boolean flag18 = text3.equals((Object) "allowedGloballyOnWifiWhenScreenIsOff");
                    if (flag18) {
                        H.j item38 = new H.j(networkType3);
                        return item38;
                    }
                    H.i item39 = new H.i(networkType3);
                    return item39;
                }
                case 1228234136:
                {
                    boolean flag19 = text3.equals((Object) "allowedByAppRuleOnCellularWhenScreenIsOff");
                    if (flag19) {
                        H.b item40 = new H.b(networkType3);
                        return item40;
                    }
                    H.i item41 = new H.i(networkType3);
                    return item41;
                }
                case 2037743678:
                {
                    boolean flag20 = text3.equals((Object) "allowedGloballyOnCellularWhenScreenIsOff");
                    if (flag20) {
                        H.g item42 = new H.g(networkType3);
                        return item42;
                    }
                    H.i item43 = new H.i(networkType3);
                    return item43;
                }
            }
            H.i item44 = new H.i(networkType3);
            return item44;
        }
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType4 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
        String text4 = this.e;
        int value3 = text4.hashCode();
        switch (value3) {
            case -1917023774:
            {
                boolean flag21 = text4.equals((Object) "allowedGloballyOnRoaming");
                if (flag21) {
                    H.h item45 = new H.h(networkType4);
                    return item45;
                }
                H.i item46 = new H.i(networkType4);
                return item46;
            }
            case -1764639065:
            {
                boolean flag22 = text4.equals((Object) "allowedByAppRuleOnCellular");
                if (flag22) {
                    H.a item47 = new H.a(networkType4);
                    return item47;
                }
                H.i item48 = new H.i(networkType4);
                return item48;
            }
            case -1119765806:
            {
                boolean flag23 = text4.equals((Object) "allowedByAppRuleOnWifi");
                if (flag23) {
                    H.d item49 = new H.d(networkType4);
                    return item49;
                }
                H.i item50 = new H.i(networkType4);
                return item50;
            }
            case 92691260:
            {
                boolean flag24 = text4.equals((Object) "allowedByAppRuleOnRoaming");
                if (flag24) {
                    H.c item51 = new H.c(networkType4);
                    return item51;
                }
                H.i item52 = new H.i(networkType4);
                return item52;
            }
            case 281945613:
            {
                boolean flag25 = text4.equals((Object) "allowedByAppRuleOnWifiWhenScreenIsOff");
                if (flag25) {
                    H.e item53 = new H.e(networkType4);
                    return item53;
                }
                H.i item54 = new H.i(networkType4);
                return item54;
            }
            case 358704321:
            {
                boolean flag26 = text4.equals((Object) "allowedGloballyOnCellular");
                if (flag26) {
                    H.f item55 = new H.f(networkType4);
                    return item55;
                }
                H.i item56 = new H.i(networkType4);
                return item56;
            }
            case 729578988:
            {
                boolean flag27 = text4.equals((Object) "allowedGloballyOnWifi");
                if (flag27) {
                    H.i item57 = new H.i(networkType4);
                    return item57;
                }
                H.i item58 = new H.i(networkType4);
                return item58;
            }
            case 740658099:
            {
                boolean flag28 = text4.equals((Object) "allowedGloballyOnWifiWhenScreenIsOff");
                if (flag28) {
                    H.j item59 = new H.j(networkType4);
                    return item59;
                }
                H.i item60 = new H.i(networkType4);
                return item60;
            }
            case 1228234136:
            {
                boolean flag29 = text4.equals((Object) "allowedByAppRuleOnCellularWhenScreenIsOff");
                if (flag29) {
                    H.b item61 = new H.b(networkType4);
                    return item61;
                }
                H.i item62 = new H.i(networkType4);
                return item62;
            }
            case 2037743678:
            {
                boolean flag30 = text4.equals((Object) "allowedGloballyOnCellularWhenScreenIsOff");
                if (flag30) {
                    H.g item63 = new H.g(networkType4);
                    return item63;
                }
                H.i item64 = new H.i(networkType4);
                return item64;
            }
        }
        H.i item65 = new H.i(networkType4);
        return item65;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        H.v item2 = this.a(item);
        return item2;
    }
}
