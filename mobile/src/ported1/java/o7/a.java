package o7;

/** JDK7PlatformImplementations.kt */
public class a extends n7.a {
    public a() {
        super();
    }

    private final boolean c(int value) {
        Integer integer = o7.a$a.b;
        if (integer == null) {
            return true;
        }
        int value2 = integer.intValue();
        if (value2 < value) {
            return false;
        }
        return true;
    }

    public void a(Throwable cause, Throwable exception) {
        kotlin.jvm.internal.p.g((Object) cause, "cause");
        kotlin.jvm.internal.p.g((Object) exception, "exception");
        boolean flag = this.c(19);
        if (!flag) {
            super.a(cause, exception);
            return;
        }
        cause.addSuppressed(exception);
    }
}
