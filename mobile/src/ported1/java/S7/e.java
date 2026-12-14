package S7;

/** specialBuiltinMembers.kt */
public final class e extends S7.I {
    public static final S7.e o;

    static {
        S7.e item = new S7.e();
        o = item;
    }

    public e() {
        super();
    }

    public final i8.f i(J7.a0 functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        S7.I$a item = S7.I.a;
        java.util.Map map = item.j();
        String text = b8.y.d((J7.a) functionDescriptor);
        if (text != null) {
            Object object = map.get((Object) text);
            return (i8.f) object;
        }
        return null;
    }

    public final boolean j(J7.a0 functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        boolean flag = G7.h.g0((J7.m) functionDescriptor);
        if (!flag) {
            return false;
        }
        S7.e$a item = new S7.e$a(functionDescriptor);
        J7.b item2 = q8.c.f((J7.b) functionDescriptor, false, (kotlin.jvm.functions.Function1) item, 1, (Object) null);
        if (item2 == null) {
            return false;
        }
        return true;
    }

    public final boolean k(J7.a0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        i8.f item2 = ((J7.J) item).getName();
        String text = item2.d();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) "removeAt");
        if (!flag) {
            return false;
        }
        String text2 = b8.y.d((J7.a) item);
        S7.I$a item3 = S7.I.a;
        S7.I$a$a item4 = item3.h();
        String text3 = item4.d();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text2, (Object) text3);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
