package W7;

/** DeclaredMemberIndex.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W7.a e;

    public a$a(W7.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(Z7.r m) {
        kotlin.jvm.internal.p.g((Object) m, "m");
        W7.a item = this.e;
        kotlin.jvm.functions.Function1 function1 = W7.a.g(item);
        Object object = function1.invoke((Object) m);
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (!flag) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = Z7.p.c((Z7.q) m);
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        Z7.r item = (Z7.r) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
