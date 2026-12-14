package lowered.com.adguard.android.ui.fragment;

/** com.adguard.android.ui.fragment.HomeFragment$i$a */
public final class HomeFragment$i$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.Initial;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 4;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToSamsungPay;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 5;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToThirdPartyVpn;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 6;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.Restarting;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 7;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingEnabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 8;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingDisabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 9;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionEnabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 10;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionDisabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 11;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingEnabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 12;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingDisabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 13;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionEnabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 14;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionDisabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 15;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallEnabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 16;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallDisabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 17;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedTimer;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 18;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 19;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o4 = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 20;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    api.com.adguard.android.ui.fragment.HomeFragment$i$a.a = o0;
                    o0 = api.T0.i$d.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 24:
                    try {
                        o4 = api.T0.i$d.Stopped;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o1 = api.T0.i$d.Paused;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o1 = api.T0.i$d.Starting;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    api.com.adguard.android.ui.fragment.HomeFragment$i$a.b = o0;
                    return;
            }
        }
    }
}
