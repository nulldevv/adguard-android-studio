package lowered.r6;

/** r6.c */
public final class c {
    /** Lr6/g; */
    public Object e;
    /** Lr6/g$b; */
    public Object i;

    /** <init>(Lr6/g;Lr6/g$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "left";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "element";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r6.c) self).e = arg1;
        ((api.r6.c) self).i = arg2;
        return;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = self;
                case 1:
                    o1 = ((api.r6.c) o1).e;
                    i2 = (o1 instanceof api.r6.c ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.r6.c.class);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i0 = i0 + 1;
                    block = 1; continue;
            }
        }
    }

    /** a(Lr6/g$b;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.r6.g$b) arg1).getKey();
        o0 = ((api.r6.c) self).get(o0);
        iA1 = api.kotlin.jvm.internal.p.a(o0, arg1);
        return iA1;
    }

    /** b(Lr6/c;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r6.c) arg1).i;
                    i0 = ((api.r6.c) self).a(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.r6.c) arg1).e;
                    i0 = (arg1 instanceof api.r6.c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.r6.c.class);
                    block = 0; continue;
                case 4:
                    o0 = "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.r6.g$b.class);
                    iA1 = ((api.r6.c) self).a(arg1);
                    return iA1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == arg1) { block = 6; continue; }
                case 1:
                    i0 = (arg1 instanceof api.r6.c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.r6.c.class);
                    i0 = ((api.r6.c) arg1).c();
                    i1 = ((api.r6.c) self).c();
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    iA1 = ((api.r6.c) arg1).b(self);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object fold(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "operation";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.r6.c) self).e;
        arg1 = ((api.r6.g) o0).fold(arg1, arg2);
        o0 = ((api.r6.c) self).i;
        arg1 = ((api.kotlin.jvm.functions.Function2) arg2).invoke(arg1, o0);
        return arg1;
    }

    /** get(Lr6/g$c;)Lr6/g$b; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = self;
                case 1:
                    o1 = ((api.r6.c) o0).i;
                    o1 = ((api.r6.g$b) o1).get(arg1);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o0 = ((api.r6.c) o0).e;
                    i1 = (o0 instanceof api.r6.c ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.r6.c.class);
                    block = 1; continue;
                case 5:
                    arg1 = ((api.r6.g) o0).get(arg1);
                    return arg1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.r6.c) self).e;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        o1 = ((api.r6.c) self).i;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** minusKey(Lr6/g$c;)Lr6/g; */
    public static Object minusKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r6.c) self).i;
                    o0 = ((api.r6.g$b) o0).get(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.r6.c) self).e;
                    return arg1;
                case 2:
                    o0 = ((api.r6.c) self).e;
                    arg1 = ((api.r6.g) o0).minusKey(arg1);
                    o0 = ((api.r6.c) self).e;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = self;
                    block = 7; continue;
                case 4:
                    o0 = api.r6.h.e;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.r6.c) self).i;
                    block = 7; continue;
                case 6:
                    o0 = api.r6.c.$allocate();
                    o1 = ((api.r6.c) self).i;
                    ((api.r6.c) o0).$init(arg1, o1);
                    arg1 = o0;
                case 7:
                    return arg1;
            }
        }
    }

    /** plus(Lr6/g;)Lr6/g; */
    public static Object plus(Object self, Object arg1) throws Throwable {
        arg1 = api.r6.g$a.a(self, arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 91;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = "";
        o2 = api.r6.c$a.e;
        o1 = ((api.r6.c) self).fold(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
