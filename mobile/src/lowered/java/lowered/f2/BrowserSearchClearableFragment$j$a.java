package lowered.f2;

/** BrowserSearchClearableFragment.kt (f2.l$j$a) */
public final class BrowserSearchClearableFragment$j$a {
    /** LC5/b; */
    public Object e;
    /** Lf2/l; */
    public Object i;

    /** <init>(LC5/b;Lf2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f2.BrowserSearchClearableFragment$j$a) self).e = arg1;
        ((api.f2.BrowserSearchClearableFragment$j$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.f2.BrowserSearchClearableFragment$j$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.f2.BrowserSearchClearableFragment$j$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    i1 = (o0 instanceof api.K2.SearchConfiguration ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.K2.SearchConfiguration.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.K2.SearchConfiguration) o0).a();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i5 = api.N8.o.y(o5);
                    i5 = i5 ^ 1;
                    if (i5 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 6; continue;
                case 9:
                    i1 = ((api.java.util.Collection) o3).isEmpty();
                    i1 = i1 ^ 1;
                    i4 = 10;
                    o5 = "getString(...)";
                    if (i1 == 0) { block = 14; continue; }
                case 10:
                    o1 = api.f2.BrowserSearchClearableFragment$b.$allocate();
                    o6 = ((api.f2.BrowserSearchClearableFragment$j$a) self).i;
                    i7 = api.e.l.fA;
                    o8 = ((api.K2.SearchConfiguration) o0).c();
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    o7 = ((api.androidx.fragment.app.Fragment) o6).getString(i7, o8);
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o5);
                    ((api.f2.BrowserSearchClearableFragment$b) o1).$init(o6, o7);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.f2.BrowserSearchClearableFragment$j$a) self).i;
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o7 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 13; continue; }
                case 12:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o9 = api.f2.BrowserSearchClearableFragment$d.$allocate();
                    ((api.f2.BrowserSearchClearableFragment$d) o9).$init(o1, o8);
                    ((api.java.util.Collection) o6).add(o9);
                    block = 11; continue;
                case 13:
                    ((api.java.util.List) arg1).addAll(o6);
                case 14:
                    o1 = ((api.K2.SearchConfiguration) o0).b();
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 22; continue; }
                case 15:
                    i1 = ((api.java.util.Collection) o3).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = api.f2.BrowserSearchClearableFragment$e.$allocate();
                    o3 = ((api.f2.BrowserSearchClearableFragment$j$a) self).i;
                    i6 = api.e.l.Sz;
                    o6 = ((api.androidx.fragment.app.Fragment) o3).getString(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
                    ((api.f2.BrowserSearchClearableFragment$e) o1).$init(o3, o6);
                    ((api.java.util.List) arg1).add(o1);
                    block = 18; continue;
                case 17:
                    o1 = api.f2.BrowserSearchClearableFragment$b.$allocate();
                    o3 = ((api.f2.BrowserSearchClearableFragment$j$a) self).i;
                    i6 = api.e.l.Sz;
                    o6 = ((api.androidx.fragment.app.Fragment) o3).getString(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
                    ((api.f2.BrowserSearchClearableFragment$b) o1).$init(o3, o6);
                    ((api.java.util.List) arg1).add(o1);
                case 18:
                    o0 = ((api.K2.SearchConfiguration) o0).b();
                    o1 = ((api.f2.BrowserSearchClearableFragment$j$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 19:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.f2.BrowserSearchClearableFragment$c.$allocate();
                    ((api.f2.BrowserSearchClearableFragment$c) o5).$init(o1, o2, o4);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 19; continue;
                case 21:
                    ((api.java.util.List) arg1).addAll(o3);
                case 22:
                    return;
            }
        }
    }
}
