package lowered.b2;

/** b2.r$b */
public final class r$b {
    /** Lb2/r; */
    public Object e;

    /** <init>(Lb2/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.r$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.r$b) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.b2.r$b) self).e;
        o0 = api.b2.r.a(o0);
        o1 = api.b2.r$a.$allocate();
        o2 = ((api.b2.r$b) self).e;
        o2 = api.b2.r.b(o2);
        o2 = ((api.w.b) o2).L();
        ((api.b2.r$a) o1).$init(o2);
        ((api.y4.b) o0).d(o1);
        o0 = ((api.b2.r$b) self).e;
        o0 = ((api.b2.r) o0).c();
        o1 = ((api.b2.r$b) self).e;
        o1 = api.b2.r.a(o1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
