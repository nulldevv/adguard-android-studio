package lowered.androidx.constraintlayout.core.parser;

/** CLParser.java (androidx.constraintlayout.core.parser.CLParser) */
public final class CLParser {
    public static boolean DEBUG;
    public boolean hasComment;
    public int lineNumber;
    public String mContent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.parser.CLParser) self).hasComment = i0;
        ((api.androidx.constraintlayout.core.parser.CLParser) self).mContent = arg1;
        return;
    }

    /** createElement(Landroidx/constraintlayout/core/parser/CLElement;ILandroidx/constraintlayout/core/parser/CLParser$TYPE;Z[C)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object createElement(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA3 = 0, iA5 = 0;
        long lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.parser.CLParser.DEBUG;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "CREATE ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    o2 = " at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((char[]) arg5)[arg2];
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParser$1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 0;
                    o0 = null;
                    switch (iA3) {
                        case 1: block = 10; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                    }
                case 3:
                    arg3 = o0;
                    block = 11; continue;
                case 4:
                    arg3 = api.androidx.constraintlayout.core.parser.CLToken.allocate(arg5);
                    block = 11; continue;
                case 5:
                    arg3 = api.androidx.constraintlayout.core.parser.CLKey.allocate(arg5);
                    block = 11; continue;
                case 6:
                    arg3 = api.androidx.constraintlayout.core.parser.CLNumber.allocate(arg5);
                    block = 11; continue;
                case 7:
                    arg3 = api.androidx.constraintlayout.core.parser.CLString.allocate(arg5);
                    block = 11; continue;
                case 8:
                    arg3 = api.androidx.constraintlayout.core.parser.CLArray.allocate(arg5);
                case 9:
                    arg2 = arg2 + 1;
                    block = 11; continue;
                case 10:
                    arg3 = api.androidx.constraintlayout.core.parser.CLObject.allocate(arg5);
                    block = 9; continue;
                case 11:
                    if (arg3 != null) { block = 13; continue; }
                case 12:
                    return o0;
                case 13:
                    iA5 = ((api.androidx.constraintlayout.core.parser.CLParser) self).lineNumber;
                    ((api.androidx.constraintlayout.core.parser.CLElement) arg3).setLine(iA5);
                    if (arg4 == 0) { block = 15; continue; }
                case 14:
                    lA4 = (long) arg2;
                    ((api.androidx.constraintlayout.core.parser.CLElement) arg3).setStart(lA4);
                case 15:
                    arg2 = (arg1 instanceof api.androidx.constraintlayout.core.parser.CLContainer ? 1 : 0);
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.parser.CLContainer.class);
                    ((api.androidx.constraintlayout.core.parser.CLElement) arg3).setContainer(arg1);
                case 17:
                    return arg3;
            }
        }
    }

    /** getNextJsonElement(ICLandroidx/constraintlayout/core/parser/CLElement;[C)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object getNextJsonElement(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA4 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    if (arg2 == i0) { block = 27; continue; }
                case 1:
                    i0 = 10;
                    if (arg2 == i0) { block = 27; continue; }
                case 2:
                    i0 = 13;
                    if (arg2 == i0) { block = 27; continue; }
                case 3:
                    i0 = 32;
                    if (arg2 == i0) { block = 27; continue; }
                case 4:
                    i0 = 34;
                    if (arg2 == i0) { block = 24; continue; }
                case 5:
                    i0 = 39;
                    if (arg2 == i0) { block = 24; continue; }
                case 6:
                    i0 = 91;
                    if (arg2 == i0) { block = 23; continue; }
                case 7:
                    i0 = 93;
                    if (arg2 == i0) { block = 22; continue; }
                case 8:
                    i0 = 123;
                    if (arg2 == i0) { block = 21; continue; }
                case 9:
                    i0 = 125;
                    if (arg2 == i0) { block = 22; continue; }
                case 10:
                    switch (arg2) {
                        case 43: block = 20; continue;
                        case 44: block = 27; continue;
                        case 45: block = 20; continue;
                        case 46: block = 20; continue;
                        case 47: block = 17; continue;
                        case 48: block = 20; continue;
                        case 49: block = 20; continue;
                        case 50: block = 20; continue;
                        case 51: block = 20; continue;
                        case 52: block = 20; continue;
                        case 53: block = 20; continue;
                        case 54: block = 20; continue;
                        case 55: block = 20; continue;
                        case 56: block = 20; continue;
                        case 57: block = 20; continue;
                        case 58: block = 27; continue;
                    }
                case 11:
                    i0 = (arg3 instanceof api.androidx.constraintlayout.core.parser.CLContainer ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    i0 = (arg3 instanceof api.androidx.constraintlayout.core.parser.CLObject ? 1 : 0);
                    if (i0 != 0) { block = 16; continue; }
                case 13:
                    o4 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.TOKEN;
                    i5 = 1;
                    o1 = self;
                    o2 = arg3;
                    i3 = arg1;
                    o6 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o1).createElement(o2, i3, o4, i5, o6);
                    arg4 = arg3;
                    arg4 = bridge.Runtime.cast(arg4, api.androidx.constraintlayout.core.parser.CLToken.class);
                    l0 = (long) arg1;
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLToken) arg4).validate(arg2, l0);
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    block = 27; continue;
                case 15:
                    oA1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "incorrect token <";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$3(arg2);
                    oA2 = "> at line ";
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    arg2 = ((api.androidx.constraintlayout.core.parser.CLParser) self).lineNumber;
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) oA1).$init(oA2, arg4);
                    throw (Throwable) oA1;
                case 16:
                    o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.KEY;
                    i4 = 1;
                    o0 = self;
                    o1 = arg3;
                    i2 = arg1;
                    o5 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).createElement(o1, i2, o3, i4, o5);
                    block = 27; continue;
                case 17:
                    arg2 = 1;
                    arg1 = arg1 + arg2;
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    if (arg1 >= i0) { block = 27; continue; }
                case 18:
                    arg1 = ((char[]) arg4)[arg1];
                    iA4 = 47;
                    if (arg1 != iA4) { block = 27; continue; }
                case 19:
                    ((api.androidx.constraintlayout.core.parser.CLParser) self).hasComment = arg2;
                    block = 27; continue;
                case 20:
                    o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.NUMBER;
                    i4 = 1;
                    o0 = self;
                    o1 = arg3;
                    i2 = arg1;
                    o5 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).createElement(o1, i2, o3, i4, o5);
                    block = 27; continue;
                case 21:
                    o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.OBJECT;
                    i4 = 1;
                    o0 = self;
                    o1 = arg3;
                    i2 = arg1;
                    o5 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).createElement(o1, i2, o3, i4, o5);
                    block = 27; continue;
                case 22:
                    arg2 = arg1 + -1;
                    l0 = (long) arg2;
                    ((api.androidx.constraintlayout.core.parser.CLElement) arg3).setEnd(l0);
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLElement) arg3).getContainer();
                    lA1 = (long) arg1;
                    ((api.androidx.constraintlayout.core.parser.CLElement) arg3).setEnd(lA1);
                    block = 27; continue;
                case 23:
                    o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.ARRAY;
                    i4 = 1;
                    o0 = self;
                    o1 = arg3;
                    i2 = arg1;
                    o5 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).createElement(o1, i2, o3, i4, o5);
                    block = 27; continue;
                case 24:
                    arg2 = (arg3 instanceof api.androidx.constraintlayout.core.parser.CLObject ? 1 : 0);
                    if (arg2 == 0) { block = 26; continue; }
                case 25:
                    o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.KEY;
                    i4 = 1;
                    o0 = self;
                    o1 = arg3;
                    i2 = arg1;
                    o5 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).createElement(o1, i2, o3, i4, o5);
                    block = 27; continue;
                case 26:
                    o3 = api.androidx.constraintlayout.core.parser.CLParser$TYPE.STRING;
                    i4 = 1;
                    o0 = self;
                    o1 = arg3;
                    i2 = arg1;
                    o5 = arg4;
                    arg3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).createElement(o1, i2, o3, i4, o5);
                case 27:
                    return arg3;
            }
        }
    }

    /** parse(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLObject; */
    public static Object parse(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLParser.$allocate();
        ((api.androidx.constraintlayout.core.parser.CLParser) o0).$init(arg1);
        arg1 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).parse();
        return arg1;
    }

    /** parse()Landroidx/constraintlayout/core/parser/CLObject; */
    public static Object parse$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0;
        long l3 = 0L, l4 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).mContent;
                    o1 = ((api.java.lang.String) o1).toCharArray();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 1;
                    ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber = i3;
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 1:
                    i6 = 10;
                    i7 = -1;
                    if (i5 >= i2) { block = 7; continue; }
                case 2:
                    i8 = ((char[]) o1)[i5];
                    i9 = 123;
                    if (i8 != i9) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    if (i8 != i6) { block = 6; continue; }
                case 5:
                    i6 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber;
                    i6 = i6 + i3;
                    ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber = i6;
                case 6:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 7:
                    i5 = i7;
                case 8:
                    if (i5 == i7) { block = 68; continue; }
                case 9:
                    o7 = api.androidx.constraintlayout.core.parser.CLObject.allocate(o1);
                    i8 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o7).setLine(i8);
                    l8 = (long) i5;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o7).setStart(l8);
                    i5 = i5 + i3;
                    o8 = o7;
                case 10:
                    if (i5 >= i2) { block = 59; continue; }
                case 11:
                    i9 = ((char[]) o1)[i5];
                    if (i9 != i6) { block = 13; continue; }
                case 12:
                    i10 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber;
                    i10 = i10 + i3;
                    ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber = i10;
                case 13:
                    i10 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).hasComment;
                    if (i10 == 0) { block = 16; continue; }
                case 14:
                    if (i9 != i6) { block = 58; continue; }
                case 15:
                    ((api.androidx.constraintlayout.core.parser.CLParser) o0).hasComment = i4;
                case 16:
                    if (o8 != null) { block = 18; continue; }
                case 17:
                    block = 59; continue;
                case 18:
                    i10 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).isDone();
                    if (i10 == 0) { block = 20; continue; }
                case 19:
                    o8 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).getNextJsonElement(i5, i9, o8, o1);
                    block = 54; continue;
                case 20:
                    i10 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLObject ? 1 : 0);
                    i11 = 125;
                    if (i10 == 0) { block = 24; continue; }
                case 21:
                    if (i9 != i11) { block = 23; continue; }
                case 22:
                    i9 = i5 + -1;
                    l9 = (long) i9;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l9);
                    block = 54; continue;
                case 23:
                    o8 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).getNextJsonElement(i5, i9, o8, o1);
                    block = 54; continue;
                case 24:
                    i10 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLArray ? 1 : 0);
                    i12 = 93;
                    if (i10 == 0) { block = 28; continue; }
                case 25:
                    if (i9 != i12) { block = 27; continue; }
                case 26:
                    i9 = i5 + -1;
                    l9 = (long) i9;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l9);
                    block = 54; continue;
                case 27:
                    o8 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).getNextJsonElement(i5, i9, o8, o1);
                    block = 54; continue;
                case 28:
                    i10 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLString ? 1 : 0);
                    l13 = 1L;
                    if (i10 == 0) { block = 31; continue; }
                case 29:
                    l10 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).start;
                    i12 = (int) l10;
                    i12 = ((char[]) o1)[i12];
                    if (i12 != i9) { block = 54; continue; }
                case 30:
                    l10 = l10 + l13;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setStart(l10);
                    i9 = i5 + -1;
                    l9 = (long) i9;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l9);
                    block = 54; continue;
                case 31:
                    i15 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLToken ? 1 : 0);
                    if (i15 == 0) { block = 35; continue; }
                case 32:
                    o15 = o8;
                    o15 = bridge.Runtime.cast(o15, api.androidx.constraintlayout.core.parser.CLToken.class);
                    l3 = (long) i5;
                    i3 = ((api.androidx.constraintlayout.core.parser.CLToken) o15).validate(i9, l3);
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "parsing incorrect token ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.constraintlayout.core.parser.CLElement) o15).content();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = " at line ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.androidx.constraintlayout.core.parser.CLParser) o0).lineNumber;
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(o2, o15);
                    throw (Throwable) o1;
                case 35:
                    i3 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLKey ? 1 : 0);
                    if (i3 != 0) { block = 37; continue; }
                case 36:
                    if (i10 == 0) { block = 41; continue; }
                case 37:
                    l3 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).start;
                    i10 = (int) l3;
                    i10 = ((char[]) o1)[i10];
                    i15 = 39;
                    if (i10 == i15) { block = 39; continue; }
                case 38:
                    i15 = 34;
                    if (i10 != i15) { block = 41; continue; }
                case 39:
                    if (i10 != i9) { block = 41; continue; }
                case 40:
                    l3 = l3 + l13;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setStart(l3);
                    i3 = i5 + -1;
                    l3 = (long) i3;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l3);
                case 41:
                    i3 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).isDone();
                    if (i3 != 0) { block = 54; continue; }
                case 42:
                    if (i9 == i11) { block = 50; continue; }
                case 43:
                    if (i9 == i12) { block = 50; continue; }
                case 44:
                    i3 = 44;
                    if (i9 == i3) { block = 50; continue; }
                case 45:
                    i3 = 32;
                    if (i9 == i3) { block = 50; continue; }
                case 46:
                    i3 = 9;
                    if (i9 == i3) { block = 50; continue; }
                case 47:
                    i3 = 13;
                    if (i9 == i3) { block = 50; continue; }
                case 48:
                    if (i9 == i6) { block = 50; continue; }
                case 49:
                    i3 = 58;
                    if (i9 != i3) { block = 54; continue; }
                case 50:
                    i3 = i5 + -1;
                    l3 = (long) i3;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l3);
                    if (i9 == i11) { block = 52; continue; }
                case 51:
                    if (i9 != i12) { block = 54; continue; }
                case 52:
                    o8 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).getContainer();
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l3);
                    i9 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLKey ? 1 : 0);
                    if (i9 == 0) { block = 54; continue; }
                case 53:
                    o8 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).getContainer();
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l3);
                case 54:
                    i3 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).isDone();
                    if (i3 == 0) { block = 58; continue; }
                case 55:
                    i3 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLKey ? 1 : 0);
                    if (i3 == 0) { block = 57; continue; }
                case 56:
                    o3 = o8;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o3 = ((api.androidx.constraintlayout.core.parser.CLContainer) o3).mElements;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (i3 <= 0) { block = 58; continue; }
                case 57:
                    o8 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).getContainer();
                case 58:
                    i5 = i5 + 1;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    block = 10; continue;
                case 59:
                    if (o8 == null) { block = 65; continue; }
                case 60:
                    i1 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).isDone();
                    if (i1 != 0) { block = 65; continue; }
                case 61:
                    i1 = (o8 instanceof api.androidx.constraintlayout.core.parser.CLString ? 1 : 0);
                    if (i1 == 0) { block = 63; continue; }
                case 62:
                    l3 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).start;
                    i1 = (int) l3;
                    i3 = 1;
                    i1 = i1 + i3;
                    l4 = (long) i1;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setStart(l4);
                    block = 64; continue;
                case 63:
                    i3 = 1;
                case 64:
                    i1 = i2 + -1;
                    l4 = (long) i1;
                    ((api.androidx.constraintlayout.core.parser.CLElement) o8).setEnd(l4);
                    o8 = ((api.androidx.constraintlayout.core.parser.CLElement) o8).getContainer();
                    block = 59; continue;
                case 65:
                    i1 = api.androidx.constraintlayout.core.parser.CLParser.DEBUG;
                    if (i1 == 0) { block = 67; continue; }
                case 66:
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Root: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.constraintlayout.core.parser.CLObject) o7).toJSON();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
                case 67:
                    return o7;
                case 68:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = "invalid json content";
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(o2, o3);
                    throw (Throwable) o1;
            }
        }
    }
}
