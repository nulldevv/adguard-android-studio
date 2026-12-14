package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.RollingCalendar$1 */
public final class RollingCalendar$1 {
    /** [I */
    public static int[] $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType = o0;
                case 1:
                    try {
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_HOUR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_DAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_WEEK;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_MILLISECOND;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_SECOND;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_MINUTE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.HALF_DAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                        o1 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_MONTH;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    return;
            }
        }
    }
}
