package D7;

/** KClassImpl.kt */
public final class k$a$n extends kotlin.jvm.internal.r implements t7.a {
    public final D7.k e;

    public k$a$n(D7.k item) {
        super(0);
        this.e = item;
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
                i8.c item4 = item3.b();
                return item4.b();
            }
            return null;
        }
        return null;
    }
}
