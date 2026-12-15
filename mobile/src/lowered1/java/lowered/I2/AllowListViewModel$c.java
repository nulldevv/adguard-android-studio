package lowered.I2;

/** AllowListViewModel.kt (I2.g$c) */
public final class AllowListViewModel$c {
    public String e;
    /** LI2/g; */
    public Object i;

    /** <init>(Ljava/lang/String;LI2/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.AllowListViewModel$c) self).e = arg1;
        ((api.I2.AllowListViewModel$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LI2/g$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AllowListViewModel$c) self).e;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = api.android.util.Patterns.DOMAIN_NAME;
                    o1 = ((api.I2.AllowListViewModel$c) self).e;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(o1);
                    i0 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.I2.AllowListViewModel$a.NotValidError;
                    return o0;
                case 5:
                    o0 = ((api.I2.AllowListViewModel$c) self).i;
                    o1 = ((api.I2.AllowListViewModel) o0).getAllowList();
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    o4 = "toLowerCase(...)";
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 6; continue;
                case 8:
                    o2 = ((api.I2.AllowListViewModel$c) self).e;
                    o3 = api.java.util.Locale.ROOT;
                    o2 = ((api.java.lang.String) o2).toLowerCase(o3);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    i0 = ((api.java.util.List) o0).contains(o2);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.I2.AllowListViewModel$a.DuplicateError;
                    return o0;
                case 10:
                    o0 = ((api.I2.AllowListViewModel$c) self).e;
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.I2.AllowListViewModel$c) self).i;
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
                    o0 = api.I2.AllowListViewModel$a.Added;
                    return o0;
                case 11:
                    o0 = api.I2.AllowListViewModel$a.EmptyFieldError;
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AllowListViewModel$c) self).a();
        return o0;
    }
}
