package lowered.b2;

/** TvAdBlockingViewModel.kt (b2.b$b) */
public final class TvAdBlockingViewModel$b {
    /** Lb2/b; */
    public Object e;

    /** <init>(Lb2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvAdBlockingViewModel$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvAdBlockingViewModel$b) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvAdBlockingViewModel$b) self).e;
                    o0 = api.b2.TvAdBlockingViewModel.a(o0);
                    i1 = 2;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).u0(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.h1.FilterWithMeta) o0).c();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.h1.FilterMeta) o0).a();
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    o3 = ((api.b2.TvAdBlockingViewModel$b) self).e;
                    o3 = api.b2.TvAdBlockingViewModel.a(o3);
                    i4 = 11;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).u0(i4);
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    o3 = ((api.h1.FilterWithMeta) o3).c();
                    if (o3 == null) { block = 9; continue; }
                case 7:
                    i3 = ((api.h1.FilterMeta) o3).a();
                    if (i3 != i2) { block = 9; continue; }
                case 8:
                    i3 = i2;
                    block = 10; continue;
                case 9:
                    i3 = i1;
                case 10:
                    o4 = ((api.b2.TvAdBlockingViewModel$b) self).e;
                    o4 = ((api.b2.TvAdBlockingViewModel) o4).b();
                    o5 = api.b2.TvAdBlockingViewModel$a.$allocate();
                    o6 = ((api.b2.TvAdBlockingViewModel$b) self).e;
                    o6 = api.b2.TvAdBlockingViewModel.a(o6);
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManager) o6).getAdBlockingEnabled();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    o0 = ((api.b2.TvAdBlockingViewModel$b) self).e;
                    o0 = api.b2.TvAdBlockingViewModel.a(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllowListEnabled();
                    o2 = ((api.b2.TvAdBlockingViewModel$b) self).e;
                    o2 = api.b2.TvAdBlockingViewModel.a(o2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getUserFiltersEnabled();
                    ((api.b2.TvAdBlockingViewModel$a) o5).$init(i6, i1, i0, i2);
                    ((api.androidx.lifecycle.MutableLiveData) o4).postValue(o5);
                    return;
            }
        }
    }
}
