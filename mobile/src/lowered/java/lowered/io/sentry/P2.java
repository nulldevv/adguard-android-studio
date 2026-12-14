package lowered.io.sentry;

/** io.sentry.P2 */
public final class P2 {
    /** [Lio/sentry/P2; */
    public static Object[] $VALUES;
    /** Lio/sentry/P2; */
    public static Object ABORTED;
    /** Lio/sentry/P2; */
    public static Object ALREADY_EXISTS;
    /** Lio/sentry/P2; */
    public static Object CANCELLED;
    /** Lio/sentry/P2; */
    public static Object DATA_LOSS;
    /** Lio/sentry/P2; */
    public static Object DEADLINE_EXCEEDED;
    /** Lio/sentry/P2; */
    public static Object FAILED_PRECONDITION;
    /** Lio/sentry/P2; */
    public static Object INTERNAL_ERROR;
    /** Lio/sentry/P2; */
    public static Object INVALID_ARGUMENT;
    /** Lio/sentry/P2; */
    public static Object NOT_FOUND;
    /** Lio/sentry/P2; */
    public static Object OK;
    /** Lio/sentry/P2; */
    public static Object OUT_OF_RANGE;
    /** Lio/sentry/P2; */
    public static Object PERMISSION_DENIED;
    /** Lio/sentry/P2; */
    public static Object RESOURCE_EXHAUSTED;
    /** Lio/sentry/P2; */
    public static Object UNAUTHENTICATED;
    /** Lio/sentry/P2; */
    public static Object UNAVAILABLE;
    /** Lio/sentry/P2; */
    public static Object UNIMPLEMENTED;
    /** Lio/sentry/P2; */
    public static Object UNKNOWN;
    /** Lio/sentry/P2; */
    public static Object UNKNOWN_ERROR;
    public int maxHttpStatusCode;
    public int minHttpStatusCode;

