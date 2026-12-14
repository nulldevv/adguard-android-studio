package r6;

/** Continuation.kt */
public final class f {
    private f() {}

    public static final void a(kotlin.jvm.functions.Function1 function1, r6.d completion) {
        kotlin.jvm.internal.p.f((Object) function1, "<this>");
        kotlin.jvm.internal.p.f((Object) completion, "completion");
        r6.d item = s6.b.a(function1, completion);
        r6.d item2 = s6.b.c(item);
        m6.o$a item3 = m6.o.e;
        m6.E item4 = m6.E.a;
        Object object = m6.o.a((Object) item4);
        item2.resumeWith(object);
    }

    public static final void b(kotlin.jvm.functions.Function2 function2, Object object, r6.d completion) {
        kotlin.jvm.internal.p.f((Object) function2, "<this>");
        kotlin.jvm.internal.p.f((Object) completion, "completion");
        r6.d item = s6.b.b(function2, object, completion);
        r6.d item2 = s6.b.c(item);
        m6.o$a item3 = m6.o.e;
        m6.E item4 = m6.E.a;
        Object object2 = m6.o.a((Object) item4);
        item2.resumeWith(object2);
    }
}
