package lowered.j7;

/** CoroutineContextImpl.kt (j7.c) */
public final class CoroutineContextImpl$c {
    /** Lj7/g; */
    public Object left;
    /** Lj7/g$b; */
    public Object element;

    /** <init>(Lj7/g;Lj7/g$b;)V */
    public static void initialize(Object self, Object left, Object element) throws Throwable {
        Object o0 = null;
        o0 = "left";
        api.kotlin.jvm.internal.Intrinsics.g(left, o0);
        o0 = "element";
        api.kotlin.jvm.internal.Intrinsics.g(element, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j7.CoroutineContextImpl$c) self).left = left;
        ((api.j7.CoroutineContextImpl$c) self).element = element;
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
                    o1 = ((api.j7.CoroutineContextImpl$c) o1).left;
                    i2 = (o1 instanceof api.j7.CoroutineContextImpl$c ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.j7.CoroutineContextImpl$c.class);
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

    /** a(Lj7/g$b;)Z */
    public static int a(Object self, Object element) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.j7.CoroutineContext$b) element).getKey();
        o0 = ((api.j7.CoroutineContextImpl$c) self).get(o0);
        iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, element);
        return iA1;
    }

    /** b(Lj7/c;)Z */
    public static int b(Object self, Object context) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.CoroutineContextImpl$c) context).element;
                    i0 = ((api.j7.CoroutineContextImpl$c) self).a(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    context = null;
                    return iA1;
                case 2:
                    context = ((api.j7.CoroutineContextImpl$c) context).left;
                    i0 = (context instanceof api.j7.CoroutineContextImpl$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    context = bridge.Runtime.cast(context, api.j7.CoroutineContextImpl$c.class);
                    block = 0; continue;
                case 4:
                    o0 = "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element";
                    api.kotlin.jvm.internal.Intrinsics.e(context, o0);
                    context = bridge.Runtime.cast(context, api.j7.CoroutineContext$b.class);
                    iA1 = ((api.j7.CoroutineContextImpl$c) self).a(context);
                    return iA1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == other) { block = 6; continue; }
                case 1:
                    i0 = (other instanceof api.j7.CoroutineContextImpl$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    other = bridge.Runtime.cast(other, api.j7.CoroutineContextImpl$c.class);
                    i0 = ((api.j7.CoroutineContextImpl$c) other).c();
                    i1 = ((api.j7.CoroutineContextImpl$c) self).c();
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    iA1 = ((api.j7.CoroutineContextImpl$c) other).b(self);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    other = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object fold(Object self, Object initial, Object operation) throws Throwable {
        Object o0 = null;
        o0 = "operation";
        api.kotlin.jvm.internal.Intrinsics.g(operation, o0);
        o0 = ((api.j7.CoroutineContextImpl$c) self).left;
        initial = ((api.j7.CoroutineContext) o0).fold(initial, operation);
        o0 = ((api.j7.CoroutineContextImpl$c) self).element;
        initial = ((api.kotlin.jvm.functions.Function2) operation).invoke(initial, o0);
        return initial;
    }

    /** get(Lj7/g$c;)Lj7/g$b; */
    public static Object get(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = self;
                case 1:
                    o1 = ((api.j7.CoroutineContextImpl$c) o0).element;
                    o1 = ((api.j7.CoroutineContext$b) o1).get(key);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o0 = ((api.j7.CoroutineContextImpl$c) o0).left;
                    i1 = (o0 instanceof api.j7.CoroutineContextImpl$c ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.j7.CoroutineContextImpl$c.class);
                    block = 1; continue;
                case 5:
                    key = ((api.j7.CoroutineContext) o0).get(key);
                    return key;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.j7.CoroutineContextImpl$c) self).left;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        o1 = ((api.j7.CoroutineContextImpl$c) self).element;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** minusKey(Lj7/g$c;)Lj7/g; */
    public static Object minusKey(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.j7.CoroutineContextImpl$c) self).element;
                    o0 = ((api.j7.CoroutineContext$b) o0).get(key);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    key = ((api.j7.CoroutineContextImpl$c) self).left;
                    return key;
                case 2:
                    o0 = ((api.j7.CoroutineContextImpl$c) self).left;
                    key = ((api.j7.CoroutineContext) o0).minusKey(key);
                    o0 = ((api.j7.CoroutineContextImpl$c) self).left;
                    if (key != o0) { block = 4; continue; }
                case 3:
                    key = self;
                    block = 7; continue;
                case 4:
                    o0 = api.j7.CoroutineContextImpl$h.e;
                    if (key != o0) { block = 6; continue; }
                case 5:
                    key = ((api.j7.CoroutineContextImpl$c) self).element;
                    block = 7; continue;
                case 6:
                    o0 = api.j7.CoroutineContextImpl$c.$allocate();
                    o1 = ((api.j7.CoroutineContextImpl$c) self).element;
                    ((api.j7.CoroutineContextImpl$c) o0).$init(key, o1);
                    key = o0;
                case 7:
                    return key;
            }
        }
    }

    /** plus(Lj7/g;)Lj7/g; */
    public static Object plus(Object self, Object arg1) throws Throwable {
        arg1 = api.j7.CoroutineContext$a.a(self, arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 91;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = "";
        o2 = api.j7.CoroutineContextImpl$a.e;
        o1 = ((api.j7.CoroutineContextImpl$c) self).fold(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
