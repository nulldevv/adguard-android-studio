package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a */
public final class FirewallFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a) o0).$init();
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.e.l.L9;
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) self).$init(i0, o1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = -880349168;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Cellular";
        return o0;
    }
}
