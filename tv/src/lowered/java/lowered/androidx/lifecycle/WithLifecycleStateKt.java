package lowered.androidx.lifecycle;

/** WithLifecycleState.kt (androidx.lifecycle.WithLifecycleStateKt) */
public final class WithLifecycleStateKt {

    /** suspendWithStateAtLeastUnchecked(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;ZLX7/D;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object suspendWithStateAtLeastUnchecked(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg6);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) o1).$init(arg2, arg1, o0, arg5);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.r6.CoroutineContextImpl$h.e;
                    oA2 = api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$1.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$1) oA2).$init(arg1, o1);
                    ((api.X7.CoroutineDispatcher) arg4).dispatch(arg2, oA2);
                    block = 3; continue;
                case 2:
                    ((api.androidx.lifecycle.Lifecycle) arg1).addObserver(o1);
                case 3:
                    arg2 = api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2) arg2).$init(arg4, arg1, o1);
                    ((api.X7.CancellableContinuation$l) o0).b(arg2);
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    api.t6.DebugProbes.c(arg6);
                case 5:
                    return arg1;
            }
        }
    }

    /** withCreated(Landroidx/lifecycle/Lifecycle;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withCreated(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    o0 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) o0).getImmediate();
                    o0 = ((api.r6.Continuation$d) arg3).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(o0);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 == o4) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    i0 = ((api.java.lang.Enum) o0).compareTo(o1);
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg2);
                    o0 = arg1;
                    o5 = arg3;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 6:
                    return arg1;
            }
        }
    }

    /** withCreated(Landroidx/lifecycle/LifecycleOwner;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withCreated2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    arg1 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
                    arg1 = ((api.r6.Continuation$d) arg3).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(arg1);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (arg1 == o4) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    iA0 = ((api.java.lang.Enum) arg1).compareTo(o1);
                    if (iA0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg2);
                    o5 = arg3;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 6:
                    return arg1;
            }
        }
    }

    /** withCreated$$forInline(Landroidx/lifecycle/Lifecycle;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withCreated$$forInline(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        arg1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** withCreated$$forInline(Landroidx/lifecycle/LifecycleOwner;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withCreated$$forInline$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
        arg1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** withResumed(Landroidx/lifecycle/Lifecycle;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withResumed(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    o0 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) o0).getImmediate();
                    o0 = ((api.r6.Continuation$d) arg3).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(o0);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 == o4) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    i0 = ((api.java.lang.Enum) o0).compareTo(o1);
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg2);
                    o0 = arg1;
                    o5 = arg3;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 6:
                    return arg1;
            }
        }
    }

    /** withResumed(Landroidx/lifecycle/LifecycleOwner;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withResumed2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    o1 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    arg1 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
                    arg1 = ((api.r6.Continuation$d) arg3).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(arg1);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (arg1 == o4) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    iA0 = ((api.java.lang.Enum) arg1).compareTo(o1);
                    if (iA0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg2);
                    o5 = arg3;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 6:
                    return arg1;
            }
        }
    }

    /** withResumed$$forInline(Landroidx/lifecycle/Lifecycle;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withResumed$$forInline(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        arg1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** withResumed$$forInline(Landroidx/lifecycle/LifecycleOwner;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withResumed$$forInline$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
        arg1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** withStarted(Landroidx/lifecycle/Lifecycle;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStarted(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    o0 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) o0).getImmediate();
                    o0 = ((api.r6.Continuation$d) arg3).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(o0);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 == o4) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    i0 = ((api.java.lang.Enum) o0).compareTo(o1);
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg2);
                    o0 = arg1;
                    o5 = arg3;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 6:
                    return arg1;
            }
        }
    }

    /** withStarted(Landroidx/lifecycle/LifecycleOwner;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStarted2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    arg1 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
                    arg1 = ((api.r6.Continuation$d) arg3).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(arg1);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (arg1 == o4) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    iA0 = ((api.java.lang.Enum) arg1).compareTo(o1);
                    if (iA0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg2);
                    o5 = arg3;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 6:
                    return arg1;
            }
        }
    }

    /** withStarted$$forInline(Landroidx/lifecycle/Lifecycle;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStarted$$forInline(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        arg1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** withStarted$$forInline(Landroidx/lifecycle/LifecycleOwner;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStarted$$forInline$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
        arg1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** withStateAtLeast(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStateAtLeast(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    i0 = ((api.java.lang.Enum) arg2).compareTo(o0);
                    if (i0 < 0) { block = 8; continue; }
                case 1:
                    o0 = api.X7.Dispatchers.c();
                    o4 = ((api.X7.MainCoroutineDispatcher) o0).getImmediate();
                    o0 = ((api.r6.Continuation$d) arg4).getContext();
                    i3 = ((api.X7.CoroutineDispatcher) o4).isDispatchNeeded(o0);
                    if (i3 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 == o1) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    i0 = ((api.java.lang.Enum) o0).compareTo(arg2);
                    if (i0 < 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.B6.Functions$a) arg3).invoke();
                    block = 7; continue;
                case 5:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    o5 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o5).$init(arg3);
                    o1 = arg1;
                    o2 = arg2;
                    o6 = arg4;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o1, o2, i3, o4, o5, o6);
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "target state must be CREATED or greater, found ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** withStateAtLeast(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStateAtLeast2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    arg1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    iA0 = ((api.java.lang.Enum) arg2).compareTo(arg1);
                    if (iA0 < 0) { block = 8; continue; }
                case 1:
                    arg1 = api.X7.Dispatchers.c();
                    o3 = ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
                    arg1 = ((api.r6.Continuation$d) arg4).getContext();
                    i2 = ((api.X7.CoroutineDispatcher) o3).isDispatchNeeded(arg1);
                    if (i2 != 0) { block = 6; continue; }
                case 2:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (arg1 == o1) { block = 5; continue; }
                case 3:
                    arg1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    iA0 = ((api.java.lang.Enum) arg1).compareTo(arg2);
                    if (iA0 < 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.B6.Functions$a) arg3).invoke();
                    block = 7; continue;
                case 5:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    o4 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o4).$init(arg3);
                    o1 = arg2;
                    o5 = arg4;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o0, o1, i2, o3, o4, o5);
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "target state must be CREATED or greater, found ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** withStateAtLeast$$forInline(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStateAtLeast$$forInline(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    iA0 = ((api.java.lang.Enum) arg2).compareTo(arg1);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = api.X7.Dispatchers.c();
                    ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
                    iA0 = 3;
                    api.kotlin.jvm.internal.o.c(iA0);
                    iA0 = 0;
                    arg1 = null;
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "target state must be CREATED or greater, found ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** withStateAtLeast$$forInline(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStateAtLeast$$forInline$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    arg1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    iA0 = ((api.java.lang.Enum) arg2).compareTo(arg1);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = api.X7.Dispatchers.c();
                    ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
                    iA0 = 3;
                    api.kotlin.jvm.internal.o.c(iA0);
                    iA0 = 0;
                    arg1 = null;
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "target state must be CREATED or greater, found ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** withStateAtLeastUnchecked(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStateAtLeastUnchecked(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.Dispatchers.c();
                    o4 = ((api.X7.MainCoroutineDispatcher) o0).getImmediate();
                    o0 = ((api.r6.Continuation$d) arg4).getContext();
                    i3 = ((api.X7.CoroutineDispatcher) o4).isDispatchNeeded(o0);
                    if (i3 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 == o1) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    i0 = ((api.java.lang.Enum) o0).compareTo(arg2);
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B6.Functions$a) arg3).invoke();
                    return arg1;
                case 4:
                    arg1 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o5 = api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2.$allocate();
                    ((api.androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2) o5).$init(arg3);
                    o1 = arg1;
                    o2 = arg2;
                    o6 = arg4;
                    arg1 = api.androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(o1, o2, i3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** withStateAtLeastUnchecked$$forInline(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object withStateAtLeastUnchecked$$forInline(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        arg1 = api.X7.Dispatchers.c();
        ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = 3;
        api.kotlin.jvm.internal.o.c(iA0);
        iA0 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }
}
