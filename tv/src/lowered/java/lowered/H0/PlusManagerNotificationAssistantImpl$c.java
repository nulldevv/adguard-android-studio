package lowered.H0;

/** PlusManagerNotificationAssistantImpl.kt (H0.h$c) */
public final class PlusManagerNotificationAssistantImpl$c {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [I */
    public static int[] d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.storage.PromoNotification.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.android.storage.PromoNotification.FirstDay;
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
                        o3 = api.com.adguard.android.storage.PromoNotification.SecondDay;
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
                        o4 = api.com.adguard.android.storage.PromoNotification.FifthDay;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.com.adguard.android.storage.PromoNotification.EighthDay;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o5 = api.com.adguard.android.storage.PromoNotification.TenthDay;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        i6 = 5;
                        ((int[]) o0)[i5] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    api.H0.PlusManagerNotificationAssistantImpl$c.a = o0;
                    o0 = api.com.adguard.android.storage.LicenseExpirationPeriod.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 10:
                    try {
                        o5 = api.com.adguard.android.storage.LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o5 = api.com.adguard.android.storage.LicenseExpirationPeriod.OneDayBeforeLicenseExpiration;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o5 = api.com.adguard.android.storage.LicenseExpirationPeriod.LessThanADayBeforeLicenseExpiration;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o5 = api.com.adguard.android.storage.LicenseExpirationPeriod.AlreadyExpired;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    api.H0.PlusManagerNotificationAssistantImpl$c.b = o0;
                    o0 = api.com.adguard.android.storage.TrialExpirationPeriod.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 15:
                    try {
                        o5 = api.com.adguard.android.storage.TrialExpirationPeriod.ThreeDaysBeforeExpiration;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o5 = api.com.adguard.android.storage.TrialExpirationPeriod.OneDayBeforeExpiration;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o5 = api.com.adguard.android.storage.TrialExpirationPeriod.LessThanADayBeforeExpiration;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o5 = api.com.adguard.android.storage.TrialExpirationPeriod.AlreadyExpired;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    api.H0.PlusManagerNotificationAssistantImpl$c.c = o0;
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$b.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 20:
                    try {
                        o4 = api.H0.PlusManagerNotificationAssistantImpl$b.TrialExpiration;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o1 = api.H0.PlusManagerNotificationAssistantImpl$b.LicenseExpiration;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o1 = api.H0.PlusManagerNotificationAssistantImpl$b.Promo;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    api.H0.PlusManagerNotificationAssistantImpl$c.d = o0;
                    return;
            }
        }
    }
}
