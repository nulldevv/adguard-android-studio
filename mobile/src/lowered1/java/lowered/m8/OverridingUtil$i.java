package lowered.m8;

/** OverridingUtil.java (m8.l$i) */
public final class OverridingUtil$i {
    /** Lm8/l$i; */
    public static Object c;
    /** Lm8/l$i$a; */
    public Object a;
    public String b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.m8.OverridingUtil$i.$allocate();
        o1 = api.m8.OverridingUtil$i$a.OVERRIDABLE;
        o2 = "SUCCESS";
        ((api.m8.OverridingUtil$i) o0).$init(o1, o2);
        api.m8.OverridingUtil$i.c = o0;
        return;
    }

    /** <init>(Lm8/l$i$a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.m8.OverridingUtil$i.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.m8.OverridingUtil$i.a(i0);
                case 4:
                    ((api.java.lang.Object) self).$init();
                    ((api.m8.OverridingUtil$i) self).a = arg1;
                    ((api.m8.OverridingUtil$i) self).b = arg2;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 3;
                    i2 = 2;
                    i3 = 1;
                    if (arg1 == i3) { block = 5; continue; }
                case 1:
                    if (arg1 == i2) { block = 5; continue; }
                case 2:
                    if (arg1 == i1) { block = 5; continue; }
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    o4 = "@NotNull method %s.%s must not return null";
                    block = 6; continue;
                case 5:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                case 6:
                    if (arg1 == i3) { block = 11; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i5 = i2;
                    block = 12; continue;
                case 11:
                    i5 = i1;
                case 12:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "success";
                    o7 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    i8 = 0;
                    o8 = null;
                    if (arg1 == i3) { block = 18; continue; }
                case 13:
                    if (arg1 == i2) { block = 18; continue; }
                case 14:
                    if (arg1 == i1) { block = 17; continue; }
                case 15:
                    if (arg1 == i0) { block = 18; continue; }
                case 16:
                    ((Object[]) o5)[i8] = o7;
                    block = 19; continue;
                case 17:
                    ((Object[]) o5)[i8] = o6;
                    block = 19; continue;
                case 18:
                    o9 = "debugMessage";
                    ((Object[]) o5)[i8] = o9;
                case 19:
                    switch (arg1) {
                        case 1: block = 23; continue;
                        case 2: block = 23; continue;
                        case 3: block = 23; continue;
                        case 4: block = 23; continue;
                        case 5: block = 22; continue;
                        case 6: block = 21; continue;
                    }
                case 20:
                    ((Object[]) o5)[i3] = o6;
                    block = 24; continue;
                case 21:
                    o6 = "getDebugMessage";
                    ((Object[]) o5)[i3] = o6;
                    block = 24; continue;
                case 22:
                    o6 = "getResult";
                    ((Object[]) o5)[i3] = o6;
                    block = 24; continue;
                case 23:
                    ((Object[]) o5)[i3] = o7;
                case 24:
                    if (arg1 == i3) { block = 31; continue; }
                case 25:
                    if (arg1 == i2) { block = 30; continue; }
                case 26:
                    if (arg1 == i1) { block = 29; continue; }
                case 27:
                    if (arg1 == i0) { block = 29; continue; }
                case 28:
                    block = 32; continue;
                case 29:
                    o6 = "<init>";
                    ((Object[]) o5)[i2] = o6;
                    block = 32; continue;
                case 30:
                    o6 = "conflict";
                    ((Object[]) o5)[i2] = o6;
                    block = 32; continue;
                case 31:
                    o6 = "incompatible";
                    ((Object[]) o5)[i2] = o6;
                case 32:
                    o4 = api.java.lang.String.format(o4, o5);
                    if (arg1 == i3) { block = 37; continue; }
                case 33:
                    if (arg1 == i2) { block = 37; continue; }
                case 34:
                    if (arg1 == i1) { block = 37; continue; }
                case 35:
                    if (arg1 == i0) { block = 37; continue; }
                case 36:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                    block = 38; continue;
                case 37:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                case 38:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Ljava/lang/String;)Lm8/l$i; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.m8.OverridingUtil$i.a(i0);
                case 2:
                    o0 = api.m8.OverridingUtil$i.$allocate();
                    o1 = api.m8.OverridingUtil$i$a.CONFLICT;
                    ((api.m8.OverridingUtil$i) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;)Lm8/l$i; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.m8.OverridingUtil$i.a(i0);
                case 2:
                    o0 = api.m8.OverridingUtil$i.$allocate();
                    o1 = api.m8.OverridingUtil$i$a.INCOMPATIBLE;
                    ((api.m8.OverridingUtil$i) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** e()Lm8/l$i; */
    public static Object e() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m8.OverridingUtil$i.c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    api.m8.OverridingUtil$i.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** c()Lm8/l$i$a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m8.OverridingUtil$i) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.m8.OverridingUtil$i.a(i1);
                case 2:
                    return o0;
            }
        }
    }
}
