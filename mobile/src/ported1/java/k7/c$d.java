package k7;

/** IntrinsicsJvm.kt */
public final class c$d extends l7.d {
    public int e;
    public final kotlin.jvm.functions.Function2 i;
    public final Object j;

    public c$d(j7.d item, j7.g item2, kotlin.jvm.functions.Function2 function2, Object object) {
        super(item, item2);
        kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.i = function2;
        this.j = object;
    }

    public Object invokeSuspend(Object object) {
        int value = this.e;
        if (value == 0) {
            this.e = 1;
            e7.p.b(object);
            kotlin.jvm.functions.Function2 function2 = this.i;
            kotlin.jvm.internal.p.e((Object) function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            kotlin.jvm.functions.Function2 function22 = this.i;
            Object object2 = kotlin.jvm.internal.M.f((Object) function22, 2);
            kotlin.jvm.functions.Function2 function23 = (kotlin.jvm.functions.Function2) object2;
            Object object3 = this.j;
            return function23.invoke(object3, (Object) this);
        }
        if (value != 1) {
            String text = "This coroutine had already completed".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        this.e = 2;
        e7.p.b(object);
        return object;
    }
}
