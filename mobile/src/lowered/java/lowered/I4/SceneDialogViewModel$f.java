package lowered.I4;

/** SceneDialogViewModel.kt (I4.k$f) */
public final class SceneDialogViewModel$f {
    /** LD4/b; */
    public Object e;
    /** LI4/k; */
    public Object i;
    /** Landroid/content/Context; */
    public Object j;
    public long k;

    /** <init>(LD4/b;LI4/k;Landroid/content/Context;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        int iA1 = 0;
        ((api.I4.SceneDialogViewModel$f) self).e = arg1;
        ((api.I4.SceneDialogViewModel$f) self).i = arg2;
        ((api.I4.SceneDialogViewModel$f) self).j = arg3;
        ((api.I4.SceneDialogViewModel$f) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I4.SceneDialogViewModel$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0, i4 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I4.SceneDialogViewModel$f) self).e;
                    o1 = ((api.I4.SceneDialogViewModel$f) self).i;
                    o2 = ((api.I4.SceneDialogViewModel$f) self).j;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.D4.Acts$a.class);
                    o4 = api.I4.SceneDialogViewModel$k.m(o1, o4, o2);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I4.SceneDialogViewModel$f) self).i;
                    l5 = ((api.I4.SceneDialogViewModel$f) self).k;
                    api.I4.SceneDialogViewModel$k.t(o0, o3);
                    o1 = api.I4.SceneDialogViewModel$k.n(o0);
                    o2 = api.I4.SceneDialogViewModel$i.$allocate();
                    o3 = api.I4.SceneDialogViewModel$k.p(o0);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = "inflaters";
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    i3 = 0;
                    o3 = null;
                case 5:
                    o7 = o3;
                    o8 = api.I4.SceneDialogViewModel$k.q(o0);
                    o9 = api.I4.SceneDialogViewModel$f$a.$allocate();
                    ((api.I4.SceneDialogViewModel$f$a) o9).$init(o0);
                    o10 = api.I4.SceneDialogViewModel$f$b.$allocate();
                    ((api.I4.SceneDialogViewModel$f$b) o10).$init(o0);
                    o11 = api.I4.SceneDialogViewModel$f$c.$allocate();
                    ((api.I4.SceneDialogViewModel$f$c) o11).$init(o0);
                    o4 = o2;
                    ((api.I4.SceneDialogViewModel$i) o4).$init(l5, o7, o8, o9, o10, o11);
                    o0 = api.I4.SceneDialogViewModel$i.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) o1).a(o0, o2);
                    return;
            }
        }
    }
}
