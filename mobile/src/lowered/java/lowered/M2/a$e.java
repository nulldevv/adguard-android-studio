package lowered.M2;

/** M2.a$e */
public final class a$e {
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
                    o0 = api.com.adguard.android.model.Card.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 1:
                    try {
                        o1 = api.com.adguard.android.model.Card.HttpsFiltering;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = api.com.adguard.android.model.Card.BackgroundWork;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = api.com.adguard.android.model.Card.UnlockAdvancedFeatures;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = api.com.adguard.android.model.Card.MorePrivacyTools;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = api.com.adguard.android.model.Card.WatchVideosAdFree;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = api.com.adguard.android.model.Card.PrivateBrowser;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = api.com.adguard.android.model.Card.StatisticSavedDataUsage;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = api.com.adguard.android.model.Card.StatisticAdsBlocked;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o1 = api.com.adguard.android.model.Card.StatisticTrackersBlocked;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o1 = api.com.adguard.android.model.Card.ShowHidden;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o1 = api.com.adguard.android.model.Card.DeveloperTools;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 11;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    api.M2.a$e.a = o0;
                    return;
            }
        }
    }
}
