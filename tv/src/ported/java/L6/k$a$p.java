package L6;

/** KClassImpl.kt */
public final class k$a$p extends kotlin.jvm.internal.r implements B6.a {
    public final L6.k e;
    public final L6.k$a i;

    public k$a$p(L6.k item, L6.k$a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        L6.k item = this.e;
        Class type = item.i();
        boolean flag = type.isAnonymousClass();
        if (!flag) {
            L6.k item2 = this.e;
            q7.b item3 = L6.k.Q(item2);
            boolean flag2 = item3.k();
            if (!flag2) {
                q7.f item4 = item3.j();
                String text = item4.e();
                kotlin.jvm.internal.p.e((Object) text, "asString(...)");
                return text;
            }
            L6.k$a item5 = this.i;
            L6.k item6 = this.e;
            Class type2 = item6.i();
            String text2 = L6.k$a.b(item5, type2);
            return text2;
        }
        return null;
    }
}
