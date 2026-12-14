package F4;

/** StateBox.kt */
public final class a {
    public final Object a;
    public final java.util.Map b;
    public x2.c c;
    public x2.c d;

    public a(x2.c item, Object bundle, java.util.Map statesWithActions) {
        kotlin.jvm.internal.p.f(bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) statesWithActions, "statesWithActions");
        this.a = bundle;
        this.b = statesWithActions;
        this.d = item;
    }

    public final void a(x2.c state) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        x2.c item = this.d;
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) state);
        if (!flag) {
            this.b(state);
            return;
        }
    }

    public final void b(x2.c state) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        x2.c item = this.d;
        this.c = item;
        this.d = state;
        java.util.Map map = this.b;
        Object object = map.get((Object) state);
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        if (function1 == null) {
            return;
        }
        Object object2 = this.a;
        function1.invoke(object2);
    }
}