    /** $values()[Lio/sentry/P2; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        o0 = api.io.sentry.P2.OK;
        o1 = api.io.sentry.P2.CANCELLED;
        o2 = api.io.sentry.P2.INTERNAL_ERROR;
        o3 = api.io.sentry.P2.UNKNOWN;
        o4 = api.io.sentry.P2.UNKNOWN_ERROR;
        o5 = api.io.sentry.P2.INVALID_ARGUMENT;
        o6 = api.io.sentry.P2.DEADLINE_EXCEEDED;
        o7 = api.io.sentry.P2.NOT_FOUND;
        o8 = api.io.sentry.P2.ALREADY_EXISTS;
        o9 = api.io.sentry.P2.PERMISSION_DENIED;
        o10 = api.io.sentry.P2.RESOURCE_EXHAUSTED;
        o11 = api.io.sentry.P2.FAILED_PRECONDITION;
        o12 = api.io.sentry.P2.ABORTED;
        o13 = api.io.sentry.P2.OUT_OF_RANGE;
        o14 = api.io.sentry.P2.UNIMPLEMENTED;
        o15 = api.io.sentry.P2.UNAVAILABLE;
        o16 = api.io.sentry.P2.DATA_LOSS;
        o17 = api.io.sentry.P2.UNAUTHENTICATED;
        o0 = new api.io.sentry.P2[] {(api.io.sentry.P2) o0, (api.io.sentry.P2) o1, (api.io.sentry.P2) o2, (api.io.sentry.P2) o3, (api.io.sentry.P2) o4, (api.io.sentry.P2) o5, (api.io.sentry.P2) o6, (api.io.sentry.P2) o7, (api.io.sentry.P2) o8, (api.io.sentry.P2) o9, (api.io.sentry.P2) o10, (api.io.sentry.P2) o11, (api.io.sentry.P2) o12, (api.io.sentry.P2) o13, (api.io.sentry.P2) o14, (api.io.sentry.P2) o15, (api.io.sentry.P2) o16, (api.io.sentry.P2) o17};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 200;
        i2 = 299;
        o3 = "OK";
        i4 = 0;
        o4 = null;
        ((api.io.sentry.P2) o0).$init(o3, i4, i1, i2);
        api.io.sentry.P2.OK = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 1;
        i2 = 499;
        o3 = "CANCELLED";
        ((api.io.sentry.P2) o0).$init(o3, i1, i2);
        api.io.sentry.P2.CANCELLED = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "INTERNAL_ERROR";
        i2 = 2;
        i3 = 500;
        ((api.io.sentry.P2) o0).$init(o1, i2, i3);
        api.io.sentry.P2.INTERNAL_ERROR = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "UNKNOWN";
        i2 = 3;
        ((api.io.sentry.P2) o0).$init(o1, i2, i3);
        api.io.sentry.P2.UNKNOWN = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "UNKNOWN_ERROR";
        i2 = 4;
        ((api.io.sentry.P2) o0).$init(o1, i2, i3);
        api.io.sentry.P2.UNKNOWN_ERROR = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "INVALID_ARGUMENT";
        i2 = 5;
        i4 = 400;
        ((api.io.sentry.P2) o0).$init(o1, i2, i4);
        api.io.sentry.P2.INVALID_ARGUMENT = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 6;
        i2 = 504;
        o5 = "DEADLINE_EXCEEDED";
        ((api.io.sentry.P2) o0).$init(o5, i1, i2);
        api.io.sentry.P2.DEADLINE_EXCEEDED = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 7;
        i2 = 404;
        o5 = "NOT_FOUND";
        ((api.io.sentry.P2) o0).$init(o5, i1, i2);
        api.io.sentry.P2.NOT_FOUND = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "ALREADY_EXISTS";
        i2 = 8;
        i5 = 409;
        ((api.io.sentry.P2) o0).$init(o1, i2, i5);
        api.io.sentry.P2.ALREADY_EXISTS = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 9;
        i2 = 403;
        o6 = "PERMISSION_DENIED";
        ((api.io.sentry.P2) o0).$init(o6, i1, i2);
        api.io.sentry.P2.PERMISSION_DENIED = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 10;
        i2 = 429;
        o6 = "RESOURCE_EXHAUSTED";
        ((api.io.sentry.P2) o0).$init(o6, i1, i2);
        api.io.sentry.P2.RESOURCE_EXHAUSTED = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "FAILED_PRECONDITION";
        i2 = 11;
        ((api.io.sentry.P2) o0).$init(o1, i2, i4);
        api.io.sentry.P2.FAILED_PRECONDITION = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "ABORTED";
        i2 = 12;
        ((api.io.sentry.P2) o0).$init(o1, i2, i5);
        api.io.sentry.P2.ABORTED = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "OUT_OF_RANGE";
        i2 = 13;
        ((api.io.sentry.P2) o0).$init(o1, i2, i4);
        api.io.sentry.P2.OUT_OF_RANGE = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 14;
        i2 = 501;
        o4 = "UNIMPLEMENTED";
        ((api.io.sentry.P2) o0).$init(o4, i1, i2);
        api.io.sentry.P2.UNIMPLEMENTED = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 15;
        i2 = 503;
        o4 = "UNAVAILABLE";
        ((api.io.sentry.P2) o0).$init(o4, i1, i2);
        api.io.sentry.P2.UNAVAILABLE = o0;
        o0 = api.io.sentry.P2.$allocate();
        o1 = "DATA_LOSS";
        i2 = 16;
        ((api.io.sentry.P2) o0).$init(o1, i2, i3);
        api.io.sentry.P2.DATA_LOSS = o0;
        o0 = api.io.sentry.P2.$allocate();
        i1 = 17;
        i2 = 401;
        o3 = "UNAUTHENTICATED";
        ((api.io.sentry.P2) o0).$init(o3, i1, i2);
        api.io.sentry.P2.UNAUTHENTICATED = o0;
        o0 = api.io.sentry.P2.$values();
        api.io.sentry.P2.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.io.sentry.P2) self).minHttpStatusCode = arg3;
        ((api.io.sentry.P2) self).maxHttpStatusCode = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.io.sentry.P2) self).minHttpStatusCode = arg3;
        ((api.io.sentry.P2) self).maxHttpStatusCode = arg4;
        return;
    }

    /** fromHttpStatusCode(I)Lio/sentry/P2; */
    public static Object fromHttpStatusCode(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.P2.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.io.sentry.P2) o3).matches(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
            }
        }
    }

    /** fromHttpStatusCode(Ljava/lang/Integer;Lio/sentry/P2;)Lio/sentry/P2; */
    public static Object fromHttpStatusCode$2(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    arg1 = api.io.sentry.P2.fromHttpStatusCode(iA0);
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = arg1;
                case 5:
                    return arg2;
            }
        }
    }

    /** matches(I)Z */
    public static int matches(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.P2) self).minHttpStatusCode;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.P2) self).maxHttpStatusCode;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lio/sentry/P2; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.P2.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.P2.class);
        return arg1;
    }

    /** values()[Lio/sentry/P2; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.P2.$VALUES;
        o0 = ((api.arrays.api_io_sentry_P2$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.P2[].class);
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = ((api.java.lang.Enum) self).name();
        o0 = api.java.util.Locale.ROOT;
        arg2 = ((api.java.lang.String) arg2).toLowerCase(o0);
        ((api.io.sentry.N0) arg1).c(arg2);
        return;
    }
}
