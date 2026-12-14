package F0;

/** MobileLicenseType.kt */
public final class d$a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final F0.d a(String text) {
        if (text == null) {
            return null;
        }
        int value = text.hashCode();
        switch (value) {
            case -2015525726:
            {
                boolean flag = text.equals((Object) "MOBILE");
                if (flag) {
                    F0.d item = F0.d.Mobile;
                    return item;
                }
                return null;
            }
            case 2035184:
            {
                boolean flag2 = text.equals((Object) "BETA");
                if (flag2) {
                    F0.d item2 = F0.d.Beta;
                    return item2;
                }
                return null;
            }
            case 63383551:
            {
                boolean flag3 = text.equals((Object) "BONUS");
                if (flag3) {
                    F0.d item3 = F0.d.Bonus;
                    return item3;
                }
                return null;
            }
            case 399530551:
            {
                boolean flag4 = text.equals((Object) "PREMIUM");
                if (flag4) {
                    F0.d item4 = F0.d.Premium;
                    return item4;
                }
                return null;
            }
            case 1225791040:
            {
                boolean flag5 = text.equals((Object) "PERSONAL");
                if (flag5) {
                    F0.d item5 = F0.d.Personal;
                    return item5;
                }
                return null;
            }
            case 2066435940:
            {
                boolean flag6 = text.equals((Object) "FAMILY");
                if (flag6) {
                    F0.d item6 = F0.d.Family;
                    return item6;
                }
                return null;
            }
            case 2095255229:
            {
                boolean flag7 = text.equals((Object) "STANDARD");
                if (flag7) {
                    F0.d item7 = F0.d.Standard;
                    return item7;
                }
                return null;
            }
        }
        return null;
    }
}
