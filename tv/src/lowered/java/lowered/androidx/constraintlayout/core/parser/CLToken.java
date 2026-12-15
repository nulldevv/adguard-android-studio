package lowered.androidx.constraintlayout.core.parser;

/** CLToken.java (androidx.constraintlayout.core.parser.CLToken) */
public final class CLToken {
    public int index;
    /** [C */
    public char[] tokenFalse;
    /** [C */
    public char[] tokenNull;
    /** [C */
    public char[] tokenTrue;
    /** Landroidx/constraintlayout/core/parser/CLToken$Type; */
    public Object type;

    /** <init>([C)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.core.parser.CLElement) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.core.parser.CLToken) self).index = iA1;
        arg1 = api.androidx.constraintlayout.core.parser.CLToken$Type.UNKNOWN;
        ((api.androidx.constraintlayout.core.parser.CLToken) self).type = arg1;
        arg1 = "true";
        arg1 = ((api.java.lang.String) arg1).toCharArray();
        ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenTrue = arg1;
        arg1 = "false";
        arg1 = ((api.java.lang.String) arg1).toCharArray();
        ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenFalse = arg1;
        arg1 = "null";
        arg1 = ((api.java.lang.String) arg1).toCharArray();
        ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenNull = arg1;
        return;
    }

    /** allocate([C)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object allocate(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLToken.$allocate();
        ((api.androidx.constraintlayout.core.parser.CLToken) o0).$init(arg1);
        return o0;
    }

    /** getBoolean()Z */
    public static int getBoolean(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLToken) self).type;
                    o1 = api.androidx.constraintlayout.core.parser.CLToken$Type.TRUE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    o1 = api.androidx.constraintlayout.core.parser.CLToken$Type.FALSE;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "this token is not a boolean: <";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ">";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(o1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getType()Landroidx/constraintlayout/core/parser/CLToken$Type; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.parser.CLToken) self).type;
        return o0;
    }

    /** isNull()Z */
    public static int isNull(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLToken) self).type;
                    o1 = api.androidx.constraintlayout.core.parser.CLToken$Type.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "this token is not a null: <";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ">";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(o1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** toFormattedJSON(II)Ljava/lang/String; */
    public static Object toFormattedJSON(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) oA2).$init();
        ((api.androidx.constraintlayout.core.parser.CLElement) self).addIndent(oA2, arg1);
        oA1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
        ((api.java.lang.StringBuilder) oA2).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
        return oA1;
    }

    /** toJSON()Ljava/lang/String; */
    public static Object toJSON(Object self) throws Throwable {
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
                    o1 = "<";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ">";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
                    return o0;
            }
        }
    }

    /** validate(CJ)Z */
    public static int validate(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.parser.CLToken$1.$SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type;
                    o1 = ((api.androidx.constraintlayout.core.parser.CLToken) self).type;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 22; continue; }
                case 1:
                    i3 = 2;
                    if (i0 == i3) { block = 17; continue; }
                case 2:
                    i3 = 3;
                    if (i0 == i3) { block = 12; continue; }
                case 3:
                    iA2 = 4;
                    if (i0 == iA2) { block = 5; continue; }
                case 4:
                    block = 27; continue;
                case 5:
                    oA2 = ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenTrue;
                    iA3 = ((api.androidx.constraintlayout.core.parser.CLToken) self).index;
                    iA2 = ((char[]) oA2)[iA3];
                    if (iA2 != arg1) { block = 8; continue; }
                case 6:
                    oA1 = api.androidx.constraintlayout.core.parser.CLToken$Type.TRUE;
                    ((api.androidx.constraintlayout.core.parser.CLToken) self).type = oA1;
                case 7:
                    i2 = i1;
                    block = 27; continue;
                case 8:
                    oA2 = ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenFalse;
                    iA2 = ((char[]) oA2)[iA3];
                    if (iA2 != arg1) { block = 10; continue; }
                case 9:
                    oA1 = api.androidx.constraintlayout.core.parser.CLToken$Type.FALSE;
                    ((api.androidx.constraintlayout.core.parser.CLToken) self).type = oA1;
                    block = 7; continue;
                case 10:
                    oA2 = ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenNull;
                    iA2 = ((char[]) oA2)[iA3];
                    if (iA2 != arg1) { block = 27; continue; }
                case 11:
                    oA1 = api.androidx.constraintlayout.core.parser.CLToken$Type.NULL;
                    ((api.androidx.constraintlayout.core.parser.CLToken) self).type = oA1;
                    block = 7; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenNull;
                    i3 = ((api.androidx.constraintlayout.core.parser.CLToken) self).index;
                    i4 = ((char[]) o0)[i3];
                    if (i4 != arg1) { block = 14; continue; }
                case 13:
                    i2 = i1;
                case 14:
                    if (i2 == 0) { block = 27; continue; }
                case 15:
                    i3 = i3 + i1;
                    arg1 = java.lang.reflect.Array.getLength(o0);
                    if (i3 != arg1) { block = 27; continue; }
                case 16:
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).setEnd(arg2);
                    block = 27; continue;
                case 17:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenFalse;
                    i3 = ((api.androidx.constraintlayout.core.parser.CLToken) self).index;
                    i4 = ((char[]) o0)[i3];
                    if (i4 != arg1) { block = 19; continue; }
                case 18:
                    i2 = i1;
                case 19:
                    if (i2 == 0) { block = 27; continue; }
                case 20:
                    i3 = i3 + i1;
                    arg1 = java.lang.reflect.Array.getLength(o0);
                    if (i3 != arg1) { block = 27; continue; }
                case 21:
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).setEnd(arg2);
                    block = 27; continue;
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLToken) self).tokenTrue;
                    i3 = ((api.androidx.constraintlayout.core.parser.CLToken) self).index;
                    i4 = ((char[]) o0)[i3];
                    if (i4 != arg1) { block = 24; continue; }
                case 23:
                    i2 = i1;
                case 24:
                    if (i2 == 0) { block = 27; continue; }
                case 25:
                    i3 = i3 + i1;
                    arg1 = java.lang.reflect.Array.getLength(o0);
                    if (i3 != arg1) { block = 27; continue; }
                case 26:
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).setEnd(arg2);
                case 27:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLToken) self).index;
                    arg1 = arg1 + i1;
                    ((api.androidx.constraintlayout.core.parser.CLToken) self).index = arg1;
                    return i2;
            }
        }
    }
}
