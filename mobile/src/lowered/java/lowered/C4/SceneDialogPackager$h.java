package lowered.C4;

/** SceneDialogPackager.kt (C4.h) */
public final class SceneDialogPackager$h {
    /** LC4/h$a; */
    public static Object r;
    /** LC3/n; */
    public static Object s;
    /** Landroid/app/Activity; */
    public Object activity;
    public String name;
    /** Lm3/e; */
    public Object bus;
    public boolean cancelableOnTouchOutside;
    /** Ly4/n; */
    public Object navigationStackPolicy;
    /** Ly4/l; */
    public Object navigationBackPolicy;
    public boolean rounded;
    public boolean hideNotificationPanel;
    public boolean enablePuller;
    public boolean keepLargestSizeForCustomActs;
    /** Ly4/d$c; */
    public Object onDismissListener;
    /** Ly4/d$f; */
    public Object onShowListener;
    /** Ly4/d$a; */
    public Object onActivityResultListener;
    /** Ly4/d$e; */
    public Object onPermissionRequestResultListener;
    /** Ljava/util/ArrayList; */
    public Object actPackagers;
    /** LE4/j; */
    public Object onStartPayload;
    public int actIdsCounter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C4.SceneDialogPackager$a$h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C4.SceneDialogPackager$a$h$a) o0).$init(o1);
        api.C4.SceneDialogPackager$h.r = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.C4.SceneDialogPackager$h.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.C4.SceneDialogPackager$h.s = o0;
        return;
    }

    /** <init>(Landroid/app/Activity;Ljava/lang/String;Lm3/e;)V */
    public static void initialize(Object self, Object activity, Object name, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C4.SceneDialogPackager$h) self).activity = activity;
        ((api.C4.SceneDialogPackager$h) self).name = name;
        ((api.C4.SceneDialogPackager$h) self).bus = bus;
        iA2 = 1;
        ((api.C4.SceneDialogPackager$h) self).cancelableOnTouchOutside = iA2;
        bus = api.y4.NavigationBackStack$n.Default;
        ((api.C4.SceneDialogPackager$h) self).navigationStackPolicy = bus;
        bus = api.y4.NavigationBackPolicy.Default;
        ((api.C4.SceneDialogPackager$h) self).navigationBackPolicy = bus;
        iA3 = api.i3.b.P;
        bus = api.y3.StyleExtensions.c(activity, iA3);
        i0 = api.i3.b.Q;
        activity = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(bus, activity, i0);
        iA3 = api.i3.b.w0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        iA1 = api.y3.BooleanExtensions.b(activity, iA3, i2, i0, o1);
        ((api.C4.SceneDialogPackager$h) self).rounded = iA1;
        ((api.C4.SceneDialogPackager$h) self).enablePuller = iA2;
        activity = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) activity).$init();
        ((api.C4.SceneDialogPackager$h) self).actPackagers = activity;
        return;
    }

    /** a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, int id, Object name, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.C4.SceneDialogPackager$h) self).actPackagers;
        o1 = api.F4.DefaultActPackager.$allocate();
        o2 = ((api.C4.SceneDialogPackager$h) self).activity;
        ((api.F4.DefaultActPackager) o1).$init(id, name, o2);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(o1);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** b()Ljava/util/ArrayList; */
    public static Object getActPackagers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.SceneDialogPackager$h) self).actPackagers;
        return o0;
    }

    /** c()Landroid/app/Activity; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.SceneDialogPackager$h) self).activity;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.SceneDialogPackager$h) self).name;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.C4.SceneDialogPackager$h) self).actIdsCounter;
        i1 = i0 + 1;
        ((api.C4.SceneDialogPackager$h) self).actIdsCounter = i1;
        return i0;
    }

    /** f(Ly4/d$a;)V */
    public static void f(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.C4.SceneDialogPackager$h) self).onActivityResultListener = listener;
        return;
    }

    /** g(Ly4/d$c;)V */
    public static void g(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.C4.SceneDialogPackager$h) self).onDismissListener = listener;
        return;
    }

    /** h(Ly4/d$e;)V */
    public static void h(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.C4.SceneDialogPackager$h) self).onPermissionRequestResultListener = listener;
        return;
    }

    /** i(Ly4/d$f;)V */
    public static void i(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.C4.SceneDialogPackager$h) self).onShowListener = listener;
        return;
    }

    /** j(Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.F4.SceneStartPackager.$allocate();
        ((api.F4.SceneStartPackager) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.F4.SceneStartPackager) o0).a();
        ((api.C4.SceneDialogPackager$h) self).onStartPayload = arg1;
        return;
    }

    /** k(Ly4/l;)V */
    public static void setNavigationBackPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.C4.SceneDialogPackager$h) self).navigationBackPolicy = arg1;
        return;
    }

    /** l(LA4/A;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o1 = ((api.C4.SceneDialogPackager$h) self).onShowListener;
        o3 = ((api.C4.SceneDialogPackager$h) self).onDismissListener;
        o4 = ((api.C4.SceneDialogPackager$h) self).onActivityResultListener;
        o5 = ((api.C4.SceneDialogPackager$h) self).onPermissionRequestResultListener;
        i6 = ((api.C4.SceneDialogPackager$h) self).hideNotificationPanel;
        i7 = ((api.C4.SceneDialogPackager$h) self).rounded;
        i8 = ((api.C4.SceneDialogPackager$h) self).cancelableOnTouchOutside;
        i9 = ((api.C4.SceneDialogPackager$h) self).enablePuller;
        i10 = ((api.C4.SceneDialogPackager$h) self).keepLargestSizeForCustomActs;
        i2 = 0;
        o2 = null;
        o0 = arg1;
        ((api.A4.SceneInflater) o0).j(o1, o2, o3, o4, o5, i6, i7, i8, i9, i10);
        return;
    }

    /** m(LF4/b;LB4/b;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.F4.ActPackager) arg1).b();
        i1 = ((api.F4.CustomActPackager) arg1).getLayoutId();
        arg1 = ((api.F4.CustomActPackager) arg1).getInflaterPayload();
        ((api.B4.CustomActInflater) arg2).i(o0, i1, arg1);
        return;
    }

    /** n(LF4/c;LB4/d;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o1 = ((api.F4.ActPackager) arg1).b();
        o2 = ((api.F4.DefaultActPackager) arg1).j();
        o3 = ((api.F4.DefaultActPackager) arg1).h();
        o4 = ((api.F4.DefaultActPackager) arg1).i();
        o5 = ((api.F4.DefaultActPackager) arg1).g();
        o6 = ((api.F4.DefaultActPackager) arg1).f();
        o0 = arg2;
        ((api.B4.DefaultActInflater) o0).y(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** o(LI4/i;)V */
    public static void o(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = ((api.C4.SceneDialogPackager$h) self).actPackagers;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    i2 = api.f7.L.d(i2);
                    i3 = 16;
                    i2 = api.z7.l.c(i2, i3);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.F4.ActPackager.class);
                    o5 = ((api.I4.SceneDialogViewModel$i) event).a();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.B4.ActInflater.class);
                    i7 = ((api.B4.ActInflater) o7).b();
                    i8 = ((api.F4.ActPackager) o4).a();
                    if (i7 != i8) { block = 3; continue; }
                case 5:
                    o3 = o6;
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.B4.ActInflater.class);
                    ((api.java.util.Map) o1).put(o2, o3);
                    block = 1; continue;
                case 7:
                    o0 = ((api.java.util.Map) o1).values();
                    i0 = ((api.java.util.Collection) o0).contains(o3);
                    if (i0 != 0) { block = 22; continue; }
                case 8:
                    i0 = ((api.java.util.Map) o1).size();
                    o2 = ((api.C4.SceneDialogPackager$h) self).actPackagers;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i0 != i2) { block = 22; continue; }
                case 9:
                    o0 = ((api.C4.SceneDialogPackager$h) self).actPackagers;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o2 = ((api.I4.SceneDialogViewModel$i) event).a();
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 != i2) { block = 22; continue; }
                case 10:
                    o0 = ((api.java.util.Map) o1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.F4.ActPackager.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.B4.ActInflater.class);
                    i4 = (o2 instanceof api.F4.DefaultActPackager ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 13:
                    i4 = (o1 instanceof api.B4.DefaultActInflater ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.F4.DefaultActPackager.class);
                    o1 = bridge.Runtime.cast(o1, api.B4.DefaultActInflater.class);
                    ((api.C4.SceneDialogPackager$h) self).n(o2, o1);
                    block = 11; continue;
                case 15:
                    i4 = (o2 instanceof api.F4.CustomActPackager ? 1 : 0);
                    if (i4 == 0) { block = 18; continue; }
                case 16:
                    i4 = (o1 instanceof api.B4.CustomActInflater ? 1 : 0);
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o2 = bridge.Runtime.cast(o2, api.F4.CustomActPackager.class);
                    o1 = bridge.Runtime.cast(o1, api.B4.CustomActInflater.class);
                    ((api.C4.SceneDialogPackager$h) self).m(o2, o1);
                    block = 11; continue;
                case 18:
                    event = ((api.java.lang.Object) o2).$getClass();
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o3 = ((api.java.lang.Object) o1).$getClass();
                case 20:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Wrong packager-inflater pair: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(event);
                    event = " to ";
                    ((api.java.lang.StringBuilder) o0).append(event);
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    event = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(event);
                    throw (Throwable) o0;
                case 21:
                    o0 = ((api.I4.SceneDialogViewModel$i) event).g();
                    o1 = ((api.C4.SceneDialogPackager$h) self).onStartPayload;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = ((api.I4.SceneDialogViewModel$i) event).f();
                    o1 = ((api.C4.SceneDialogPackager$h) self).navigationStackPolicy;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = ((api.I4.SceneDialogViewModel$i) event).e();
                    o1 = ((api.C4.SceneDialogPackager$h) self).navigationBackPolicy;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    event = ((api.I4.SceneDialogViewModel$i) event).d();
                    ((api.C4.SceneDialogPackager$h) self).l(event);
                    return;
                case 22:
                    event = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Wrong count of inflaters";
                    ((api.java.lang.IllegalArgumentException) event).$init(o0);
                    throw (Throwable) event;
            }
        }
    }
}
