package lowered.ch.qos.logback.classic.android;

/** ch.qos.logback.classic.android.SQLiteAppender */
public final class SQLiteAppender {
    public static final int ARG0_INDEX = 7;
    public static final int CALLER_CLASS_INDEX = 12;
    public static final int CALLER_FILENAME_INDEX = 11;
    public static final int CALLER_LINE_INDEX = 14;
    public static final int CALLER_METHOD_INDEX = 13;
    public static final short EXCEPTION_EXISTS = 2;
    public static final int FORMATTED_MESSAGE_INDEX = 2;
    public static final int LEVEL_STRING_INDEX = 4;
    public static final int LOGGER_NAME_INDEX = 3;
    public static final short PROPERTIES_EXIST = 1;
    public static final int REFERENCE_FLAG_INDEX = 6;
    public static final int THREAD_NAME_INDEX = 5;
    public static final int TIMESTMP_INDEX = 1;
    /** Lch/qos/logback/classic/android/Clock; */
    public Object clock;
    /** Landroid/database/sqlite/SQLiteDatabase; */
    public Object db;
    /** Lch/qos/logback/classic/db/names/DBNameResolver; */
    public Object dbNameResolver;
    public String filename;
    public String insertExceptionSQL;
    public String insertPropertiesSQL;
    public String insertSQL;
    public long lastCleanupTime;
    /** Lch/qos/logback/classic/android/SQLiteLogCleaner; */
    public Object logCleaner;
    /** Lch/qos/logback/core/util/Duration; */
    public Object maxHistory;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$init();
        l0 = 0L;
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).lastCleanupTime = l0;
        o0 = api.ch.qos.logback.classic.android.SystemClock.$allocate();
        ((api.ch.qos.logback.classic.android.SystemClock) o0).$init();
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clock = o0;
        return;
    }

    /** access$000(Lch/qos/logback/classic/android/SQLiteAppender;)Lch/qos/logback/classic/db/names/DBNameResolver; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) arg1).dbNameResolver;
        return arg1;
    }

    /** asStringTruncatedTo254(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object asStringTruncatedTo254(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 254;
                    if (i0 <= i1) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(i0, i1);
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = "";
                case 8:
                    return arg1;
            }
        }
    }

    /** bindCallerData(Landroid/database/sqlite/SQLiteStatement;[Ljava/lang/StackTraceElement;)V */
    public static void bindCallerData(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg2 = ((Object[]) arg2)[i0];
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i0 = 11;
                    o1 = ((api.java.lang.StackTraceElement) arg2).getFileName();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindString(arg1, i0, o1);
                    i0 = 12;
                    o1 = ((api.java.lang.StackTraceElement) arg2).getClassName();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindString(arg1, i0, o1);
                    i0 = 13;
                    o1 = ((api.java.lang.StackTraceElement) arg2).getMethodName();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindString(arg1, i0, o1);
                    iA2 = ((api.java.lang.StackTraceElement) arg2).getLineNumber();
                    arg2 = api.java.lang.Integer.$toString(iA2);
                    i0 = 14;
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindString(arg1, i0, arg2);
                case 4:
                    return;
            }
        }
    }

    /** bindLoggingEvent(Landroid/database/sqlite/SQLiteStatement;Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void bindLoggingEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getTimeStamp();
        i2 = 1;
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindLong(i2, l0);
        i0 = 2;
        o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getFormattedMessage();
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(i0, o1);
        i0 = 3;
        o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getLoggerName();
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(i0, o1);
        o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getLevel();
        o0 = ((api.ch.qos.logback.classic.Level) o0).$toString();
        i1 = 4;
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(i1, o0);
        i0 = 5;
        o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getThreadName();
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(i0, o1);
        iA2 = api.ch.qos.logback.classic.android.SQLiteAppender.computeReferenceMask(arg2);
        l0 = (long) iA2;
        iA2 = 6;
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindLong(iA2, l0);
        return;
    }

    /** bindLoggingEventArguments(Landroid/database/sqlite/SQLiteStatement;[Ljava/lang/Object;)V */
    public static void bindLoggingEventArguments(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    if (i0 >= i1) { block = 6; continue; }
                case 4:
                    i2 = 4;
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    i2 = i0 + 7;
                    o3 = ((Object[]) arg2)[i0];
                    o3 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).asStringTruncatedTo254(o3);
                    ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(i2, o3);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** bindString(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)V */
    public static void bindString(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** clearExpiredLogs(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void clearExpiredLogs(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).maxHistory;
                    l1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).lastCleanupTime;
                    i0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).lastCheckExpired(o0, l1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clock;
                    l0 = ((api.ch.qos.logback.classic.android.Clock) o0).currentTimeMillis();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).lastCleanupTime = l0;
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).getLogCleaner();
                    o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).maxHistory;
                    ((api.ch.qos.logback.classic.android.SQLiteLogCleaner) o0).performLogCleanup(arg1, o1);
                case 2:
                    return;
            }
        }
    }

    /** computeReferenceMask(Lch/qos/logback/classic/spi/ILoggingEvent;)S */
    public static int computeReferenceMask(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMDCPropertyMap();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMDCPropertyMap();
                    o0 = ((api.java.util.Map) o0).keySet();
                    i0 = ((api.java.util.Set) o0).size();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o2 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerContextVO();
                    o2 = ((api.ch.qos.logback.classic.spi.LoggerContextVO) o2).getPropertyMap();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerContextVO();
                    o2 = ((api.ch.qos.logback.classic.spi.LoggerContextVO) o2).getPropertyMap();
                    i2 = ((api.java.util.Map) o2).size();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    if (i2 <= 0) { block = 9; continue; }
                case 8:
                    i1 = 1;
                case 9:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA0 = i1 | 2;
                    i1 = (short) iA0;
                case 11:
                    return i1;
            }
        }
    }

    /** insertException(Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;SJ)V */
    public static void insertException(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        int i0 = 0, iA4 = 0;
        long l0 = 0L;
        i0 = 1;
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindLong(i0, arg4);
        iA4 = 2;
        l0 = (long) arg3;
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindLong(iA4, l0);
        arg3 = 3;
        ((api.android.database.sqlite.SQLiteProgram) arg1).bindString(arg3, arg2);
        ((api.android.database.sqlite.SQLiteStatement) arg1).executeInsert();
        return;
    }

    /** insertProperties(Ljava/util/Map;J)V */
    public static void insertProperties(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).size();
                    if (i0 <= 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                    o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertPropertiesSQL;
                    o0 = ((api.android.database.sqlite.SQLiteDatabase) o0).compileStatement(o1);
                case 2:
                    try {
                        arg1 = ((api.java.util.Map) arg1).entrySet();
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        i2 = 1;
                        ((api.android.database.sqlite.SQLiteProgram) o0).bindLong(i2, arg2);
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        i3 = 2;
                        ((api.android.database.sqlite.SQLiteProgram) o0).bindString(i3, o2);
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        i2 = 3;
                        ((api.android.database.sqlite.SQLiteProgram) o0).bindString(i2, o1);
                        ((api.android.database.sqlite.SQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 3; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    ((api.android.database.sqlite.SQLiteClosable) o0).close();
                    block = 9; continue;
                case 8:
                    ((api.android.database.sqlite.SQLiteClosable) o0).close();
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** insertThrowable(Lch/qos/logback/classic/spi/IThrowableProxy;J)V */
    public static void insertThrowable(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0, i9 = 0, i11 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                    o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertExceptionSQL;
                    o0 = ((api.android.database.sqlite.SQLiteDatabase) o0).compileStatement(o1);
                    i1 = 0;
                    o1 = null;
                    i5 = i1;
                case 1:
                    if (arg1 == null) { block = 11; continue; }
                case 2:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinFirstLine(o2, arg1);
                        o4 = ((api.java.lang.StringBuilder) o2).$toString();
                        i2 = i5 + 1;
                        i8 = (short) i2;
                        o2 = self;
                        o3 = o0;
                        l6 = arg2;
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) o2).insertException(o3, o4, i5, l6);
                        i9 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getCommonFrames();
                        o10 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getStackTraceElementProxyArray();
                        i5 = i8;
                        i8 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i2 = java.lang.reflect.Array.getLength(o10);
                        i2 = i2 - i9;
                        i3 = 9;
                        if (i8 >= i2) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append$3(i3);
                        o3 = ((Object[]) o10)[i8];
                        api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinSTEP(o2, o3);
                        o4 = ((api.java.lang.StringBuilder) o2).$toString();
                        i2 = i5 + 1;
                        i11 = (short) i2;
                        o2 = self;
                        o3 = o0;
                        l6 = arg2;
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) o2).insertException(o3, o4, i5, l6);
                        i8 = i8 + 1;
                        i5 = i11;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (i9 <= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append$3(i3);
                        o3 = "... ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i9);
                        o3 = " common frames omitted";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o4 = ((api.java.lang.StringBuilder) o2).$toString();
                        i2 = i5 + 1;
                        i8 = (short) i2;
                        o2 = self;
                        o3 = o0;
                        l6 = arg2;
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) o2).insertException(o3, o4, i5, l6);
                        i5 = i8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getCause();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 1; continue;
                case 10:
                    ((api.android.database.sqlite.SQLiteClosable) o0).close();
                    throw (Throwable) arg1;
                case 11:
                    ((api.android.database.sqlite.SQLiteClosable) o0).close();
                    return;
            }
        }
    }

    /** lastCheckExpired(Lch/qos/logback/core/util/Duration;J)Z */
    public static int lastCheckExpired(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    l1 = ((api.ch.qos.logback.core.util.Duration) arg1).getMilliseconds();
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clock;
                    l1 = ((api.ch.qos.logback.classic.android.Clock) o1).currentTimeMillis();
                    l1 = l1 - arg2;
                    iA2 = Long.compare(arg2, l3);
                    if (iA2 <= 0) { block = 4; continue; }
                case 3:
                    lA1 = ((api.ch.qos.logback.core.util.Duration) arg1).getMilliseconds();
                    iA1 = Long.compare(l1, lA1);
                    if (iA1 < 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** mergePropertyMaps(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/util/Map; */
    public static Object mergePropertyMaps(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerContextVO();
                    o1 = ((api.ch.qos.logback.classic.spi.LoggerContextVO) o1).getPropertyMap();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.Map) o0).putAll(o1);
                case 2:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMDCPropertyMap();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Map) o0).putAll(arg1);
                case 4:
                    return o0;
            }
        }
    }

    /** secondarySubAppend(Lch/qos/logback/classic/spi/ILoggingEvent;J)V */
    public static void secondarySubAppend(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).mergePropertyMaps(arg1);
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertProperties(o0, arg2);
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertThrowable(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** subAppend(Lch/qos/logback/classic/spi/ILoggingEvent;Landroid/database/sqlite/SQLiteStatement;)J */
    public static long subAppend(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindLoggingEvent(arg2, arg1);
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getArgumentArray();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindLoggingEventArguments(arg2, o0);
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getCallerData();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).bindCallerData(arg2, arg1);
                case 1:
                    try {
                        lA1 = ((api.android.database.sqlite.SQLiteStatement) arg2).executeInsert();
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = "Failed to insert loggingEvent";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg2, arg1);
                    lA1 = -1L;
                case 4:
                    return lA1;
            }
        }
    }

    /** append(Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).isStarted();
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clearExpiredLogs(o0);
                        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertSQL;
                        o0 = ((api.android.database.sqlite.SQLiteDatabase) o0).compileStatement(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        ((api.android.database.sqlite.SQLiteDatabase) o1).beginTransaction();
                        l1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).subAppend(arg1, o0);
                        l3 = -1L;
                        i3 = Long.compare(l1, l3);
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).secondarySubAppend(arg1, l1);
                        arg1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        ((api.android.database.sqlite.SQLiteDatabase) arg1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    try {
                        arg1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        iA1 = ((api.android.database.sqlite.SQLiteDatabase) arg1).inTransaction();
                        if (iA1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        ((api.android.database.sqlite.SQLiteDatabase) arg1).endTransaction();
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        ((api.android.database.sqlite.SQLiteClosable) o0).close();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        i1 = ((api.android.database.sqlite.SQLiteDatabase) o1).inTransaction();
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        ((api.android.database.sqlite.SQLiteDatabase) o1).endTransaction();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        ((api.android.database.sqlite.SQLiteClosable) o0).close();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    o0 = "Cannot append event";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                case 14:
                    return;
            }
        }
    }

    /** append(Ljava/lang/Object;)V */
    public static void append$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).append(arg1);
        return;
    }

    /** finalize()V */
    public static void $finalize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
        ((api.android.database.sqlite.SQLiteClosable) o0).close();
        return;
    }

    /** getDatabaseFile(Ljava/lang/String;)Ljava/io/File; */
    public static Object getDatabaseFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.io.File) o0).isDirectory();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.io.File.$allocate();
                    arg1 = api.ch.qos.logback.core.android.AndroidContextUtil.$allocate();
                    ((api.ch.qos.logback.core.android.AndroidContextUtil) arg1).$init();
                    o1 = "logback.db";
                    arg1 = ((api.ch.qos.logback.core.android.AndroidContextUtil) arg1).getDatabasePath(o1);
                    ((api.java.io.File) o0).$init(arg1);
                case 7:
                    return o0;
            }
        }
    }

    /** getFilename()Ljava/lang/String; */
    public static Object getFilename(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).filename;
        return o0;
    }

    /** getLogCleaner()Lch/qos/logback/classic/android/SQLiteLogCleaner; */
    public static Object getLogCleaner(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).logCleaner;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clock;
                    o1 = api.ch.qos.logback.classic.android.SQLiteAppender$1.$allocate();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender$1) o1).$init(self, o0);
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).logCleaner = o1;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).logCleaner;
                    return o0;
            }
        }
    }

    /** getMaxHistory()Ljava/lang/String; */
    public static Object getMaxHistory(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).maxHistory;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.util.Duration) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getMaxHistoryMs()J */
    public static long getMaxHistoryMs(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).maxHistory;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.ch.qos.logback.core.util.Duration) o0).getMilliseconds();
                    block = 3; continue;
                case 2:
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** setClock(Lch/qos/logback/classic/android/Clock;)V */
    public static void setClock(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clock = arg1;
        return;
    }

    /** setDbNameResolver(Lch/qos/logback/classic/db/names/DBNameResolver;)V */
    public static void setDbNameResolver(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver = arg1;
        return;
    }

    /** setFilename(Ljava/lang/String;)V */
    public static void setFilename(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).filename = arg1;
        return;
    }

    /** setLogCleaner(Lch/qos/logback/classic/android/SQLiteLogCleaner;)V */
    public static void setLogCleaner(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).logCleaner = arg1;
        return;
    }

    /** setMaxHistory(Ljava/lang/String;)V */
    public static void setMaxHistory(Object self, Object arg1) throws Throwable {
        arg1 = api.ch.qos.logback.core.util.Duration.valueOf(arg1);
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).maxHistory = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i0;
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).filename;
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).getDatabaseFile(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "Cannot determine database filename";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 2:
                    try {
                        o1 = ((api.java.io.File) o0).getParentFile();
                        ((api.java.io.File) o1).mkdirs();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "db path: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ((api.java.io.File) o0).getAbsolutePath();
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                        o0 = ((api.java.io.File) o0).getPath();
                        i1 = 0;
                        o1 = null;
                        o0 = api.android.database.sqlite.SQLiteDatabase.openOrCreateDatabase(o0, o1);
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db = o0;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.ch.qos.logback.classic.db.names.DefaultDBNameResolver.$allocate();
                    ((api.ch.qos.logback.classic.db.names.DefaultDBNameResolver) o0).$init();
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver = o0;
                case 5:
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                    o0 = api.ch.qos.logback.classic.db.SQLBuilder.buildInsertExceptionSQL(o0);
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertExceptionSQL = o0;
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                    o0 = api.ch.qos.logback.classic.db.SQLBuilder.buildInsertPropertiesSQL(o0);
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertPropertiesSQL = o0;
                    o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                    o0 = api.ch.qos.logback.classic.db.SQLBuilder.buildInsertSQL(o0);
                    ((api.ch.qos.logback.classic.android.SQLiteAppender) self).insertSQL = o0;
                case 6:
                    try {
                        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                        o1 = api.ch.qos.logback.classic.db.SQLBuilder.buildCreateLoggingEventTableSQL(o1);
                        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(o1);
                        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                        o1 = api.ch.qos.logback.classic.db.SQLBuilder.buildCreatePropertyTableSQL(o1);
                        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(o1);
                        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        o1 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).dbNameResolver;
                        o1 = api.ch.qos.logback.classic.db.SQLBuilder.buildCreateExceptionTableSQL(o1);
                        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(o1);
                        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
                        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).clearExpiredLogs(o0);
                        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$start();
                        i0 = 1;
                        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i0;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 11; continue;
                case 8:
                    o0 = caughtError;
                    o1 = "Cannot create database tables";
                case 9:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                    o1 = "Cannot open database";
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.ch.qos.logback.classic.android.SQLiteAppender) self).db;
        ((api.android.database.sqlite.SQLiteClosable) o0).close();
        l0 = 0L;
        ((api.ch.qos.logback.classic.android.SQLiteAppender) self).lastCleanupTime = l0;
        return;
    }
}
