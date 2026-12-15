package lowered.A8;

/** TypeUtils.java (A8.t0$a) */
public final class TypeUtils$a {
    public String i;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.A8.SpecialTypes$r) self).$init();
        ((api.A8.TypeUtils$a) self).i = arg1;
        return;
    }

    /** V0(I)V */
    public static void V0(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 1;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 3;
                    i4 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i5 = i3;
                    block = 8; continue;
                case 7:
                    i5 = i4;
                case 8:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
                    i7 = 0;
                    o7 = null;
                    if (arg1 == i1) { block = 15; continue; }
                case 9:
                    if (arg1 == i4) { block = 14; continue; }
                case 10:
                    if (arg1 == i3) { block = 13; continue; }
                case 11:
                    if (arg1 == i0) { block = 15; continue; }
                case 12:
                    o8 = "newAttributes";
                    ((Object[]) o5)[i7] = o8;
                    block = 16; continue;
                case 13:
                    o8 = "kotlinTypeRefiner";
                    ((Object[]) o5)[i7] = o8;
                    block = 16; continue;
                case 14:
                    o8 = "delegate";
                    ((Object[]) o5)[i7] = o8;
                    block = 16; continue;
                case 15:
                    ((Object[]) o5)[i7] = o6;
                case 16:
                    o7 = "refine";
                    if (arg1 == i1) { block = 20; continue; }
                case 17:
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    ((Object[]) o5)[i1] = o6;
                    block = 21; continue;
                case 19:
                    ((Object[]) o5)[i1] = o7;
                    block = 21; continue;
                case 20:
                    o6 = "toString";
                    ((Object[]) o5)[i1] = o6;
                case 21:
                    if (arg1 == i1) { block = 28; continue; }
                case 22:
                    if (arg1 == i4) { block = 27; continue; }
                case 23:
                    if (arg1 == i3) { block = 26; continue; }
                case 24:
                    if (arg1 == i0) { block = 28; continue; }
                case 25:
                    o3 = "replaceAttributes";
                    ((Object[]) o5)[i4] = o3;
                    block = 28; continue;
                case 26:
                    ((Object[]) o5)[i4] = o7;
                    block = 28; continue;
                case 27:
                    o3 = "replaceDelegate";
                    ((Object[]) o5)[i4] = o3;
                case 28:
                    o2 = api.java.lang.String.format(o2, o5);
                    if (arg1 == i1) { block = 31; continue; }
                case 29:
                    if (arg1 == i0) { block = 31; continue; }
                case 30:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 32; continue;
                case 31:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 32:
                    throw (Throwable) oA0;
            }
        }
    }

    /** L0(LB8/g;)LA8/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.TypeUtils$a) self).W0(arg1);
        return arg1;
    }

    /** N0(Z)LA8/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.A8.TypeUtils$a) self).Q0(arg1);
        return oA1;
    }

    /** O0(LB8/g;)LA8/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.TypeUtils$a) self).W0(arg1);
        return arg1;
    }

    /** P0(LA8/d0;)LA8/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.TypeUtils$a) self).R0(arg1);
        return arg1;
    }

    /** Q0(Z)LA8/O; */
    public static Object Q0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.IllegalStateException.$allocate();
        o0 = ((api.A8.TypeUtils$a) self).i;
        ((api.java.lang.IllegalStateException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** R0(LA8/d0;)LA8/O; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    api.A8.TypeUtils$a.V0(iA1);
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.A8.TypeUtils$a) self).i;
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** S0()LA8/O; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = ((api.A8.TypeUtils$a) self).i;
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** T0(LB8/g;)LA8/O; */
    public static Object T0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.TypeUtils$a) self).W0(arg1);
        return arg1;
    }

    /** U0(LA8/O;)LA8/r; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 2;
                    api.A8.TypeUtils$a.V0(iA1);
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.A8.TypeUtils$a) self).i;
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** W0(LB8/g;)LA8/t0$a; */
    public static Object W0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 3;
                    api.A8.TypeUtils$a.V0(iA1);
                case 2:
                    return self;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeUtils$a) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.A8.TypeUtils$a.V0(i1);
                case 2:
                    return o0;
            }
        }
    }
}
