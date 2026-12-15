package lowered.i8;

/** Name.java (i8.f) */
public final class Name {
    public String e;
    public boolean i;

    /** <init>(Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.i8.Name.c(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.i8.Name) self).e = arg1;
                    ((api.i8.Name) self).i = arg2;
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 3;
                    i2 = 1;
                    i3 = 2;
                    if (arg1 == i2) { block = 5; continue; }
                case 1:
                    if (arg1 == i3) { block = 5; continue; }
                case 2:
                    if (arg1 == i1) { block = 5; continue; }
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 6; continue;
                case 5:
                    o4 = "@NotNull method %s.%s must not return null";
                case 6:
                    if (arg1 == i2) { block = 11; continue; }
                case 7:
                    if (arg1 == i3) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i5 = i1;
                    block = 12; continue;
                case 11:
                    i5 = i3;
                case 12:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/name/Name";
                    i7 = 0;
                    o7 = null;
                    if (arg1 == i2) { block = 17; continue; }
                case 13:
                    if (arg1 == i3) { block = 17; continue; }
                case 14:
                    if (arg1 == i1) { block = 17; continue; }
                case 15:
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    o8 = "name";
                    ((Object[]) o5)[i7] = o8;
                    block = 18; continue;
                case 17:
                    ((Object[]) o5)[i7] = o6;
                case 18:
                    if (arg1 == i2) { block = 25; continue; }
                case 19:
                    if (arg1 == i3) { block = 24; continue; }
                case 20:
                    if (arg1 == i1) { block = 23; continue; }
                case 21:
                    if (arg1 == i0) { block = 23; continue; }
                case 22:
                    ((Object[]) o5)[i2] = o6;
                    block = 26; continue;
                case 23:
                    o6 = "asStringStripSpecialMarkers";
                    ((Object[]) o5)[i2] = o6;
                    block = 26; continue;
                case 24:
                    o6 = "getIdentifier";
                    ((Object[]) o5)[i2] = o6;
                    block = 26; continue;
                case 25:
                    o6 = "asString";
                    ((Object[]) o5)[i2] = o6;
                case 26:
                    switch (arg1) {
                        case 1: block = 33; continue;
                        case 2: block = 33; continue;
                        case 3: block = 33; continue;
                        case 4: block = 33; continue;
                        case 5: block = 32; continue;
                        case 6: block = 31; continue;
                        case 7: block = 30; continue;
                        case 8: block = 29; continue;
                        case 9: block = 28; continue;
                    }
                case 27:
                    o6 = "<init>";
                    ((Object[]) o5)[i3] = o6;
                    block = 33; continue;
                case 28:
                    o6 = "guessByFirstCharacter";
                    ((Object[]) o5)[i3] = o6;
                    block = 33; continue;
                case 29:
                    o6 = "special";
                    ((Object[]) o5)[i3] = o6;
                    block = 33; continue;
                case 30:
                    o6 = "identifierIfValid";
                    ((Object[]) o5)[i3] = o6;
                    block = 33; continue;
                case 31:
                    o6 = "isValidIdentifier";
                    ((Object[]) o5)[i3] = o6;
                    block = 33; continue;
                case 32:
                    o6 = "identifier";
                    ((Object[]) o5)[i3] = o6;
                case 33:
                    o4 = api.java.lang.String.format(o4, o5);
                    if (arg1 == i2) { block = 38; continue; }
                case 34:
                    if (arg1 == i3) { block = 38; continue; }
                case 35:
                    if (arg1 == i1) { block = 38; continue; }
                case 36:
                    if (arg1 == i0) { block = 38; continue; }
                case 37:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 39; continue;
                case 38:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 39:
                    throw (Throwable) oA0;
            }
        }
    }

    /** i(Ljava/lang/String;)Li8/f; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.i8.Name.c(i0);
                case 2:
                    o0 = "<";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.i8.Name.m(arg1);
                    return arg1;
                case 4:
                    arg1 = api.i8.Name.j(arg1);
                    return arg1;
            }
        }
    }

    /** j(Ljava/lang/String;)Li8/f; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.i8.Name.c(i0);
                case 2:
                    o0 = api.i8.Name.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.i8.Name) o0).$init(arg1, i1);
                    return o0;
            }
        }
    }

    /** l(Ljava/lang/String;)Z */
    public static int l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.i8.Name.c(i0);
                case 2:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 14; continue; }
                case 3:
                    o0 = "<";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i0 >= i2) { block = 13; continue; }
                case 7:
                    i2 = ((api.java.lang.String) arg1).charAt(i0);
                    i3 = 46;
                    if (i2 == i3) { block = 12; continue; }
                case 8:
                    i3 = 47;
                    if (i2 == i3) { block = 12; continue; }
                case 9:
                    i3 = 92;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i0 + 1;
                    block = 6; continue;
                case 12:
                    return i1;
                case 13:
                    iA0 = 1;
                    return iA0;
                case 14:
                    return i1;
            }
        }
    }

    /** m(Ljava/lang/String;)Li8/f; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.i8.Name.c(i0);
                case 2:
                    o0 = "<";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.i8.Name.$allocate();
                    i1 = 1;
                    ((api.i8.Name) o0).$init(arg1, i1);
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "special name must start with \'<\': ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.i8.Name.class);
        iA1 = ((api.i8.Name) self).e(arg1);
        return iA1;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.Name) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.i8.Name.c(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** e(Li8/f;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.i8.Name) self).e;
        arg1 = ((api.i8.Name) arg1).e;
        iA1 = ((api.java.lang.String) o0).compareTo(arg1);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.i8.Name ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.i8.Name.class);
                    i1 = ((api.i8.Name) self).i;
                    i3 = ((api.i8.Name) arg1).i;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.i8.Name) self).e;
                    arg1 = ((api.i8.Name) arg1).e;
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.i8.Name) self).i;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.i8.Name) self).d();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 2;
                    api.i8.Name.c(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "not identifier: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.i8.Name) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.i8.Name) self).i;
        i0 = i0 + i1;
        return i0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.i8.Name) self).i;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i8.Name) self).e;
        return o0;
    }
}
