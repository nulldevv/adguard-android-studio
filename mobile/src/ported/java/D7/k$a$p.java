package D7;

/** KClassImpl.kt */
public final class k$a$p extends kotlin.jvm.internal.r implements t7.a {
    public final D7.k e;
    public final D7.k$a i;

    public k$a$p(D7.k item, D7.k$a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        D7.k item = this.e;
        Class type = item.k();
        boolean flag = type.isAnonymousClass();
        if (!flag) {
            D7.k item2 = this.e;
            i8.b item3 = D7.k.Q(item2);
            boolean flag2 = item3.k();
            if (!flag2) {
                i8.f item4 = item3.j();
                String text = item4.d();
                kotlin.jvm.internal.p.f((Object) text, "asString(...)");
                return text;
            }
            D7.k$a item5 = this.i;
            D7.k item6 = this.e;
            Class type2 = item6.k();
            String text2 = D7.k$a.b(item5, type2);
            return text2;
        }
        return null;
    }
}
