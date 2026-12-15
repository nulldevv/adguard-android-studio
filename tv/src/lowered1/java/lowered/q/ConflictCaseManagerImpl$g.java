package lowered.q;

/** ConflictCaseManagerImpl.kt (q.c$g) */
public final class ConflictCaseManagerImpl$g {
    /** Lq/c; */
    public Object e;
    /** Lq/d; */
    public Object i;
    /** Ljava/util/Set; */
    public Object j;

    /** <init>(Lq/c;Lq/d;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.q.ConflictCaseManagerImpl$g) self).e = arg1;
        ((api.q.ConflictCaseManagerImpl$g) self).i = arg2;
        ((api.q.ConflictCaseManagerImpl$g) self).j = arg3;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LJ3/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    o1 = ((api.q.ConflictCaseManagerImpl$g) self).e;
                    o2 = ((api.q.ConflictCaseManagerImpl$g) self).i;
                    o1 = api.q.ConflictCaseManagerImpl.Z1(o1, o2);
                    ((api.e4.TextHolder) o0).g(o1);
                    o0 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    o1 = ((api.q.ConflictCaseManagerImpl$g) self).e;
                    o2 = ((api.q.ConflictCaseManagerImpl$g) self).i;
                    o3 = ((api.q.ConflictCaseManagerImpl$g) self).j;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = api.q.ConflictCaseManagerImpl.z0(o1);
                    o5 = ((api.h.AppsProvider) o6).m(o5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 3:
                    o1 = api.q.ConflictCaseManagerImpl.Y1(o1, o2, o4);
                    ((api.e4.TextHolder) o0).g(o1);
                    i0 = 1;
                    ((api.J3.NotificationBuilderPackager) arg1).t(i0);
                    o0 = ((api.J3.NotificationBuilderPackager) arg1).h();
                    i1 = api.e.b.f;
                    ((api.e4.ColorHolder) o0).f(i1);
                    o0 = api.K3.PendingIntentReceiver.Activity;
                    o1 = api.q.ConflictCaseManagerImpl$g$a.$allocate();
                    o2 = ((api.q.ConflictCaseManagerImpl$g) self).e;
                    o3 = ((api.q.ConflictCaseManagerImpl$g) self).i;
                    o4 = ((api.q.ConflictCaseManagerImpl$g) self).j;
                    ((api.q.ConflictCaseManagerImpl$g$a) o1).$init(arg2, o2, o3, o4);
                    ((api.J3.NotificationBuilderPackager) arg1).q(o0, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J3.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.q.ConflictCaseManagerImpl$g) self).a(arg1, arg2);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
