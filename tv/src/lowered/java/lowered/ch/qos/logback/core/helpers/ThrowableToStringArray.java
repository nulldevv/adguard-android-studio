package lowered.ch.qos.logback.core.helpers;

/** ch.qos.logback.core.helpers.ThrowableToStringArray */
public final class ThrowableToStringArray {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** convert(Ljava/lang/Throwable;)[Ljava/lang/String; */
    public static Object convert(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.java.util.LinkedList.$allocate();
        ((api.java.util.LinkedList) o0).$init();
        i1 = 0;
        o1 = null;
        api.ch.qos.logback.core.helpers.ThrowableToStringArray.extract(o0, arg1, o1);
        iA0 = 0;
        arg1 = null;
        arg1 = new api.java.lang.String[iA0];
        arg1 = ((api.java.util.List) o0).toArray(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        return arg1;
    }

    /** extract(Ljava/util/List;Ljava/lang/Throwable;[Ljava/lang/StackTraceElement;)V */
    public static void extract(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg2).getStackTrace();
                    i1 = api.ch.qos.logback.core.helpers.ThrowableToStringArray.findNumberOfCommonFrames(o0, arg3);
                    arg3 = api.ch.qos.logback.core.helpers.ThrowableToStringArray.formatFirstLine(arg2, arg3);
                    ((api.java.util.List) arg1).add(arg3);
                    iA2 = 0;
                    arg3 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - i1;
                    if (iA2 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "\tat ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((Object[]) o0)[iA2];
                    o3 = ((api.java.lang.StackTraceElement) o3).$toString();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.util.List) arg1).add(o2);
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o2 = "\t... ";
                    ((api.java.lang.StringBuilder) arg3).append(o2);
                    ((api.java.lang.StringBuilder) arg3).append(i1);
                    o1 = " common frames omitted";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.util.List) arg1).add(arg3);
                case 5:
                    arg2 = ((api.java.lang.Throwable) arg2).getCause();
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    api.ch.qos.logback.core.helpers.ThrowableToStringArray.extract(arg1, arg2, o0);
                case 7:
                    return;
            }
        }
    }

    /** findNumberOfCommonFrames([Ljava/lang/StackTraceElement;[Ljava/lang/StackTraceElement;)I */
    public static int findNumberOfCommonFrames(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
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
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 + -1;
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i2 + -1;
                case 3:
                    if (i1 < 0) { block = 7; continue; }
                case 4:
                    if (i2 < 0) { block = 7; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i1];
                    o4 = ((Object[]) arg2)[i2];
                    i3 = ((api.java.lang.StackTraceElement) o3).$equals(o4);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i0 = i0 + 1;
                    i1 = i1 + -1;
                    i2 = i2 + -1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** formatFirstLine(Ljava/lang/Throwable;[Ljava/lang/StackTraceElement;)Ljava/lang/String; */
    public static Object formatFirstLine(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = "Caused by: ";
                    block = 3; continue;
                case 2:
                    arg2 = "";
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.Object) arg1).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.java.lang.Throwable) arg1).getMessage();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    return arg2;
            }
        }
    }
}
