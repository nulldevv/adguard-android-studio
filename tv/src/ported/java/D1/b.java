package D1;

/** StartupRedirector.kt */
public abstract class b {
    public static final D1.b$a a;
    public static final F2.n b;

    static {
        D1.b$a item = new D1.b$a((kotlin.jvm.internal.h) null);
        a = item;
        F2.q item2 = F2.q.a;
        Class type = D1.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        b = item3;
    }

    public b() {}

    public static void g(D1.b item, android.app.Activity activity, Z1.a item2, android.os.Bundle bundle, int value, Object object) {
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

    public final void f(android.app.Activity from, Z1.a step, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.f((Object) from, "from");
        kotlin.jvm.internal.p.f((Object) step, "step");
        F2.n item = D1.b.b;
        Class type = from.getClass();
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = kClass.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Redirecting from ");
        stringBuilder.append(text);
        stringBuilder.append(" to the screen of the start-up step: ");
        stringBuilder.append((Object) step);
        String text2 = stringBuilder.toString();
        item.info(text2);
        Z1.a$b item2 = Z1.a$b.a;
        boolean flag = kotlin.jvm.internal.p.a((Object) step, (Object) item2);
        if (!flag) {
            boolean flag2 = step instanceof Z1.a$c;
            if (!flag2) {
                Z1.a$d item3 = Z1.a$d.a;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) step, (Object) item3);
                if (!flag3) {
                    Z1.a$e item4 = Z1.a$e.a;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) step, (Object) item4);
                    if (!flag4) {
                        Z1.a$a item5 = Z1.a$a.a;
                        boolean flag5 = kotlin.jvm.internal.p.a((Object) step, (Object) item5);
                        if (!flag5) {
                            from.finish();
                            return;
                        }
                        c4.f item6 = c4.f.a;
                        Class type2 = this.b();
                        android.os.Bundle bundle2 = this.c(bundle);
                        c4.f.i(item6, (android.content.Context) from, type2, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
                        from.finish();
                        return;
                    }
                    c4.f item7 = c4.f.a;
                    Class type3 = this.a();
                    c4.f.i(item7, (android.content.Context) from, type3, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
                    from.finish();
                    return;
                }
                c4.f item8 = c4.f.a;
                Class type4 = this.e();
                c4.f.i(item8, (android.content.Context) from, type4, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
                from.finish();
                return;
            }
            c4.f item9 = c4.f.a;
            Class type5 = this.d();
            c4.f.i(item9, (android.content.Context) from, type5, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            from.finish();
            return;
        }
        c4.f item10 = c4.f.a;
        Class type6 = this.d();
        c4.f.i(item10, (android.content.Context) from, type6, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
        from.finish();
    }
}
