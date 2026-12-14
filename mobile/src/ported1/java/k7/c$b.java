package k7;

/** IntrinsicsJvm.kt */
public final class c$b extends l7.d {
    public int e;
    public final kotlin.jvm.functions.Function1 i;

    public c$b(j7.d item, j7.g item2, kotlin.jvm.functions.Function1 function1) {
        super(item, item2);
        kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.i = function1;
    }

    public Object invokeSuspend(Object object) {
        int value = this.e;
        if (value == 0) {
            this.e = 1;
            e7.p.b(object);
            kotlin.jvm.functions.Function1 function1 = this.i;
            kotlin.jvm.internal.p.e((Object) function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            kotlin.jvm.functions.Function1 function12 = this.i;
            Object object2 = kotlin.jvm.internal.M.f((Object) function12, 1);
            kotlin.jvm.functions.Function1 function13 = (kotlin.jvm.functions.Function1) object2;
            return function13.invoke((Object) this);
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
