package lowered.U7;

/** SequenceBuilder.kt (U7.i) */
public final class SequenceBuilder$i {
    public int state;
    /** Ljava/lang/Object; */
    public Object nextValue;
    /** Ljava/util/Iterator; */
    public Object nextIterator;
    /** Lr6/d; */
    public Object nextStep;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.U7.SequenceBuilder$j) self).$init();
        return;
    }

    /** a(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.U7.SequenceBuilder$i) self).nextValue = arg1;
                    iA1 = 3;
                    ((api.U7.SequenceBuilder$i) self).state = iA1;
                    ((api.U7.SequenceBuilder$i) self).nextStep = arg2;
                    arg1 = api.s6.b.d();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    api.t6.DebugProbes.c(arg2);
                case 2:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** e(Ljava/util/Iterator;Lr6/d;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 2:
                    ((api.U7.SequenceBuilder$i) self).nextIterator = arg1;
                    iA1 = 2;
                    ((api.U7.SequenceBuilder$i) self).state = iA1;
                    ((api.U7.SequenceBuilder$i) self).nextStep = arg2;
                    arg1 = api.s6.b.d();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    api.t6.DebugProbes.c(arg2);
                case 4:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** g()Ljava/lang/Throwable; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U7.SequenceBuilder$i) self).state;
                    i1 = 4;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 5;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected state of the iterator: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.U7.SequenceBuilder$i) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    block = 5; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Iterator has failed.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    block = 5; continue;
                case 4:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                case 5:
                    return o0;
            }
        }
    }

    /** getContext()Lr6/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.r6.CoroutineContextImpl$h.e;
        return o0;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U7.SequenceBuilder$i) self).state;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    i2 = 2;
                    i3 = 1;
                    if (i0 == i3) { block = 8; continue; }
                case 2:
                    if (i0 == i2) { block = 7; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 4;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 6:
                    o0 = ((api.U7.SequenceBuilder$i) self).g();
                    throw (Throwable) o0;
                case 7:
                    return i3;
                case 8:
                    o0 = ((api.U7.SequenceBuilder$i) self).nextIterator;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.U7.SequenceBuilder$i) self).state = i2;
                    return i3;
                case 10:
                    ((api.U7.SequenceBuilder$i) self).nextIterator = o1;
                case 11:
                    i0 = 5;
                    ((api.U7.SequenceBuilder$i) self).state = i0;
                    o0 = ((api.U7.SequenceBuilder$i) self).nextStep;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.U7.SequenceBuilder$i) self).nextStep = o1;
                    o1 = api.m6.Result$o.e;
                    o1 = api.m6.Unit.a;
                    o1 = api.m6.Result$o.a(o1);
                    ((api.r6.Continuation$d) o0).resumeWith(o1);
                    block = 0; continue;
            }
        }
    }

    /** i()Ljava/lang/Object; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U7.SequenceBuilder$i) self).hasNext();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.U7.SequenceBuilder$i) self).next();
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Lr6/d;)V */
    public static void setNextStep(Object self, Object arg1) throws Throwable {
        ((api.U7.SequenceBuilder$i) self).nextStep = arg1;
        return;
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U7.SequenceBuilder$i) self).state;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i1 = 3;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.U7.SequenceBuilder$i) self).state = i0;
                    o0 = ((api.U7.SequenceBuilder$i) self).nextValue;
                    i1 = 0;
                    o1 = null;
                    ((api.U7.SequenceBuilder$i) self).nextValue = o1;
                    return o0;
                case 5:
                    o0 = ((api.U7.SequenceBuilder$i) self).g();
                    throw (Throwable) o0;
                case 6:
                    ((api.U7.SequenceBuilder$i) self).state = i1;
                    o0 = ((api.U7.SequenceBuilder$i) self).nextIterator;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = ((api.java.util.Iterator) o0).next();
                    return o0;
                case 7:
                    o0 = ((api.U7.SequenceBuilder$i) self).i();
                    return o0;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** resumeWith(Ljava/lang/Object;)V */
    public static void resumeWith(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        api.m6.Result$p.b(arg1);
        iA1 = 4;
        ((api.U7.SequenceBuilder$i) self).state = iA1;
        return;
    }
}
