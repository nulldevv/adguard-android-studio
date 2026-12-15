package lowered.j8;

/** LinkReferenceDefinitionParser.java (j8.o) */
public final class LinkReferenceDefinitionParser {
    /** Lj8/o$b; */
    public Object a;
    /** Ljava/lang/StringBuilder; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/lang/StringBuilder; */
    public Object d;
    public String e;
    public String f;
    public char g;
    /** Ljava/lang/StringBuilder; */
    public Object h;
    public boolean i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.j8.LinkReferenceDefinitionParser$b.START_DEFINITION;
        ((api.j8.LinkReferenceDefinitionParser) self).a = o0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.j8.LinkReferenceDefinitionParser) self).b = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.j8.LinkReferenceDefinitionParser) self).c = o0;
        i0 = 0;
        o0 = null;
        ((api.j8.LinkReferenceDefinitionParser) self).i = i0;
        return;
    }

    /** a(Ljava/lang/CharSequence;I)I */
    public static int a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg2 = api.l8.Parsing.m(arg1, arg2, i0);
                    i0 = api.l8.LinkScanner.a(arg1, arg2);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i3 = 60;
                    i4 = 1;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    arg2 = arg2 + i4;
                    i2 = i0 + -1;
                    oA2 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, i2);
                    oA2 = ((api.java.lang.CharSequence) oA2).$toString();
                    block = 5; continue;
                case 4:
                    oA2 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, i0);
                    oA2 = ((api.java.lang.CharSequence) oA2).$toString();
                case 5:
                    ((api.j8.LinkReferenceDefinitionParser) self).f = oA2;
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    arg2 = api.l8.Parsing.m(arg1, i0, arg2);
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 < iA1) { block = 7; continue; }
                case 6:
                    ((api.j8.LinkReferenceDefinitionParser) self).i = i4;
                    arg1 = ((api.j8.LinkReferenceDefinitionParser) self).b;
                    i0 = 0;
                    o0 = null;
                    ((api.java.lang.StringBuilder) arg1).setLength(i0);
                    block = 9; continue;
                case 7:
                    if (arg2 != i0) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    arg1 = api.j8.LinkReferenceDefinitionParser$b.START_TITLE;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = arg1;
                    return arg2;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).i;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.j8.LinkReferenceDefinitionParser) self).f;
                    o0 = api.l8.Escaping.e(o0);
                    o1 = ((api.j8.LinkReferenceDefinitionParser) self).h;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.l8.Escaping.e(o1);
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o3 = ((api.j8.LinkReferenceDefinitionParser) self).c;
                    o4 = api.m8.LinkReferenceDefinition.$allocate();
                    o5 = ((api.j8.LinkReferenceDefinitionParser) self).e;
                    ((api.m8.LinkReferenceDefinition) o4).$init(o5, o0, o1);
                    ((api.java.util.List) o3).add(o4);
                    ((api.j8.LinkReferenceDefinitionParser) self).d = o2;
                    i0 = 0;
                    o0 = null;
                    ((api.j8.LinkReferenceDefinitionParser) self).i = i0;
                    ((api.j8.LinkReferenceDefinitionParser) self).e = o2;
                    ((api.j8.LinkReferenceDefinitionParser) self).f = o2;
                    ((api.j8.LinkReferenceDefinitionParser) self).h = o2;
                    return;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        ((api.j8.LinkReferenceDefinitionParser) self).b();
        o0 = ((api.j8.LinkReferenceDefinitionParser) self).c;
        return o0;
    }

    /** d()Ljava/lang/CharSequence; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.LinkReferenceDefinitionParser) self).b;
        return o0;
    }

    /** e(Ljava/lang/CharSequence;I)I */
    public static int e(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l8.LinkScanner.c(arg1, arg2);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.j8.LinkReferenceDefinitionParser) self).d;
                    ((api.java.lang.StringBuilder) o2).append$2(arg1, arg2, i0);
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 < arg2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.j8.LinkReferenceDefinitionParser) self).d;
                    arg2 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    return i0;
                case 4:
                    arg2 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i2 = 93;
                    if (arg2 != i2) { block = 13; continue; }
                case 5:
                    arg2 = i0 + 1;
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i2) { block = 13; continue; }
                case 6:
                    arg2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = 58;
                    if (arg2 == i2) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    oA2 = ((api.j8.LinkReferenceDefinitionParser) self).d;
                    arg2 = ((api.java.lang.StringBuilder) oA2).length();
                    i2 = 999;
                    if (arg2 <= i2) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    oA2 = ((api.j8.LinkReferenceDefinitionParser) self).d;
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.l8.Escaping.b(oA2);
                    i2 = ((api.java.lang.String) oA2).isEmpty();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    ((api.j8.LinkReferenceDefinitionParser) self).e = oA2;
                    oA2 = api.j8.LinkReferenceDefinitionParser$b.DESTINATION;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = oA2;
                    i0 = i0 + 2;
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    iA1 = api.l8.Parsing.m(arg1, i0, arg2);
                    return iA1;
                case 13:
                    return i1;
            }
        }
    }

    /** f(Ljava/lang/CharSequence;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.LinkReferenceDefinitionParser) self).b;
                    i0 = ((api.java.lang.StringBuilder) o0).length();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.j8.LinkReferenceDefinitionParser) self).b;
                    i1 = 10;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                case 2:
                    o0 = ((api.j8.LinkReferenceDefinitionParser) self).b;
                    ((api.java.lang.StringBuilder) o0).append$3(arg1);
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 >= i1) { block = 13; continue; }
                case 4:
                    o1 = api.j8.LinkReferenceDefinitionParser$a.a;
                    o2 = ((api.j8.LinkReferenceDefinitionParser) self).a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    switch (i1) {
                        case 1: block = 13; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 7; continue;
                        case 6: block = 6; continue;
                    }
                case 5:
                    block = 11; continue;
                case 6:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).i(arg1, i0);
                    block = 11; continue;
                case 7:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).h(arg1, i0);
                    block = 11; continue;
                case 8:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).a(arg1, i0);
                    block = 11; continue;
                case 9:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).e(arg1, i0);
                    block = 11; continue;
                case 10:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).g(arg1, i0);
                case 11:
                    i1 = -1;
                    if (i0 != i1) { block = 3; continue; }
                case 12:
                    arg1 = api.j8.LinkReferenceDefinitionParser$b.PARAGRAPH;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = arg1;
                case 13:
                    return;
            }
        }
    }

    /** g(Ljava/lang/CharSequence;I)I */
    public static int g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg2 = api.l8.Parsing.m(arg1, arg2, i0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i1 = 91;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = api.j8.LinkReferenceDefinitionParser$b.LABEL;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.j8.LinkReferenceDefinitionParser) self).d = o0;
                    arg2 = arg2 + 1;
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 < iA1) { block = 5; continue; }
                case 4:
                    arg1 = ((api.j8.LinkReferenceDefinitionParser) self).d;
                    i0 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                case 5:
                    return arg2;
                case 6:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;I)I */
    public static int h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg2 = api.l8.Parsing.m(arg1, arg2, i0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    arg1 = api.j8.LinkReferenceDefinitionParser$b.START_DEFINITION;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = arg1;
                    return arg2;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.j8.LinkReferenceDefinitionParser) self).g = i0;
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i1 = 34;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    i1 = 39;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 40;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i0 = 41;
                    ((api.j8.LinkReferenceDefinitionParser) self).g = i0;
                    block = 8; continue;
                case 7:
                    ((api.j8.LinkReferenceDefinitionParser) self).g = i0;
                case 8:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).g;
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = api.j8.LinkReferenceDefinitionParser$b.TITLE;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.j8.LinkReferenceDefinitionParser) self).h = o0;
                    arg2 = arg2 + 1;
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 != iA1) { block = 12; continue; }
                case 10:
                    arg1 = ((api.j8.LinkReferenceDefinitionParser) self).h;
                    i0 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    block = 12; continue;
                case 11:
                    ((api.j8.LinkReferenceDefinitionParser) self).b();
                    arg1 = api.j8.LinkReferenceDefinitionParser$b.START_DEFINITION;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = arg1;
                case 12:
                    return arg2;
            }
        }
    }

    /** i(Ljava/lang/CharSequence;I)I */
    public static int i(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j8.LinkReferenceDefinitionParser) self).g;
                    i0 = api.l8.LinkScanner.e(arg1, arg2, i0);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.j8.LinkReferenceDefinitionParser) self).h;
                    oA2 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, i0);
                    ((api.java.lang.StringBuilder) o2).append$3(oA2);
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 < arg2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.j8.LinkReferenceDefinitionParser) self).h;
                    arg2 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    return i0;
                case 4:
                    arg2 = 1;
                    i0 = i0 + arg2;
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    i0 = api.l8.Parsing.m(arg1, i0, i2);
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 == iA1) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    ((api.j8.LinkReferenceDefinitionParser) self).i = arg2;
                    ((api.j8.LinkReferenceDefinitionParser) self).b();
                    arg1 = ((api.j8.LinkReferenceDefinitionParser) self).b;
                    arg2 = 0;
                    oA2 = null;
                    ((api.java.lang.StringBuilder) arg1).setLength(arg2);
                    arg1 = api.j8.LinkReferenceDefinitionParser$b.START_DEFINITION;
                    ((api.j8.LinkReferenceDefinitionParser) self).a = arg1;
                    return i0;
            }
        }
    }
}
