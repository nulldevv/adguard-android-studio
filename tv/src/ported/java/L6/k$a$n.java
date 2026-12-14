package L6;

/** KClassImpl.kt */
public final class k$a$n extends kotlin.jvm.internal.r implements B6.a {
    public final L6.k e;

    public k$a$n(L6.k item) {
        super(0);
        this.e = item;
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
                q7.c item4 = item3.b();
                return item4.b();
            }
            return null;
        }
        return null;
    }
}
