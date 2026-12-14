package F0;

/** LicenseKeyStatus.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final F0.c a(String text) {
        if (text == null) {
            return null;
        }
        int value = text.hashCode();
        switch (value) {
            case -591252731:
            {
                boolean flag = text.equals((Object) "EXPIRED");
                if (flag) {
                    F0.c item = F0.c.Expired;
                    return item;
                }
                return null;
            }
            case 81434588:
            {
                boolean flag2 = text.equals((Object) "VALID");
                if (flag2) {
                    F0.c item2 = F0.c.Valid;
                    return item2;
                }
                return null;
            }
            case 696544716:
            {
                boolean flag3 = text.equals((Object) "BLOCKED");
                if (flag3) {
                    F0.c item3 = F0.c.Blocked;
                    return item3;
                }
                return null;
            }
            case 714018518:
            {
                boolean flag4 = text.equals((Object) "MAX_COMPUTERS_EXCEED");
                if (flag4) {
                    F0.c item4 = F0.c.MaxComputersExceed;
                    return item4;
                }
                return null;
            }
            case 1636456296:
            {
                boolean flag5 = text.equals((Object) "NOT_EXISTS");
                if (flag5) {
                    F0.c item5 = F0.c.NotExists;
                    return item5;
                }
                return null;
            }
        }
        return null;
    }
}
