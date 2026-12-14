package x3;

/** HttpResponseExtensions.kt */
public final class l$b$e extends kotlin.jvm.internal.r implements t7.a {
    public final Exception e;

    public l$b$e(Exception exception) {
        super(0);
        this.e = exception;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        Exception exception = this.e;
        String text = ((Throwable) exception).getMessage();
        if (text != null) {
            String[] array = new String[] {"Exception", text};
            return f7.q.p((Object[]) array);
        }
        Exception exception2 = this.e;
        Class type = exception2.getClass();
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text2 = kClass.o();
        if (text2 != null) {
            String[] array2 = new String[] {"Exception", text2};
            return f7.q.p((Object[]) array2);
        }
        String[] array3 = new String[] {"Exception", ""};
        return f7.q.p((Object[]) array3);
    }
}
