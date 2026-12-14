package y1;

/** DnsServerType_N91_98309020.kt */
public final class a$a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final y1.a a(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        int value2 = value.hashCode();
        switch (value2) {
            case -1543850116:
            {
                boolean flag = value.equals((Object) "Regular");
                if (flag) {
                    return y1.a.Regular;
                }
                y1.a item = y1.a.Regular;
                return item;
            }
            case -1032340736:
            {
                boolean flag2 = value.equals((Object) "Multitypes");
                if (flag2) {
                    y1.a item2 = y1.a.Multitypes;
                    return item2;
                }
                y1.a item3 = y1.a.Regular;
                return item3;
            }
            case -677226076:
            {
                boolean flag3 = value.equals((Object) "Encrypted");
                if (flag3) {
                    y1.a item4 = y1.a.Encrypted;
                    return item4;
                }
                y1.a item5 = y1.a.Regular;
                return item5;
            }
            case 68861:
            {
                boolean flag4 = value.equals((Object) "DoH");
                if (flag4) {
                    y1.a item6 = y1.a.DoH;
                    return item6;
                }
                y1.a item7 = y1.a.Regular;
                return item7;
            }
            case 68870:
            {
                boolean flag5 = value.equals((Object) "DoQ");
                if (flag5) {
                    y1.a item8 = y1.a.DoQ;
                    return item8;
                }
                y1.a item9 = y1.a.Regular;
                return item9;
            }
            case 68873:
            {
                boolean flag6 = value.equals((Object) "DoT");
                if (flag6) {
                    y1.a item10 = y1.a.DoT;
                    return item10;
                }
                y1.a item11 = y1.a.Regular;
                return item11;
            }
            case 99625:
            {
                boolean flag7 = value.equals((Object) "dns");
                if (flag7) {
                    y1.a item12 = y1.a.Regular;
                    return item12;
                }
                y1.a item13 = y1.a.Regular;
                return item13;
            }
            case 99645:
            {
                boolean flag8 = value.equals((Object) "doh");
                if (flag8) {
                    y1.a item14 = y1.a.DoH;
                    return item14;
                }
                y1.a item15 = y1.a.Regular;
                return item15;
            }
            case 99654:
            {
                boolean flag9 = value.equals((Object) "doq");
                if (flag9) {
                    y1.a item16 = y1.a.DoQ;
                    return item16;
                }
                y1.a item17 = y1.a.Regular;
                return item17;
            }
            case 99657:
            {
                boolean flag10 = value.equals((Object) "dot");
                if (flag10) {
                    y1.a item18 = y1.a.DoT;
                    return item18;
                }
                y1.a item19 = y1.a.Regular;
                return item19;
            }
            case 104256825:
            {
                boolean flag11 = value.equals((Object) "multi");
                if (flag11) {
                    y1.a item20 = y1.a.Multitypes;
                    return item20;
                }
                y1.a item21 = y1.a.Regular;
                return item21;
            }
            case 415828453:
            {
                boolean flag12 = value.equals((Object) "dnscrypt");
                if (flag12) {
                    y1.a item22 = y1.a.Encrypted;
                    return item22;
                }
                y1.a item23 = y1.a.Regular;
                return item23;
            }
        }
        y1.a item24 = y1.a.Regular;
        return item24;
    }
}
