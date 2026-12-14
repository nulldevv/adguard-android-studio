package p2;

/** Kind.kt */
public final class b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public b$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(q0.a$f event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        kotlin.jvm.functions.Function1 function1 = this.e;
        int value = event.a();
        Integer integer = Integer.valueOf(value);
        function1.invoke((Object) integer);
    }

    public Object invoke(Object object) {
        q0.a$f item = (q0.a$f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
