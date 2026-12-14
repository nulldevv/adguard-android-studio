package lowered.s2;

/** s2.p */
public final class p {
    /** LJ3/t; */
    public Object a;
    /** LI/a; */
    public Object b;
    /** Ls2/m; */
    public Object c;

    /** <init>(LJ3/t;LI/a;Ls2/m;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "homeStoryCardsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "groupMapper";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.s2.p) self).a = arg1;
        ((api.s2.p) self).b = arg2;
        ((api.s2.p) self).c = arg3;
        return;
    }

    /** <init>(LJ3/t;LI/a;Ls2/m;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.s2.d.$allocate();
                    ((api.s2.d) arg3).$init();
                case 2:
                    ((api.s2.p) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Ls2/p;)LJ3/t; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.s2.p) arg1).a;
        return arg1;
    }

    /** b(Ls2/p;)Ls2/m; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.s2.p) arg1).c;
        return arg1;
    }

    /** c(Ls2/p;)LI/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.s2.p) arg1).b;
        return arg1;
    }

    /** d(Ls2/p;Ls2/q;Ljava/util/Map;)Landroid/os/Bundle; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.s2.p) arg1).f(arg2, arg3);
        return arg1;
    }

    /** e()Lc5/r; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o2 = api.s2.p$a.$allocate();
        ((api.s2.p$a) o2).$init(self);
        o6 = api.c5.r.$allocate();
        o1 = api.s2.p$c.$allocate();
        ((api.s2.p$c) o1).$init(o2);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.c5.r) o0).$init(o1, o2, o3, i4, o5);
        return o6;
    }

    /** f(Ls2/q;Ljava/util/Map;)Landroid/os/Bundle; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s2.p$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = api.s2.r$b.UnlockFeaturesArgKey;
                    block = 9; continue;
                case 6:
                    arg1 = api.s2.r$b.SavedDataArgKey;
                    block = 9; continue;
                case 7:
                    arg1 = api.s2.r$b.TrackersBlockedArgKey;
                    block = 9; continue;
                case 8:
                    arg1 = api.s2.r$b.AdsBlockedArgKey;
                case 9:
                    if (arg2 == null) { block = 22; continue; }
                case 10:
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    arg1 = ((api.java.util.Map) arg2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.s2.r.class);
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    iA2 = (arg1 instanceof api.s2.r$a ? 1 : 0);
                    o0 = "arg_count";
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.s2.r$a.class);
                    lA1 = ((api.s2.r$a) arg1).b();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    arg1 = api.e7.t.a(o0, arg1);
                    arg1 = new api.e7.n[] {(api.e7.n) arg1};
                    arg1 = api.androidx.core.os.BundleKt.bundleOf(arg1);
                    block = 20; continue;
                case 14:
                    iA2 = (arg1 instanceof api.s2.r$d ? 1 : 0);
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.s2.r$d.class);
                    lA1 = ((api.s2.r$d) arg1).b();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    arg1 = api.e7.t.a(o0, arg1);
                    arg1 = new api.e7.n[] {(api.e7.n) arg1};
                    arg1 = api.androidx.core.os.BundleKt.bundleOf(arg1);
                    block = 20; continue;
                case 16:
                    iA2 = (arg1 instanceof api.s2.r$c ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.s2.r$c.class);
                    lA1 = ((api.s2.r$c) arg1).b();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    arg2 = "arg_bytes";
                    arg1 = api.e7.t.a(arg2, arg1);
                    arg1 = new api.e7.n[] {(api.e7.n) arg1};
                    arg1 = api.androidx.core.os.BundleKt.bundleOf(arg1);
                    block = 20; continue;
                case 18:
                    iA2 = (arg1 instanceof api.s2.r$e ? 1 : 0);
                    if (iA2 == 0) { block = 21; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.s2.r$e.class);
                    arg1 = ((api.s2.r$e) arg1).b();
                    arg2 = "arg_unlock_button_variant";
                    arg1 = api.e7.t.a(arg2, arg1);
                    arg1 = new api.e7.n[] {(api.e7.n) arg1};
                    arg1 = api.androidx.core.os.BundleKt.bundleOf(arg1);
                case 20:
                    return arg1;
                case 21:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 22:
                    return o1;
            }
        }
    }
}
