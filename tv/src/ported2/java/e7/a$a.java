package e7;

/** DeclaredMemberIndex.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e7.a e;

    public a$a(e7.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(h7.r m) {
        kotlin.jvm.internal.p.f((Object) m, "m");
        e7.a item = this.e;
        kotlin.jvm.functions.Function1 function1 = e7.a.g(item);
        Object object = function1.invoke((Object) m);
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (!flag) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = h7.p.c((h7.q) m);
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        h7.r item = (h7.r) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
