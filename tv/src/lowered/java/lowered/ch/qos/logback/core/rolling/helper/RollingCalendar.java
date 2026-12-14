package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.RollingCalendar */
public final class RollingCalendar {
    /** Ljava/util/TimeZone; */
    public static Object GMT_TIMEZONE;
    /** Ljava/util/HashMap; */
    public static Object PATTERN_LETTER_TO_PERIODICITY;
    public static final long serialVersionUID = -5937537740925066161L;
    public String datePattern;
    /** Lch/qos/logback/core/rolling/helper/PeriodicityType; */
    public Object periodicityType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "GMT";
        o0 = api.java.util.TimeZone.getTimeZone(o0);
        api.ch.qos.logback.core.rolling.helper.RollingCalendar.GMT_TIMEZONE = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        api.ch.qos.logback.core.rolling.helper.RollingCalendar.PATTERN_LETTER_TO_PERIODICITY = o0;
        i1 = 83;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_MILLISECOND;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 115;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_SECOND;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 109;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_MINUTE;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 104;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_HOUR;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 75;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 107;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 72;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 97;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.HALF_DAY;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 117;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_DAY;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 69;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 70;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 100;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 68;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 87;
        o1 = api.java.lang.Character.valueOf(i1);
        o2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_WEEK;
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 119;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        i1 = 77;
        o1 = api.java.lang.Character.valueOf(i1);
        o3 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.TOP_OF_MONTH;
        ((api.java.util.HashMap) o0).put(o1, o3);
        i1 = 89;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.java.util.HashMap) o0).put(o1, o2);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar.GMT_TIMEZONE;
        o1 = api.java.util.Locale.US;
        ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).$init(arg1, o0, o1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/TimeZone;Ljava/util/Locale;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.util.GregorianCalendar) self).$init(arg2, arg3);
        arg2 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.ERRONEOUS;
        ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).periodicityType = arg2;
        ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).datePattern = arg1;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).computePeriodicityType();
        ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).periodicityType = arg1;
        return;
    }

    /** collision(J)Z */
    public static int collision(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int iA1 = 0;
        long l2 = 0L;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).datePattern;
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.ch.qos.logback.core.rolling.helper.RollingCalendar.GMT_TIMEZONE;
        ((api.java.text.DateFormat) o0).setTimeZone(o1);
        o1 = api.java.util.Date.$allocate();
        l2 = 0L;
        ((api.java.util.Date) o1).$init(l2);
        o1 = ((api.java.text.DateFormat) o0).format(o1);
        o2 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o2).$init(arg1);
        oA1 = ((api.java.text.DateFormat) o0).format(o2);
        iA1 = ((api.java.lang.String) o1).$equals(oA1);
        return iA1;
    }

    /** roundDownTime(Ljava/util/Calendar;Ljava/lang/String;)V */
    public static void roundDownTime(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 83;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    i2 = ((api.java.util.Calendar) arg1).get(i0);
                    i2 = -i2;
                    ((api.java.util.Calendar) arg1).roll(i0, i2);
                case 2:
                    i0 = 115;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    i2 = ((api.java.util.Calendar) arg1).get(i0);
                    i2 = -i2;
                    ((api.java.util.Calendar) arg1).roll(i0, i2);
                case 4:
                    i0 = 109;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 12;
                    i1 = ((api.java.util.Calendar) arg1).get(i0);
                    i1 = -i1;
                    ((api.java.util.Calendar) arg1).roll(i0, i1);
                case 6:
                    o0 = "[hKkH]";
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg2);
                    i0 = ((api.java.util.regex.Matcher) o0).find();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = 11;
                    i1 = ((api.java.util.Calendar) arg1).get(i0);
                    i1 = -i1;
                    ((api.java.util.Calendar) arg1).roll(i0, i1);
                case 8:
                    o0 = "[uEFdD]";
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg2);
                    i0 = ((api.java.util.regex.Matcher) o0).find();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    i1 = 1;
                    ((api.java.util.Calendar) arg1).set(i0, i1);
                case 10:
                    o0 = "[MDw]";
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    arg2 = ((api.java.util.regex.Pattern) o0).matcher(arg2);
                    iA2 = ((api.java.util.regex.Matcher) arg2).find();
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    iA2 = 2;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.Calendar) arg1).set(iA2, i0);
                case 12:
                    return;
            }
        }
    }

    /** computePeriodicityType()Lch/qos/logback/core/rolling/helper/PeriodicityType; */
    public static Object computePeriodicityType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).datePattern;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar.PATTERN_LETTER_TO_PERIODICITY;
                    o0 = ((api.java.util.HashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).datePattern;
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Character.class);
                    i3 = ((api.java.lang.Character) o3).charValue();
                    i2 = ((api.java.lang.String) o2).indexOf(i3);
                    i3 = -1;
                    if (i2 <= i3) { block = 2; continue; }
                case 4:
                    o0 = ((api.java.util.Map$Entry) o1).getValue();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.helper.PeriodicityType.class);
                    return o0;
                case 5:
                    o0 = api.ch.qos.logback.core.rolling.helper.PeriodicityType.ERRONEOUS;
                    return o0;
            }
        }
    }

    /** getEndOfNextNthPeriod(Ljava/util/Date;I)Ljava/util/Date; */
    public static Object getEndOfNextNthPeriod(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.Calendar) self).setTime(arg1);
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).datePattern;
                    ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).roundDownTime(self, arg1);
                    arg1 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).periodicityType;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) arg1)[i0];
                    switch (iA1) {
                        case 1: block = 9; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 1; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Unknown periodicity type.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 2:
                    iA1 = 2;
                case 3:
                    ((api.java.util.Calendar) self).add(iA1, arg2);
                    block = 10; continue;
                case 4:
                    iA1 = 12;
                    block = 3; continue;
                case 5:
                    iA1 = 13;
                    block = 3; continue;
                case 6:
                    iA1 = 14;
                    block = 3; continue;
                case 7:
                    iA1 = 7;
                    i0 = ((api.java.util.Calendar) self).getFirstDayOfWeek();
                    ((api.java.util.Calendar) self).set(iA1, i0);
                    iA1 = 3;
                    block = 3; continue;
                case 8:
                    iA1 = 5;
                    block = 3; continue;
                case 9:
                    iA1 = 11;
                    block = 3; continue;
                case 10:
                    arg1 = ((api.java.util.Calendar) self).getTime();
                    return arg1;
            }
        }
    }

    /** getNextTriggeringDate(Ljava/util/Date;)Ljava/util/Date; */
    public static Object getNextTriggeringDate(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).getEndOfNextNthPeriod(arg1, i0);
        return arg1;
    }

    /** getPeriodicityType()Lch/qos/logback/core/rolling/helper/PeriodicityType; */
    public static Object getPeriodicityType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).periodicityType;
        return o0;
    }

    /** isCollisionFree()Z */
    public static int isCollisionFree(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).periodicityType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 9; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    l4 = 2937600000L;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).collision(l4);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    l4 = 31622400000L;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).collision(l4);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    return i1;
                case 9:
                    l4 = 604800000L;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).collision(l4);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    l4 = 2678400000L;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).collision(l4);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    return i3;
                case 13:
                    l4 = 31536000000L;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).collision(l4);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    return i3;
                case 15:
                    return i1;
                case 16:
                    l2 = 43200000L;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).collision(l2);
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** normalizeDate(Ljava/util/Date;)Ljava/util/Date; */
    public static Object normalizeDate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Calendar.getInstance();
        ((api.java.util.Calendar) o0).setTime(arg1);
        arg1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).datePattern;
        ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).roundDownTime(o0, arg1);
        arg1 = ((api.java.util.Calendar) o0).getTime();
        return arg1;
    }

    /** printPeriodicity(Lch/qos/logback/core/spi/ContextAwareBase;)V */
    public static void printPeriodicity(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.rolling.helper.RollingCalendar$1.$SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) self).periodicityType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 3; continue;
                    }
                case 1:
                    o0 = "Unknown periodicity.";
                case 2:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).addInfo(o0);
                    block = 11; continue;
                case 3:
                    o0 = "Rollover at start of every month.";
                    block = 2; continue;
                case 4:
                    o0 = "Roll-over at midday and midnight.";
                    block = 2; continue;
                case 5:
                    o0 = "Roll-over every minute.";
                    block = 2; continue;
                case 6:
                    o0 = "Roll-over every second.";
                    block = 2; continue;
                case 7:
                    o0 = "Roll-over every millisecond.";
                    block = 2; continue;
                case 8:
                    o0 = "Rollover at the start of week.";
                    block = 2; continue;
                case 9:
                    o0 = "Roll-over at midnight.";
                    block = 2; continue;
                case 10:
                    o0 = "Roll-over at the top of every hour.";
                    block = 2; continue;
                case 11:
                    return;
            }
        }
    }
}
