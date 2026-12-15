package lowered.androidx.constraintlayout.core.parser;

/** CLElement.java (androidx.constraintlayout.core.parser.CLElement) */
public final class CLElement {
    public static int BASE_INDENT;
    public static int MAX_LINE;
    public long end;
    public int line;
    /** Landroidx/constraintlayout/core/parser/CLContainer; */
    public Object mContainer;
    /** [C */
    public char[] mContent;
    public long start;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>([C)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = -1L;
        ((api.androidx.constraintlayout.core.parser.CLElement) self).start = l0;
        l0 = 9223372036854775807L;
        ((api.androidx.constraintlayout.core.parser.CLElement) self).end = l0;
        ((api.androidx.constraintlayout.core.parser.CLElement) self).mContent = arg1;
        return;
    }

    /** addIndent(Ljava/lang/StringBuilder;I)V */
    public static void addIndent(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    i1 = 32;
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** content()Ljava/lang/String; */
    public static Object content(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).mContent;
                    ((api.java.lang.String) o0).$init(o1);
                    l1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    l3 = 9223372036854775807L;
                    i3 = Long.compare(l1, l3);
                    if (i3 == 0) { block = 4; continue; }
                case 1:
                    l3 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    i5 = Long.compare(l1, l3);
                    if (i5 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = (int) l3;
                    i1 = (int) l1;
                    i1 = i1 + 1;
                    o0 = ((api.java.lang.String) o0).substring(i3, i1);
                    return o0;
                case 4:
                    l1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    i3 = (int) l1;
                    i1 = (int) l1;
                    i1 = i1 + 1;
                    o0 = ((api.java.lang.String) o0).substring(i3, i1);
                    return o0;
            }
        }
    }

    /** getContainer()Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).mContainer;
        return o0;
    }

    /** getDebugName()Ljava/lang/String; */
    public static Object getDebugName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.parser.CLParser.DEBUG;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).getStrClass();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " -> ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 2:
                    o0 = "";
                    return o0;
            }
        }
    }

    /** getEnd()J */
    public static long getEnd(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
        return l0;
    }

    /** getFloat()F */
    public static float getFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (self instanceof api.androidx.constraintlayout.core.parser.CLNumber ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLNumber.class);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) o0).getFloat());
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = 0x7fc00000;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getInt()I */
    public static int getInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (self instanceof api.androidx.constraintlayout.core.parser.CLNumber ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLNumber.class);
                    i0 = ((api.androidx.constraintlayout.core.parser.CLNumber) o0).getInt();
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getLine()I */
    public static int getLine(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).line;
        return i0;
    }

    /** getStart()J */
    public static long getStart(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
        return l0;
    }

    /** getStrClass()Ljava/lang/String; */
    public static Object getStrClass(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).$toString();
        i1 = 46;
        i1 = ((api.java.lang.String) o0).lastIndexOf(i1);
        i1 = i1 + 1;
        o0 = ((api.java.lang.String) o0).substring(i1);
        return o0;
    }

    /** isDone()Z */
    public static int isDone(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    l2 = 9223372036854775807L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** notStarted()Z */
    public static int notStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** setContainer(Landroidx/constraintlayout/core/parser/CLContainer;)V */
    public static void setContainer(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.parser.CLElement) self).mContainer = arg1;
        return;
    }

    /** setEnd(J)V */
    public static void setEnd(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    l2 = 9223372036854775807L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).end = arg1;
                    iA1 = api.androidx.constraintlayout.core.parser.CLParser.DEBUG;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.System.out;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "closing ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    i0 = ((api.java.lang.Object) self).$hashCode();
                    ((api.java.lang.StringBuilder) oA2).append(i0);
                    o0 = " -> ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append$2(self);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.io.PrintStream) oA1).println(oA2);
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).mContainer;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.parser.CLContainer) oA1).add(self);
                case 6:
                    return;
            }
        }
    }

    /** setLine(I)V */
    public static void setLine(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.parser.CLElement) self).line = arg1;
        return;
    }

    /** setStart(J)V */
    public static void setStart(Object self, long arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.parser.CLElement) self).start = arg1;
        return;
    }

    /** toFormattedJSON(II)Ljava/lang/String; */
    public static Object toFormattedJSON(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = "";
        return oA1;
    }

    /** toJSON()Ljava/lang/String; */
    public static Object toJSON(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    l2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 4; continue; }
                case 1:
                    l0 = 9223372036854775807L;
                    i0 = Long.compare(l2, l0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).mContent;
                    ((api.java.lang.String) o0).$init(o1);
                    l1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    i1 = (int) l1;
                    l2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    i2 = (int) l2;
                    i2 = i2 + 1;
                    o0 = ((api.java.lang.String) o0).substring(i1, i2);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).getStrClass();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    l2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    ((api.java.lang.StringBuilder) o1).append(l2);
                    o2 = " : ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    l2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    ((api.java.lang.StringBuilder) o1).append(l2);
                    o2 = ") <<";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ">>";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " (INVALID, ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).start;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = "-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).end;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
