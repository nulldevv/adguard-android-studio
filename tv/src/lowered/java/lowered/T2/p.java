package lowered.T2;

/** T2.p */
public final class p {
    /** LV7/k; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.V7.k.$allocate();
        o1 = "(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+";
        o2 = api.V7.m.IGNORE_CASE;
        ((api.V7.k) o0).$init(o1, o2);
        api.T2.p.a = o0;
        return;
    }

    /** a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "baseUrl";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "parameters";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init$2(arg1);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 63;
                    i4 = 0;
                    o4 = null;
                    i1 = api.V7.o.O(arg1, i3, i4, i1, o2);
                    o2 = "&";
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = "?";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    block = 6; continue;
                case 4:
                    iA0 = api.V7.o.j1(arg1);
                    if (iA0 == i3) { block = 6; continue; }
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    arg1 = ((api.java.lang.Iterable) arg2).iterator();
                case 7:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 13; continue; }
                case 8:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    i1 = i4 + 1;
                    if (i4 >= 0) { block = 10; continue; }
                case 9:
                    api.n6.q.w();
                case 10:
                    arg2 = bridge.Runtime.cast(arg2, api.m6.n.class);
                    o3 = ((api.m6.n) arg2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    arg2 = ((api.m6.n) arg2).b();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    if (i4 <= 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 12:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = "=";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    arg2 = api.T2.q.a(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    i4 = i1;
                    block = 7; continue;
                case 13:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.T2.p.a;
                    i1 = ((api.V7.k) o0).a(arg1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = api.T2.p$a.e;
                    arg1 = ((api.V7.k) o0).g(arg1, o1);
                    return arg1;
            }
        }
    }
}
