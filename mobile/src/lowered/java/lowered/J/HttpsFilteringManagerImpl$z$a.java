package lowered.J;

/** HttpsFilteringManagerImpl.kt (J.j$z$a) */
public final class HttpsFilteringManagerImpl$z$a {
    /** Ljava/util/List; */
    public Object e;
    /** LJ/j; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(Ljava/util/List;LJ/j;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.J.HttpsFilteringManagerImpl$z$a) self).e = arg1;
        ((api.J.HttpsFilteringManagerImpl$z$a) self).i = arg2;
        ((api.J.HttpsFilteringManagerImpl$z$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.J.HttpsFilteringManagerImpl$z$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J.HttpsFilteringManagerImpl$z$a) self).e;
                    o1 = ((api.J.HttpsFilteringManagerImpl$z$a) self).i;
                    o2 = ((api.J.HttpsFilteringManagerImpl$z$a) self).j;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 23; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.J.HttpsFilteringManagerImpl.z(o1);
                    i5 = 0;
                    o5 = null;
                    o4 = ((api.h.AppsProvider) o4).w(i5);
                    o5 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    o4 = api.J.HttpsFilteringManagerImpl.K1();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    o3 = ", cannot update permissions list";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(o3);
                    block = 1; continue;
                case 4:
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentFilteringPermissionsBundle.class);
                    o5 = ((api.z1.PersistentFilteringPermissionsBundle) o5).getPackageNames();
                    o5 = api.f7.q.d1(o5);
                    o7 = ((api.java.lang.Iterable) o6).iterator();
                case 7:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 5; continue; }
                case 8:
                    o8 = ((api.java.util.Iterator) o7).next();
                    i8 = ((api.java.util.Set) o5).contains(o8);
                    if (i8 == 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i4 = 0;
                    o4 = null;
                case 11:
                    o4 = bridge.Runtime.cast(o4, api.z1.PersistentFilteringPermissionsBundle.class);
                    if (o4 == null) { block = 20; continue; }
                case 12:
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o4).getPackageNames();
                    if (o3 == null) { block = 20; continue; }
                case 13:
                    i5 = ((api.java.util.Collection) o3).size();
                    i7 = ((api.java.util.Collection) o6).size();
                    if (i5 == i7) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    o3 = api.f7.q.b1(o3);
                    o5 = ((api.java.util.Collection) o6).iterator();
                case 16:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 20; continue; }
                case 17:
                    o7 = ((api.java.util.Iterator) o5).next();
                    i8 = ((api.java.util.List) o3).contains(o7);
                    if (i8 != 0) { block = 19; continue; }
                case 18:
                    o3 = api.J.HttpsFilteringManagerImpl.K1();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "App group with id has been changed. Old packages list: ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append$2(o4);
                    o7 = ", new packages list: ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append$2(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o5);
                    block = 20; continue;
                case 19:
                    ((api.java.util.List) o3).remove(o7);
                    block = 16; continue;
                case 20:
                    if (o4 == null) { block = 22; continue; }
                case 21:
                    o3 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o6);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    ((api.z1.PersistentFilteringPermissionsBundle) o4).setFilterHttpsTraffic(o3);
                    block = 1; continue;
                case 22:
                    o3 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    o4 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o6);
                    o9 = o4;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Boolean.class);
                    i10 = 6;
                    i11 = 0;
                    o11 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = o3;
                    ((api.z1.PersistentFilteringPermissionsBundle) o5).$init(o6, o7, o8, o9, i10, o11);
                    ((api.java.util.List) arg1).add(o3);
                    block = 1; continue;
                case 23:
                    return;
            }
        }
    }
}
