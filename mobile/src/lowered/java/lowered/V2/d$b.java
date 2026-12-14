package lowered.V2;

/** V2.d$b */
public final class d$b {
    /** LV2/d; */
    public Object e;
    public String i;
    public String j;

    /** <init>(LV2/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.V2.d$b) self).e = arg1;
        ((api.V2.d$b) self).i = arg2;
        ((api.V2.d$b) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.d$b) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.V2.d$b) self).e;
        o0 = api.V2.d.c(o0);
        o4 = ((api.j1.c) o0).F2();
        o0 = ((api.V2.d$b) self).e;
        o0 = api.V2.d.c(o0);
        o5 = ((api.j1.c) o0).k3();
        o0 = ((api.V2.d$b) self).e;
        o0 = api.V2.d.b(o0);
        o1 = api.g.e.b(o4);
        o2 = ((api.V2.d$b) self).i;
        o0 = ((api.c1.n) o0).Y(o1, o2);
        o0 = ((api.java.util.Map) o0).values();
        o1 = api.V2.d$b$b.$allocate();
        ((api.V2.d$b$b) o1).$init(o5);
        o6 = api.f7.q.S0(o0, o1);
        o0 = ((api.V2.d$b) self).e;
        o0 = api.V2.d.a(o0);
        o7 = api.V2.d$a.$allocate();
        o2 = ((api.V2.d$b) self).j;
        o3 = ((api.V2.d$b) self).i;
        o1 = o7;
        ((api.V2.d$a) o1).$init(o2, o3, o4, o5, o6);
        ((api.C5.b) o0).e(o7);
        o0 = ((api.V2.d$b) self).e;
        o0 = ((api.V2.d) o0).d();
        o1 = ((api.V2.d$b) self).e;
        o1 = api.V2.d.a(o1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
