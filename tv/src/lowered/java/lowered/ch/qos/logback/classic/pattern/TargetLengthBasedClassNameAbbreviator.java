package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator */
public final class TargetLengthBasedClassNameAbbreviator {
    public int targetLength;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator) self).targetLength = arg1;
        return;
    }

    /** computeDotIndexes(Ljava/lang/String;[I)I */
    public static int computeDotIndexes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 46;
                    i0 = ((api.java.lang.String) arg1).indexOf(i2, i0);
                    i2 = -1;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = 16;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    ((int[]) arg2)[i1] = i0;
                    i1 = i1 + 1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 4:
                    return i1;
            }
        }
    }

    /** printArray(Ljava/lang/String;[I)V */
    public static void printArray(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) o0).print(arg1);
                    iA0 = 0;
                    arg1 = null;
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA0 >= i0) { block = 6; continue; }
                case 2:
                    o0 = api.java.lang.System.out;
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((int[]) arg2)[iA0];
                    ((api.java.io.PrintStream) o0).print(i1);
                    block = 5; continue;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((int[]) arg2)[iA0];
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).print(o1);
                case 5:
                    iA0 = iA0 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) arg1).println();
                    return;
            }
        }
    }

    /** abbreviate(Ljava/lang/String;)Ljava/lang/String; */
    public static Object abbreviate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator) self).targetLength;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = ((api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator) self).targetLength;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    i1 = 16;
                    o1 = new int[i1];
                    i2 = 17;
                    o2 = new int[i2];
                    i3 = api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator.computeDotIndexes(arg1, o1);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    ((api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator) self).computeLengthArray(arg1, o1, o2, i3);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 6:
                    if (i5 > i3) { block = 12; continue; }
                case 7:
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    i6 = ((int[]) o2)[i5];
                    i6 = i6 + -1;
                    o6 = ((api.java.lang.String) arg1).substring(i4, i6);
                case 9:
                    ((api.java.lang.StringBuilder) o0).append(o6);
                    block = 11; continue;
                case 10:
                    i6 = i5 + -1;
                    i6 = ((int[]) o1)[i6];
                    i7 = ((int[]) o2)[i5];
                    i7 = i7 + i6;
                    o6 = ((api.java.lang.String) arg1).substring(i6, i7);
                    block = 9; continue;
                case 11:
                    i5 = i5 + 1;
                    block = 6; continue;
                case 12:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Class name may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** computeLengthArray(Ljava/lang/String;[I[II)V */
    public static void computeLengthArray(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator) self).targetLength;
                    i0 = i0 - i1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg4) { block = 11; continue; }
                case 2:
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    i2 = i1 + -1;
                    i2 = ((int[]) arg2)[i2];
                    block = 5; continue;
                case 4:
                    i2 = -1;
                case 5:
                    i3 = ((int[]) arg2)[i1];
                    i3 = i3 - i2;
                    i2 = 1;
                    i3 = i3 - i2;
                    if (i0 <= 0) { block = 9; continue; }
                case 6:
                    if (i3 >= i2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i4 = i2;
                    block = 10; continue;
                case 9:
                    i4 = i3;
                case 10:
                    i3 = i3 - i4;
                    i0 = i0 - i3;
                    i4 = i4 + i2;
                    ((int[]) arg3)[i1] = i4;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 11:
                    i0 = arg4 + -1;
                    iA1 = ((api.java.lang.String) arg1).length();
                    iA2 = ((int[]) arg2)[i0];
                    iA1 = iA1 - iA2;
                    ((int[]) arg3)[arg4] = iA1;
                    return;
            }
        }
    }
}
