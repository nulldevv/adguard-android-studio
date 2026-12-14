package j7;

/** Continuation.kt */
public final class f {
    private f() {}

    public static final void a(kotlin.jvm.functions.Function1 function1, j7.d completion) {
        kotlin.jvm.internal.p.g((Object) function1, "<this>");
        kotlin.jvm.internal.p.g((Object) completion, "completion");
        j7.d item = k7.b.a(function1, completion);
        j7.d item2 = k7.b.c(item);
        e7.o$a item3 = e7.o.e;
        e7.E item4 = e7.E.a;
        Object object = e7.o.a((Object) item4);
        item2.resumeWith(object);
    }

    public static final void b(kotlin.jvm.functions.Function2 function2, Object object, j7.d completion) {
        kotlin.jvm.internal.p.g((Object) function2, "<this>");
        kotlin.jvm.internal.p.g((Object) completion, "completion");
        j7.d item = k7.b.b(function2, object, completion);
        j7.d item2 = k7.b.c(item);
        e7.o$a item3 = e7.o.e;
        e7.E item4 = e7.E.a;
        Object object2 = e7.o.a((Object) item4);
        item2.resumeWith(object2);
    }
}
