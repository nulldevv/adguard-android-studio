package O1;

/** StartupRedirector.kt */
public abstract class c {
    public static final O1.c$a a;
    public static final C3.n b;

    static {
        O1.c$a item = new O1.c$a((kotlin.jvm.internal.h) null);
        a = item;
        C3.q item2 = C3.q.a;
        Class type = O1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        b = item3;
    }

    public c() {}

    public static void g(O1.c item, android.app.Activity activity, U2.a item2, android.os.Bundle bundle, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redirect");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            item.f(activity, item2, bundle);
            return;
        }
        item.f(activity, item2, (android.os.Bundle) null);
    }

    public abstract Class a();

    public abstract Class b();

    public android.os.Bundle c(android.os.Bundle bundle) {
        return bundle;
    }

    public abstract Class d();

    public abstract Class e();

    public final void f(android.app.Activity from, U2.a step, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) step, "step");
        C3.n item = O1.c.b;
        Class type = from.getClass();
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = kClass.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Redirecting from ");
        stringBuilder.append(text);
        stringBuilder.append(" to the screen of the start-up step: ");
        stringBuilder.append((Object) step);
        String text2 = stringBuilder.toString();
        item.info(text2);
        U2.a$b item2 = U2.a$b.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) step, (Object) item2);
        if (!flag) {
            boolean flag2 = step instanceof U2.a$c;
            if (!flag2) {
                U2.a$d item3 = U2.a$d.a;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) step, (Object) item3);
                if (!flag3) {
                    U2.a$e item4 = U2.a$e.a;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) step, (Object) item4);
                    if (!flag4) {
                        U2.a$a item5 = U2.a$a.a;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) step, (Object) item5);
                        if (!flag5) {
                            from.finish();
                            return;
                        }
                        g5.k item6 = g5.k.a;
                        Class type2 = this.b();
                        android.os.Bundle bundle2 = this.c(bundle);
                        g5.k.x(item6, (android.content.Context) from, type2, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
                        from.finish();
                        return;
                    }
                    g5.k item7 = g5.k.a;
                    Class type3 = this.a();
                    g5.k.x(item7, (android.content.Context) from, type3, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
                    from.finish();
                    return;
                }
                g5.k item8 = g5.k.a;
                Class type4 = this.e();
                g5.k.x(item8, (android.content.Context) from, type4, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
                from.finish();
                return;
            }
            g5.k item9 = g5.k.a;
            Class type5 = this.d();
            g5.k.x(item9, (android.content.Context) from, type5, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            from.finish();
            return;
        }
        g5.k item10 = g5.k.a;
        Class type6 = this.d();
        g5.k.x(item10, (android.content.Context) from, type6, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
        from.finish();
    }
}
