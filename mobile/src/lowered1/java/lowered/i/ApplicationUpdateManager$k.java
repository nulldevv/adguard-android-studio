package lowered.i;

/** ApplicationUpdateManager.kt (i.d$k) */
public final class ApplicationUpdateManager$k {
    /** Li/d; */
    public Object e;

    /** <init>(Li/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.i.ApplicationUpdateManager$k) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Le7/n; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateManager$k) self).e;
                    o0 = api.i.ApplicationUpdateManager.s6(o0);
                    o0 = ((api.j3.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.Q3.HttpResponse.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.i.ApplicationUpdateResponse.m;
                    o2 = ((api.i.ApplicationUpdateManager$k) self).e;
                    o2 = api.i.ApplicationUpdateManager.o7(o2);
                    o0 = api.Q3.HttpResponseJsonResult.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.i.ApplicationUpdateResponse.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.i.ApplicationUpdateManager$d$a.a;
                    block = 10; continue;
                case 5:
                    o1 = ((api.i.ApplicationUpdateResponse) o0).getUpdateUrl();
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    i1 = api.N8.o.y(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = api.i.ApplicationUpdateManager$d$c.$allocate();
                    o2 = api.i.AppBackendUpdateInfo.$allocate();
                    o3 = ((api.i.ApplicationUpdateResponse) o0).getVersion();
                    o4 = ((api.i.ApplicationUpdateResponse) o0).getVersionTitle();
                    o5 = ((api.i.ApplicationUpdateResponse) o0).getUpdateUrl();
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o0 = ((api.i.ApplicationUpdateResponse) o0).getReleaseNotes();
                    ((api.i.AppBackendUpdateInfo) o2).$init(o3, o4, o5, o0);
                    ((api.i.ApplicationUpdateManager$d$c) o1).$init(o2);
                    o0 = o1;
                    block = 10; continue;
                case 9:
                    o0 = api.i.ApplicationUpdateManager$d$b.a;
                case 10:
                    o1 = api.i.ApplicationUpdateManager$b$a.$allocate();
                    ((api.i.ApplicationUpdateManager$b$a) o1).$init(o0);
                    o0 = api.java.lang.Boolean.TRUE;
                    o0 = api.e7.Tuples$t.a(o1, o0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i.ApplicationUpdateManager$k) self).invoke();
        return o0;
    }
}
