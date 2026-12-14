package L0;

/** MobileStatus.kt */
public final class e$a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final L0.e a(String text) {
        if (text == null) {
            return null;
        }
        int value = text.hashCode();
        switch (value) {
            case -591252731:
            {
                boolean flag = text.equals((Object) "EXPIRED");
                if (flag) {
                    L0.e item = L0.e.Expired;
                    return item;
                }
                return null;
            }
            case 2166380:
            {
                boolean flag2 = text.equals((Object) "FREE");
                if (!flag2) {
                    return null;
                }
                L0.e item2 = L0.e.Free;
                return item2;
            }
            case 66247144:
            {
                boolean flag3 = text.equals((Object) "ERROR");
                if (flag3) {
                    L0.e item3 = L0.e.Error;
                    return item3;
                }
                return null;
            }
            case 80090870:
            {
                boolean flag4 = text.equals((Object) "TRIAL");
                if (flag4) {
                    L0.e item4 = L0.e.Trial;
                    return item4;
                }
                return null;
            }
            case 399530551:
            {
                boolean flag5 = text.equals((Object) "PREMIUM");
                if (flag5) {
                    L0.e item5 = L0.e.Premium;
                    return item5;
                }
                return null;
            }
        }
        return null;
    }
}
