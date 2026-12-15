package lowered.j8;

/** ListBlockParser.java (j8.p) */
public final class ListBlockParser {
    /** Lm8/p; */
    public Object a;
    public boolean b;
    public int c;

    /** <init>(Lm8/p;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.o8.AbstractBlockParser) self).$init();
        ((api.j8.ListBlockParser) self).a = arg1;
        return;
    }

    /** i(Ljava/lang/CharSequence;IIZ)Lj8/p$b; */
    public static Object i(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        arg1 = api.j8.ListBlockParser.n(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** j(Lm8/p;Lm8/p;)Z */
    public static int j(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.j8.ListBlockParser.m(arg1, arg2);
        return iA0;
    }

    /** k(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int k(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 5; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                case 5:
                    return iA0;
            }
        }
    }

    /** l(Ljava/lang/CharSequence;I)Z */
    public static int l(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 1;
                    if (arg2 >= i0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    arg2 = 9;
                    if (iA0 == arg2) { block = 4; continue; }
                case 2:
                    arg2 = 32;
                    if (iA0 == arg2) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    return i1;
            }
        }
    }

    /** m(Lm8/p;Lm8/p;)Z */
    public static int m(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.m8.BulletList ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg2 instanceof api.m8.BulletList ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.m8.BulletList.class);
                    iA0 = ((api.m8.BulletList) arg1).p();
                    arg1 = api.java.lang.Character.valueOf(iA0);
                    arg2 = bridge.Runtime.cast(arg2, api.m8.BulletList.class);
                    iA1 = ((api.m8.BulletList) arg2).p();
                    arg2 = api.java.lang.Character.valueOf(iA1);
                    iA0 = api.j8.ListBlockParser.k(arg1, arg2);
                    return iA0;
                case 3:
                    i0 = (arg1 instanceof api.m8.OrderedList ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = (arg2 instanceof api.m8.OrderedList ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.m8.OrderedList.class);
                    iA0 = ((api.m8.OrderedList) arg1).p();
                    arg1 = api.java.lang.Character.valueOf(iA0);
                    arg2 = bridge.Runtime.cast(arg2, api.m8.OrderedList.class);
                    iA1 = ((api.m8.OrderedList) arg2).p();
                    arg2 = api.java.lang.Character.valueOf(iA1);
                    iA0 = api.j8.ListBlockParser.k(arg1, arg2);
                    return iA0;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** n(Ljava/lang/CharSequence;IIZ)Lj8/p$b; */
    public static Object n(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j8.ListBlockParser.o(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.j8.ListBlockParser$c) o0).a;
                    i0 = ((api.j8.ListBlockParser$c) o0).b;
                    arg2 = i0 - arg2;
                    arg3 = arg3 + arg2;
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    i3 = arg3;
                case 3:
                    i4 = 1;
                    if (i0 >= arg2) { block = 10; continue; }
                case 4:
                    i5 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i6 = 9;
                    if (i5 != i6) { block = 6; continue; }
                case 5:
                    i4 = api.l8.Parsing.a(i3);
                    i3 = i3 + i4;
                    block = 8; continue;
                case 6:
                    i6 = 32;
                    if (i5 != i6) { block = 9; continue; }
                case 7:
                    i3 = i3 + 1;
                case 8:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 9:
                    iA0 = i4;
                    block = 11; continue;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                case 11:
                    if (arg4 == 0) { block = 17; continue; }
                case 12:
                    arg2 = (o2 instanceof api.m8.OrderedList ? 1 : 0);
                    if (arg2 == 0) { block = 15; continue; }
                case 13:
                    oA1 = o2;
                    oA1 = bridge.Runtime.cast(oA1, api.m8.OrderedList.class);
                    arg2 = ((api.m8.OrderedList) oA1).q();
                    if (arg2 == i4) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    if (iA0 != 0) { block = 17; continue; }
                case 16:
                    return o1;
                case 17:
                    if (iA0 == 0) { block = 19; continue; }
                case 18:
                    iA0 = i3 - arg3;
                    arg2 = api.l8.Parsing.a;
                    if (iA0 <= arg2) { block = 20; continue; }
                case 19:
                    i3 = arg3 + 1;
                case 20:
                    arg1 = api.j8.ListBlockParser$b.$allocate();
                    ((api.j8.ListBlockParser$b) arg1).$init(o2, i3);
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/CharSequence;I)Lj8/p$c; */
    public static Object o(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i1 = 42;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 43;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 45;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    arg1 = api.j8.ListBlockParser.p(arg1, arg2);
                    return arg1;
                case 4:
                    arg2 = arg2 + 1;
                    iA0 = api.j8.ListBlockParser.l(arg1, arg2);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.m8.BulletList.$allocate();
                    ((api.m8.BulletList) arg1).$init();
                    ((api.m8.BulletList) arg1).q(i0);
                    o0 = api.j8.ListBlockParser$c.$allocate();
                    ((api.j8.ListBlockParser$c) o0).$init(arg1, arg2);
                    return o0;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** p(Ljava/lang/CharSequence;I)Lj8/p$c; */
    public static Object p(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = arg2;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i2);
                    i5 = 41;
                    if (i4 == i5) { block = 9; continue; }
                case 3:
                    i5 = 46;
                    if (i4 == i5) { block = 9; continue; }
                case 4:
                    switch (i4) {
                        case 48: block = 6; continue;
                        case 49: block = 6; continue;
                        case 50: block = 6; continue;
                        case 51: block = 6; continue;
                        case 52: block = 6; continue;
                        case 53: block = 6; continue;
                        case 54: block = 6; continue;
                        case 55: block = 6; continue;
                        case 56: block = 6; continue;
                        case 57: block = 6; continue;
                    }
                case 5:
                    return o3;
                case 6:
                    i1 = i1 + 1;
                    i4 = 9;
                    if (i1 <= i4) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    i0 = 1;
                    if (i1 < i0) { block = 12; continue; }
                case 10:
                    i0 = i2 + 1;
                    i1 = api.j8.ListBlockParser.l(arg1, i0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, i2);
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    oA1 = api.m8.OrderedList.$allocate();
                    ((api.m8.OrderedList) oA1).$init();
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    ((api.m8.OrderedList) oA1).s(iA0);
                    ((api.m8.OrderedList) oA1).r(i4);
                    arg1 = api.j8.ListBlockParser$c.$allocate();
                    ((api.j8.ListBlockParser$c) arg1).$init(oA1, i0);
                    return arg1;
                case 12:
                    return o3;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** d(Lo8/h;)Lo8/c; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o8.ParserState) arg1).a();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.j8.ListBlockParser) self).b = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.j8.ListBlockParser) self).c = i0;
                    block = 4; continue;
                case 2:
                    i0 = ((api.j8.ListBlockParser) self).b;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.j8.ListBlockParser) self).c;
                    i0 = i0 + i1;
                    ((api.j8.ListBlockParser) self).c = i0;
                case 4:
                    iA1 = ((api.o8.ParserState) arg1).f();
                    arg1 = api.o8.BlockContinue.b(iA1);
                    return arg1;
            }
        }
    }

    /** f(Lm8/a;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = (arg1 instanceof api.m8.ListItem ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.j8.ListBlockParser) self).b;
                    i1 = 1;
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.j8.ListBlockParser) self).c;
                    if (iA1 != i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.j8.ListBlockParser) self).a;
                    ((api.m8.ListBlock) arg1).o(i0);
                    ((api.j8.ListBlockParser) self).b = i0;
                case 4:
                    return i1;
                case 5:
                    return i0;
            }
        }
    }

    /** g()Lm8/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.ListBlockParser) self).a;
        return o0;
    }
}
