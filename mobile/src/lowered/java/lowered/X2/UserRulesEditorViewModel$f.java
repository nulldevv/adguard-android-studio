package lowered.X2;

/** UserRulesEditorViewModel.kt (X2.b$f) */
public final class UserRulesEditorViewModel$f {
    /** LX2/b; */
    public Object e;

    /** <init>(LX2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.X2.UserRulesEditorViewModel$f) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.X2.UserRulesEditorViewModel$f) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rules";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.X2.UserRulesEditorViewModel$f) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    o4 = "toLowerCase(...)";
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i5 = api.X2.UserRulesEditorViewModel.d(o2, o3);
                    if (i5 != 0) { block = 5; continue; }
                case 3:
                    o5 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o3).toLowerCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    i4 = ((api.java.util.HashSet) o0).add(o5);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.List) o1).add(o3);
                    block = 1; continue;
                case 5:
                    ((api.java.util.List) o1).add(o3);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.X2.UserRulesEditorViewModel$f) self).e;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i5 = api.X2.UserRulesEditorViewModel.d(arg1, o5);
                    i5 = i5 ^ 1;
                    if (i5 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 7; continue;
                case 10:
                    iA1 = 10;
                    i2 = api.f7.q.x(o0, iA1);
                    i2 = api.f7.L.d(i2);
                    i3 = 16;
                    i2 = api.z7.l.c(i2, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o5).toLowerCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    ((api.java.util.Map) o3).put(o5, o2);
                    block = 11; continue;
                case 13:
                    o0 = ((api.X2.UserRulesEditorViewModel$f) self).e;
                    o0 = api.X2.UserRulesEditorViewModel.b(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getDisabledUserRules();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = api.java.util.Locale.ROOT;
                    o6 = ((api.java.lang.String) o6).toLowerCase(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o4);
                    i6 = ((api.java.util.Map) o3).containsKey(o6);
                    if (i6 == 0) { block = 14; continue; }
                case 16:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 14; continue;
                case 17:
                    o0 = api.java.util.ArrayList.$allocate();
                    iA1 = api.f7.q.x(o2, iA1);
                    ((api.java.util.ArrayList) o0).$init(iA1);
                    arg1 = ((api.java.lang.Iterable) o2).iterator();
                case 18:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 19:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o5 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o2).toLowerCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    o5 = ((api.java.util.Map) o3).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o2 = o5;
                case 22:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 18; continue;
                case 23:
                    arg1 = ((api.X2.UserRulesEditorViewModel$f) self).e;
                    arg1 = api.X2.UserRulesEditorViewModel.b(arg1);
                    ((api.com.adguard.android.management.filtering.FilteringManager) arg1).b1(o1, o0);
                    return;
            }
        }
    }
}
