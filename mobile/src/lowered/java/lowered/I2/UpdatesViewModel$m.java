package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$m) */
public final class UpdatesViewModel$m {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$m) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.UpdatesViewModel$m) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel$m) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getPlusManager();
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    o0 = api.K0.PlusManager$b.a(o0, o2, o2, i1, o2);
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.I2.UpdatesViewModel$m) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getExtensionsManager();
                    i0 = ((api.C.d) o0).V0();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.I2.UpdatesViewModel$m) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getExtensionsManager();
                    o0 = ((api.C.d) o0).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    i3 = ((api.C.Extension) o3).b();
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    o2 = o1;
                case 6:
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.I2.UpdatesViewModel$m) self).e;
                    o1 = api.I2.UpdatesViewModel$i.Extensions;
                    api.I2.UpdatesViewModel.k(o0, o1);
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = ((api.I2.UpdatesViewModel$m) self).e;
                    o2 = ((api.I2.UpdatesViewModel) o2).getExtensionsLiveData();
                    o3 = api.I2.UpdatesViewModel$e$c.a;
                    ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o3);
                    o2 = ((api.I2.UpdatesViewModel$m) self).e;
                    o2 = ((api.I2.UpdatesViewModel) o2).getUpdateManager();
                    o3 = api.I2.UpdatesViewModel$m$a.$allocate();
                    o4 = ((api.I2.UpdatesViewModel$m) self).e;
                    ((api.I2.UpdatesViewModel$m$a) o3).$init(o4, l0);
                    o0 = "userscripts";
                    ((api.M3.UpdateManager) o2).c(o0, o3);
                    return;
                case 9:
                    o0 = ((api.I2.UpdatesViewModel$m) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getExtensionsLiveData();
                    o1 = api.I2.UpdatesViewModel$e$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
