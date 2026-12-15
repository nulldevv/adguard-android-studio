package lowered.androidx.core.util;

/** Predicate.java (androidx.core.util.Predicate) */
public abstract class Predicate {

    /** test(Ljava/lang/Object;)Z */
    public abstract boolean test(Object arg1);

    /** a(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.util.Predicate.lambda$isEqual$4(arg1, arg2);
        return iA0;
    }

    /** b(Landroidx/core/util/Predicate;Ljava/lang/Object;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.core.util.Predicate) arg1).lambda$negate$1(arg2);
        return iA0;
    }

    /** c(Landroidx/core/util/Predicate;Landroidx/core/util/Predicate;Ljava/lang/Object;)Z */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.core.util.Predicate) arg1).lambda$or$2(arg2, arg3);
        return iA0;
    }

    /** d(Ljava/lang/Object;)Z */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.util.Predicate.lambda$isEqual$3(arg1);
        return iA0;
    }

    /** e(Landroidx/core/util/Predicate;Landroidx/core/util/Predicate;Ljava/lang/Object;)Z */
    public static int e(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.core.util.Predicate) arg1).lambda$and$0(arg2, arg3);
        return iA0;
    }

    /** isEqual(Ljava/lang/Object;)Landroidx/core/util/Predicate; */
    public static Object isEqual(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.util.b.$allocate();
                    ((api.androidx.core.util.b) arg1).$init();
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.util.c.$allocate();
                    ((api.androidx.core.util.c) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** lambda$and$0(Landroidx/core/util/Predicate;Ljava/lang/Object;)Z */
    public static int lambda$and$0(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.util.Predicate) self).test(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.core.util.Predicate) arg1).test(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** lambda$isEqual$3(Ljava/lang/Object;)Z */
    public static int lambda$isEqual$3(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.java.util.Objects.isNull(arg1);
        return iA0;
    }

    /** lambda$isEqual$4(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int lambda$isEqual$4(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
        return iA0;
    }

    /** lambda$negate$1(Ljava/lang/Object;)Z */
    public static int lambda$negate$1(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.core.util.Predicate) self).test(arg1);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** lambda$or$2(Landroidx/core/util/Predicate;Ljava/lang/Object;)Z */
    public static int lambda$or$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.util.Predicate) self).test(arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.core.util.Predicate) arg1).test(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** not(Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object not(Object arg1) throws Throwable {
        api.java.util.Objects.requireNonNull(arg1);
        arg1 = ((api.androidx.core.util.Predicate) arg1).negate();
        return arg1;
    }

    /** and(Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object and(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        api.java.util.Objects.requireNonNull(arg1);
        o0 = api.androidx.core.util.d.$allocate();
        ((api.androidx.core.util.d) o0).$init(self, arg1);
        return o0;
    }

    /** negate()Landroidx/core/util/Predicate; */
    public static Object negate(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.e.$allocate();
        ((api.androidx.core.util.e) o0).$init(self);
        return o0;
    }

    /** or(Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object or(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        api.java.util.Objects.requireNonNull(arg1);
        o0 = api.androidx.core.util.a.$allocate();
        ((api.androidx.core.util.a) o0).$init(self, arg1);
        return o0;
    }
}
