package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.CallerData */
public final class CallerData {
    public static String CALLER_DATA_NA;
    /** [Ljava/lang/StackTraceElement; */
    public static Object[] EMPTY_CALLER_DATA_ARRAY;
    public static final int LINE_NA = -1;
    public static final String LOG4J_CATEGORY = "org.apache.log4j.Category";
    public static final String NA = "?";
    public static final String SLF4J_BOUNDARY = "org.slf4j.Logger";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "?#?:?";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        api.ch.qos.logback.classic.spi.CallerData.CALLER_DATA_NA = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.StackTraceElement[i0];
        api.ch.qos.logback.classic.spi.CallerData.EMPTY_CALLER_DATA_ARRAY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** extract(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/List;)[Ljava/lang/StackTraceElement; */
    public static Object extract(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                    i2 = i0;
                    i3 = i1;
                case 3:
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i4) { block = 9; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i2];
                    o4 = ((api.java.lang.StackTraceElement) o4).getClassName();
                    i4 = api.ch.qos.logback.classic.spi.CallerData.isInFrameworkSpace(o4, arg2, arg4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i3 = i2 + 1;
                    block = 8; continue;
                case 6:
                    if (i3 == i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    if (i3 != i1) { block = 11; continue; }
                case 10:
                    arg1 = api.ch.qos.logback.classic.spi.CallerData.EMPTY_CALLER_DATA_ARRAY;
                    return arg1;
                case 11:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    iA1 = iA1 - i3;
                    if (arg3 >= iA1) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = iA1;
                case 14:
                    arg2 = new api.java.lang.StackTraceElement[arg3];
                case 15:
                    if (i0 >= arg3) { block = 17; continue; }
                case 16:
                    iA3 = i3 + i0;
                    arg4 = ((Object[]) arg1)[iA3];
                    ((Object[]) arg2)[i0] = arg4;
                    i0 = i0 + 1;
                    block = 15; continue;
                case 17:
                    return arg2;
            }
        }
    }

    /** isInFrameworkSpace(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Z */
    public static int isInFrameworkSpace(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA1 != 0) { block = 6; continue; }
                case 1:
                    arg2 = "org.apache.log4j.Category";
                    iA1 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA1 != 0) { block = 6; continue; }
                case 2:
                    arg2 = "org.slf4j.Logger";
                    iA1 = ((api.java.lang.String) arg1).startsWith(arg2);
                    if (iA1 != 0) { block = 6; continue; }
                case 3:
                    iA0 = api.ch.qos.logback.classic.spi.CallerData.isInFrameworkSpaceList(arg1, arg3);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 6:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** isInFrameworkSpaceList(Ljava/lang/String;Ljava/util/List;)Z */
    public static int isInFrameworkSpaceList(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = ((api.java.lang.String) arg1).startsWith(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    return i0;
            }
        }
    }

    /** naInstance()Ljava/lang/StackTraceElement; */
    public static Object naInstance() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.java.lang.StackTraceElement.$allocate();
        o1 = "?";
        i2 = -1;
        ((api.java.lang.StackTraceElement) o0).$init(o1, o1, o1, i2);
        return o0;
    }
}
