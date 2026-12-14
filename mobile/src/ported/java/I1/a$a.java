package I1;

/** DnsServerType_N90_53d8b62d.kt */
public final class a$a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final I1.a a(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        int value2 = value.hashCode();
        switch (value2) {
            case -1543850116:
            {
                boolean flag = value.equals((Object) "Regular");
                if (flag) {
                    return I1.a.Regular;
                }
                I1.a item = I1.a.Regular;
                return item;
            }
            case -1032340736:
            {
                boolean flag2 = value.equals((Object) "Multitypes");
                if (flag2) {
                    I1.a item2 = I1.a.Multitypes;
                    return item2;
                }
                I1.a item3 = I1.a.Regular;
                return item3;
            }
            case -677226076:
            {
                boolean flag3 = value.equals((Object) "Encrypted");
                if (flag3) {
                    I1.a item4 = I1.a.Encrypted;
                    return item4;
                }
                I1.a item5 = I1.a.Regular;
                return item5;
            }
            case 68861:
            {
                boolean flag4 = value.equals((Object) "DoH");
                if (flag4) {
                    I1.a item6 = I1.a.DoH;
                    return item6;
                }
                I1.a item7 = I1.a.Regular;
                return item7;
            }
            case 68870:
            {
                boolean flag5 = value.equals((Object) "DoQ");
                if (flag5) {
                    I1.a item8 = I1.a.DoQ;
                    return item8;
                }
                I1.a item9 = I1.a.Regular;
                return item9;
            }
            case 68873:
            {
                boolean flag6 = value.equals((Object) "DoT");
                if (flag6) {
                    I1.a item10 = I1.a.DoT;
                    return item10;
                }
                I1.a item11 = I1.a.Regular;
                return item11;
            }
            case 99625:
            {
                boolean flag7 = value.equals((Object) "dns");
                if (flag7) {
                    I1.a item12 = I1.a.Regular;
                    return item12;
                }
                I1.a item13 = I1.a.Regular;
                return item13;
            }
            case 99645:
            {
                boolean flag8 = value.equals((Object) "doh");
                if (flag8) {
                    I1.a item14 = I1.a.DoH;
                    return item14;
                }
                I1.a item15 = I1.a.Regular;
                return item15;
            }
            case 99654:
            {
                boolean flag9 = value.equals((Object) "doq");
                if (flag9) {
                    I1.a item16 = I1.a.DoQ;
                    return item16;
                }
                I1.a item17 = I1.a.Regular;
                return item17;
            }
            case 99657:
            {
                boolean flag10 = value.equals((Object) "dot");
                if (flag10) {
                    I1.a item18 = I1.a.DoT;
                    return item18;
                }
                I1.a item19 = I1.a.Regular;
                return item19;
            }
            case 104256825:
            {
                boolean flag11 = value.equals((Object) "multi");
                if (flag11) {
                    I1.a item20 = I1.a.Multitypes;
                    return item20;
                }
                I1.a item21 = I1.a.Regular;
                return item21;
            }
            case 415828453:
            {
                boolean flag12 = value.equals((Object) "dnscrypt");
                if (flag12) {
                    I1.a item22 = I1.a.Encrypted;
                    return item22;
                }
                I1.a item23 = I1.a.Regular;
                return item23;
            }
        }
        I1.a item24 = I1.a.Regular;
        return item24;
    }
}
