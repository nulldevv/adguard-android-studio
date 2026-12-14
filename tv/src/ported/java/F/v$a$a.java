package F;

/** FirewallStrategies.kt */
public final class v$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public v$a$a(String text) {
        super(1);
        this.e = text;
    }

    public final F.v a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("networkType");
        if (text == null) {
            com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
            String text2 = this.e;
            int value = text2.hashCode();
            switch (value) {
                case -1917023774:
                {
                    boolean flag = text2.equals((Object) "allowedGloballyOnRoaming");
                    if (flag) {
                        F.h item = new F.h(networkType);
                        return item;
                    }
                    F.i item2 = new F.i(networkType);
                    return item2;
                }
                case -1764639065:
                {
                    boolean flag2 = text2.equals((Object) "allowedByAppRuleOnCellular");
                    if (flag2) {
                        F.a item3 = new F.a(networkType);
                        return item3;
                    }
                    F.i item4 = new F.i(networkType);
                    return item4;
                }
                case -1119765806:
                {
                    boolean flag3 = text2.equals((Object) "allowedByAppRuleOnWifi");
                    if (flag3) {
                        F.d item5 = new F.d(networkType);
                        return item5;
                    }
                    F.i item6 = new F.i(networkType);
                    return item6;
                }
                case 92691260:
                {
                    boolean flag4 = text2.equals((Object) "allowedByAppRuleOnRoaming");
                    if (flag4) {
                        F.c item7 = new F.c(networkType);
                        return item7;
                    }
                    F.i item8 = new F.i(networkType);
                    return item8;
                }
                case 281945613:
                {
                    boolean flag5 = text2.equals((Object) "allowedByAppRuleOnWifiWhenScreenIsOff");
                    if (flag5) {
                        F.e item9 = new F.e(networkType);
                        return item9;
                    }
                    F.i item10 = new F.i(networkType);
                    return item10;
                }
                case 358704321:
                {
                    boolean flag6 = text2.equals((Object) "allowedGloballyOnCellular");
                    if (flag6) {
                        F.f item11 = new F.f(networkType);
                        return item11;
                    }
                    F.i item12 = new F.i(networkType);
                    return item12;
                }
                case 729578988:
                {
                    boolean flag7 = text2.equals((Object) "allowedGloballyOnWifi");
                    if (flag7) {
                        F.i item13 = new F.i(networkType);
                        return item13;
                    }
                    F.i item14 = new F.i(networkType);
                    return item14;
                }
                case 740658099:
                {
                    boolean flag8 = text2.equals((Object) "allowedGloballyOnWifiWhenScreenIsOff");
                    if (flag8) {
                        F.j item15 = new F.j(networkType);
                        return item15;
                    }
                    F.i item16 = new F.i(networkType);
                    return item16;
                }
                case 1228234136:
                {
                    boolean flag9 = text2.equals((Object) "allowedByAppRuleOnCellularWhenScreenIsOff");
                    if (flag9) {
                        F.b item17 = new F.b(networkType);
                        return item17;
                    }
                    F.i item18 = new F.i(networkType);
                    return item18;
                }
                case 2037743678:
                {
                    boolean flag10 = text2.equals((Object) "allowedGloballyOnCellularWhenScreenIsOff");
                    if (flag10) {
                        F.g item19 = new F.g(networkType);
                        return item19;
                    }
                    F.i item20 = new F.i(networkType);
                    return item20;
                }
            }
            F.i item21 = new F.i(networkType);
            return item21;
        }
        F.v$a item22 = F.v.j;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
        Enum item23 = F.v$a.b(item22, text, (Enum) networkType2);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType3 = (com.adguard.mobile.multikit.common.management.connectivity.NetworkType) item23;
        if (networkType3 != null) {
            String text3 = this.e;
            int value2 = text3.hashCode();
            switch (value2) {
                case -1917023774:
                {
                    boolean flag11 = text3.equals((Object) "allowedGloballyOnRoaming");
                    if (flag11) {
                        F.h item24 = new F.h(networkType3);
                        return item24;
                    }
                    F.i item25 = new F.i(networkType3);
                    return item25;
                }
                case -1764639065:
                {
                    boolean flag12 = text3.equals((Object) "allowedByAppRuleOnCellular");
                    if (flag12) {
                        F.a item26 = new F.a(networkType3);
                        return item26;
                    }
                    F.i item27 = new F.i(networkType3);
                    return item27;
                }
                case -1119765806:
                {
                    boolean flag13 = text3.equals((Object) "allowedByAppRuleOnWifi");
                    if (flag13) {
                        F.d item28 = new F.d(networkType3);
                        return item28;
                    }
                    F.i item29 = new F.i(networkType3);
                    return item29;
                }
                case 92691260:
                {
                    boolean flag14 = text3.equals((Object) "allowedByAppRuleOnRoaming");
                    if (flag14) {
                        F.c item30 = new F.c(networkType3);
                        return item30;
                    }
                    F.i item31 = new F.i(networkType3);
                    return item31;
                }
                case 281945613:
                {
                    boolean flag15 = text3.equals((Object) "allowedByAppRuleOnWifiWhenScreenIsOff");
                    if (flag15) {
                        F.e item32 = new F.e(networkType3);
                        return item32;
                    }
                    F.i item33 = new F.i(networkType3);
                    return item33;
                }
                case 358704321:
                {
                    boolean flag16 = text3.equals((Object) "allowedGloballyOnCellular");
                    if (flag16) {
                        F.f item34 = new F.f(networkType3);
                        return item34;
                    }
                    F.i item35 = new F.i(networkType3);
                    return item35;
                }
                case 729578988:
                {
                    boolean flag17 = text3.equals((Object) "allowedGloballyOnWifi");
                    if (flag17) {
                        F.i item36 = new F.i(networkType3);
                        return item36;
                    }
                    F.i item37 = new F.i(networkType3);
                    return item37;
                }
                case 740658099:
                {
                    boolean flag18 = text3.equals((Object) "allowedGloballyOnWifiWhenScreenIsOff");
                    if (flag18) {
                        F.j item38 = new F.j(networkType3);
                        return item38;
                    }
                    F.i item39 = new F.i(networkType3);
                    return item39;
                }
                case 1228234136:
                {
                    boolean flag19 = text3.equals((Object) "allowedByAppRuleOnCellularWhenScreenIsOff");
                    if (flag19) {
                        F.b item40 = new F.b(networkType3);
                        return item40;
                    }
                    F.i item41 = new F.i(networkType3);
                    return item41;
                }
                case 2037743678:
                {
                    boolean flag20 = text3.equals((Object) "allowedGloballyOnCellularWhenScreenIsOff");
                    if (flag20) {
                        F.g item42 = new F.g(networkType3);
                        return item42;
                    }
                    F.i item43 = new F.i(networkType3);
                    return item43;
                }
            }
            F.i item44 = new F.i(networkType3);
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
                    F.h item45 = new F.h(networkType4);
                    return item45;
                }
                F.i item46 = new F.i(networkType4);
                return item46;
            }
            case -1764639065:
            {
                boolean flag22 = text4.equals((Object) "allowedByAppRuleOnCellular");
                if (flag22) {
                    F.a item47 = new F.a(networkType4);
                    return item47;
                }
                F.i item48 = new F.i(networkType4);
                return item48;
            }
            case -1119765806:
            {
                boolean flag23 = text4.equals((Object) "allowedByAppRuleOnWifi");
                if (flag23) {
                    F.d item49 = new F.d(networkType4);
                    return item49;
                }
                F.i item50 = new F.i(networkType4);
                return item50;
            }
            case 92691260:
            {
                boolean flag24 = text4.equals((Object) "allowedByAppRuleOnRoaming");
                if (flag24) {
                    F.c item51 = new F.c(networkType4);
                    return item51;
                }
                F.i item52 = new F.i(networkType4);
                return item52;
            }
            case 281945613:
            {
                boolean flag25 = text4.equals((Object) "allowedByAppRuleOnWifiWhenScreenIsOff");
                if (flag25) {
                    F.e item53 = new F.e(networkType4);
                    return item53;
                }
                F.i item54 = new F.i(networkType4);
                return item54;
            }
            case 358704321:
            {
                boolean flag26 = text4.equals((Object) "allowedGloballyOnCellular");
                if (flag26) {
                    F.f item55 = new F.f(networkType4);
                    return item55;
                }
                F.i item56 = new F.i(networkType4);
                return item56;
            }
            case 729578988:
            {
                boolean flag27 = text4.equals((Object) "allowedGloballyOnWifi");
                if (flag27) {
                    F.i item57 = new F.i(networkType4);
                    return item57;
                }
                F.i item58 = new F.i(networkType4);
                return item58;
            }
            case 740658099:
            {
                boolean flag28 = text4.equals((Object) "allowedGloballyOnWifiWhenScreenIsOff");
                if (flag28) {
                    F.j item59 = new F.j(networkType4);
                    return item59;
                }
                F.i item60 = new F.i(networkType4);
                return item60;
            }
            case 1228234136:
            {
                boolean flag29 = text4.equals((Object) "allowedByAppRuleOnCellularWhenScreenIsOff");
                if (flag29) {
                    F.b item61 = new F.b(networkType4);
                    return item61;
                }
                F.i item62 = new F.i(networkType4);
                return item62;
            }
            case 2037743678:
            {
                boolean flag30 = text4.equals((Object) "allowedGloballyOnCellularWhenScreenIsOff");
                if (flag30) {
                    F.g item63 = new F.g(networkType4);
                    return item63;
                }
                F.i item64 = new F.i(networkType4);
                return item64;
            }
        }
        F.i item65 = new F.i(networkType4);
        return item65;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        F.v item2 = this.a(item);
        return item2;
    }
}
