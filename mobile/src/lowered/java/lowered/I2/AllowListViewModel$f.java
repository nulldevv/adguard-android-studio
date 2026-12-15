package lowered.I2;

/** AllowListViewModel.kt (I2.g$f) */
public final class AllowListViewModel$f {
    public String e;
    public String i;
    /** LI2/g; */
    public Object j;
    public boolean k;

    /** <init>(Ljava/lang/String;Ljava/lang/String;LI2/g;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.I2.AllowListViewModel$f) self).e = arg1;
        ((api.I2.AllowListViewModel$f) self).i = arg2;
        ((api.I2.AllowListViewModel$f) self).j = arg3;
        ((api.I2.AllowListViewModel$f) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LI2/g$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AllowListViewModel$f) self).e;
                    if (o0 == null) { block = 18; continue; }
                case 1:
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 18; continue;
                case 3:
                    o0 = api.android.util.Patterns.DOMAIN_NAME;
                    o1 = ((api.I2.AllowListViewModel$f) self).e;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(o1);
                    i0 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.I2.AllowListViewModel$a.NotValidError;
                    return o0;
                case 5:
                    o0 = ((api.I2.AllowListViewModel$f) self).e;
                    o1 = ((api.I2.AllowListViewModel$f) self).i;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.I2.AllowListViewModel$a.SameValueError;
                    return o0;
                case 7:
                    o0 = ((api.I2.AllowListViewModel$f) self).j;
                    o1 = ((api.I2.AllowListViewModel) o0).getAllowList();
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    o4 = "toLowerCase(...)";
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 8; continue;
                case 10:
                    o2 = ((api.I2.AllowListViewModel$f) self).e;
                    o3 = api.java.util.Locale.ROOT;
                    o2 = ((api.java.lang.String) o2).toLowerCase(o3);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    i0 = ((api.java.util.List) o0).contains(o2);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.I2.AllowListViewModel$a.DuplicateError;
                    return o0;
                case 12:
                    try {
                        o0 = ((api.I2.AllowListViewModel$f) self).i;
                        i0 = ((api.java.util.List) o1).indexOf(o0);
                        ((api.java.util.List) o1).remove(i0);
                        o2 = ((api.I2.AllowListViewModel$f) self).e;
                        ((api.java.util.List) o1).add(i0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    o0 = ((api.I2.AllowListViewModel$f) self).i;
                    ((api.java.util.List) o1).remove(o0);
                    o0 = ((api.I2.AllowListViewModel$f) self).e;
                    ((api.java.util.List) o1).add(o0);
                case 15:
                    i0 = ((api.I2.AllowListViewModel$f) self).k;
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.I2.AllowListViewModel$f) self).j;
                    o0 = api.I2.AllowListViewModel.e(o0);
                    o2 = ((api.I2.AllowListViewModel$f) self).j;
                    o2 = ((api.I2.AllowListViewModel) o2).getDisabledAllowList();
                    o3 = ((api.I2.AllowListViewModel$f) self).i;
                    o2 = api.f7.q.E0(o2, o3);
                    o3 = ((api.I2.AllowListViewModel$f) self).e;
                    o4 = api.f7.q.I0(o2, o3);
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o2 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setDisabledAllowListRules(o2);
                case 17:
                    o0 = ((api.I2.AllowListViewModel$f) self).j;
                    o0 = api.I2.AllowListViewModel.e(o0);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = "\n";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setAllowListRules(o1);
                    o0 = api.I2.AllowListViewModel$a.Edited;
                    return o0;
                case 18:
                    o0 = api.I2.AllowListViewModel$a.EmptyFieldError;
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AllowListViewModel$f) self).a();
        return o0;
    }
}
