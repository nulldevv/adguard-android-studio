package lowered.com.adguard.android.ui.fragment.low_level;

/** com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a$b */
public final class LowLevelPreferencesBlockingModeDetailsFragment$a$a$b {
    /** [I */
    public static int[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 1:
                    try {
                        o1 = api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode.ADDRESS;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode.UNSPECIFIED_ADDRESS;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a$b.a = o0;
                    return;
            }
        }
    }
}
