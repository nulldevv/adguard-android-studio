package lowered.t0;

/** Adaptation_N90.kt (t0.a) */
public final class Adaptation_N90 {
    /** Lt0/a$a; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object context;
    /** Lm6/g; */
    public Object fsAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t0.Adaptation_N90$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t0.Adaptation_N90$a) o0).$init(o1);
        api.t0.Adaptation_N90.f = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.t0.Adaptation_N90.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.t0.Adaptation_N90.g = o0;
        return;
    }

    /** <init>(Lq3/g;Landroid/content/Context;)V */
    public static void initialize(Object self, Object adapterFactory, Object context) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.f(adapterFactory, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.q3.Adaptation) self).$init(adapterFactory);
        ((api.t0.Adaptation_N90) self).context = context;
        context = api.t0.Adaptation_N90$b.$allocate();
        ((api.t0.Adaptation_N90$b) context).$init(adapterFactory);
        adapterFactory = api.m6.h.a(context);
        ((api.t0.Adaptation_N90) self).fsAdapter = adapterFactory;
        return;
    }

    /** d()Lo3/a; */
    public static Object getFsAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t0.Adaptation_N90) self).fsAdapter;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o3.FileSystemAdapter.class);
        return o0;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t0.Adaptation_N90) self).getFsAdapter();
                    o0 = ((api.o3.FileSystemAdapter) o0).q();
                    o1 = "files";
                    o0 = ((api.o3.Url) o0).b(o1);
                    o1 = "userscripts";
                    o0 = ((api.o3.Url) o0).b(o1);
                    o1 = ((api.t0.Adaptation_N90) self).getFsAdapter();
                    i1 = ((api.o3.FileSystemAdapter) o1).r(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.t0.Adaptation_N90.g;
                    o1 = "Userscripts directory doesn\'t exist, skipping adaptation";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.q3.AdaptationResult$c.$allocate();
                    o1 = "Userscripts directory doesn\'t exist";
                    ((api.q3.AdaptationResult$c) o0).$init(o1);
                    return o0;
                case 2:
                    o1 = "AdGuard Extra.meta";
                    o2 = "Disable AMP.meta";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o1 = api.n6.V.i(o1);
                    o2 = ((api.t0.Adaptation_N90) self).getFsAdapter();
                    o0 = ((api.o3.FileSystemAdapter) o2).c(o0);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.o3.Url.class);
                    o6 = ((api.o3.Url) o5).c();
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    o9 = ".meta";
                    i4 = api.V7.o.w(o6, o9, i4, i7, o8);
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    o4 = ((api.o3.Url) o5).c();
                    i4 = ((api.java.util.Set) o1).contains(o4);
                    if (i4 != 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 7:
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 29; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.o3.Url.class);
                    o2 = ((api.t0.Adaptation_N90) self).getFsAdapter();
                    o2 = ((api.o3.FileSystemAdapter) o2).g(o1);
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    o3 = api.org.json.JSONObject.$allocate();
                    ((api.org.json.JSONObject) o3).$init(o2);
                    o2 = "grant";
                    o2 = ((api.org.json.JSONObject) o3).optJSONArray(o2);
                    if (o2 == null) { block = 19; continue; }
                case 12:
                    i5 = ((api.org.json.JSONArray) o2).length();
                    o5 = api.H6.l.o(i4, i5);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.n6.q.x(o5, i7);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 13:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 15; continue; }
                case 14:
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.n6.PrimitiveIterators$I.class);
                    i7 = ((api.n6.PrimitiveIterators$I) o7).nextInt();
                    o7 = ((api.org.json.JSONArray) o2).optString(i7);
                    o8 = "optString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                    o7 = api.V7.o.c1(o7);
                    o7 = ((api.java.lang.Object) o7).$toString();
                    ((api.java.util.Collection) o6).add(o7);
                    block = 13; continue;
                case 15:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o5 = ((api.java.lang.Iterable) o6).iterator();
                case 16:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 20; continue; }
                case 17:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i7 = ((api.java.lang.CharSequence) o7).length();
                    if (i7 <= 0) { block = 16; continue; }
                case 18:
                    ((api.java.util.Collection) o2).add(o6);
                    block = 16; continue;
                case 19:
                    o2 = api.n6.q.m();
                case 20:
                    i5 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 23; continue; }
                case 21:
                    i5 = ((api.java.util.Collection) o2).isEmpty();
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    i2 = i4;
                    block = 28; continue;
                case 23:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 24:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 22; continue; }
                case 25:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = "GM_addElement";
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i6 != 0) { block = 27; continue; }
                case 26:
                    o6 = "GM.addElement";
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i5 == 0) { block = 24; continue; }
                case 27:
                    i2 = 1;
                case 28:
                    o5 = "unsafe_csp_required";
                    ((api.org.json.JSONObject) o3).put$2(o5, i2);
                    o2 = ((api.t0.Adaptation_N90) self).getFsAdapter();
                    o3 = ((api.org.json.JSONObject) o3).$toString();
                    o5 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o5);
                    ((api.o3.FileSystemAdapter) o2).l(o1, o3);
                    block = 8; continue;
                case 29:
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
            }
        }
    }
}
