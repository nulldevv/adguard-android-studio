package J5;

/** StateBox.kt */
public final class a {
    public final Object a;
    public final java.util.Map b;
    public u3.c c;
    public u3.c d;

    public a(u3.c item, Object bundle, java.util.Map statesWithActions) {
        kotlin.jvm.internal.p.g(bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) statesWithActions, "statesWithActions");
        this.a = bundle;
        this.b = statesWithActions;
        this.d = item;
    }

    public final void a(u3.c state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        u3.c item = this.d;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) state);
        if (!flag) {
            this.c(state);
            return;
        }
    }

    public final u3.c b() {
        return this.d;
    }

    public final void c(u3.c state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        u3.c item = this.d;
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
