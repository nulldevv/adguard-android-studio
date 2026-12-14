package a7;

/** specialBuiltinMembers.kt */
public final class e extends a7.I {
    public static final a7.e o;

    static {
        a7.e item = new a7.e();
        o = item;
    }

    public e() {
        super();
    }

    public final q7.f i(R6.a0 functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        a7.I$a item = a7.I.a;
        java.util.Map map = item.j();
        String text = j7.y.d((R6.a) functionDescriptor);
        if (text != null) {
            Object object = map.get((Object) text);
            return (q7.f) object;
        }
        return null;
    }

    public final boolean j(R6.a0 functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        boolean flag = O6.h.g0((R6.m) functionDescriptor);
        if (!flag) {
            return false;
        }
        a7.e$a item = new a7.e$a(functionDescriptor);
        R6.b item2 = y7.c.f((R6.b) functionDescriptor, false, (kotlin.jvm.functions.Function1) item, 1, (Object) null);
        if (item2 == null) {
            return false;
        }
        return true;
    }

    public final boolean k(R6.a0 item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        q7.f item2 = ((R6.J) item).getName();
        String text = item2.e();
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) "removeAt");
        if (!flag) {
            return false;
        }
        String text2 = j7.y.d((R6.a) item);
        a7.I$a item3 = a7.I.a;
        a7.I$a$a item4 = item3.h();
        String text3 = item4.d();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) text2, (Object) text3);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
