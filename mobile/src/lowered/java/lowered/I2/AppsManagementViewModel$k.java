package lowered.I2;

/** AppsManagementViewModel.kt (I2.k$k) */
public final class AppsManagementViewModel$k {
    /** LI2/k; */
    public Object e;

    /** <init>(LI2/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppsManagementViewModel$k) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AppsManagementViewModel$k) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel$k) self).e;
                    o0 = api.I2.AppsManagementViewModel.c(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    i3 = ((api.h.AppsProvider$d) o3).c();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I2.AppsManagementViewModel$k) self).e;
                    o0 = api.I2.AppsManagementViewModel.f(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).w7(o2, i1);
                    ((api.m3.Future) o0).c();
                    o0 = ((api.I2.AppsManagementViewModel$k) self).e;
                    api.I2.AppsManagementViewModel.o(o0);
                    return;
            }
        }
    }
}
