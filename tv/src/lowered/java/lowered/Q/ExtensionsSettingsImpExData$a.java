package lowered.Q;

/** ExtensionsSettingsImpExData.kt (Q.c$a) */
public final class ExtensionsSettingsImpExData$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.Q.ExtensionsSettingsImpExData$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Q.ExtensionsSettingsImpExData$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LQ/c; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null;
        int i2 = 0, i4 = 0, i6 = 0, i8 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        long l5 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.J.DataKey.ExtensionsEnabled;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o1 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o2 = api.J.DataKey.Extensions;
                    o2 = ((api.J.DataKey) o2).getIdentifier();
                    o3 = api.Q.ExtensionsSettingsImpExData$a$a.e;
                    o0 = ((api.f3.DeserializedJsonView) o0).m(o2, o3);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 25; continue; }
                case 1:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 25; continue; }
                case 2:
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 24; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.Q.ExtensionImpExEntry.class);
                    o5 = ((api.Q.ExtensionImpExEntry) o4).a();
                    o14 = api.A.Extension.$allocate();
                    if (o5 == null) { block = 6; continue; }
                case 5:
                    o6 = ((api.Q.ExtensionMetaImpExEntry) o5).d();
                    o7 = o6;
                    block = 7; continue;
                case 6:
                    o7 = o2;
                case 7:
                    if (o5 == null) { block = 11; continue; }
                case 8:
                    o6 = ((api.Q.ExtensionMetaImpExEntry) o5).a();
                    if (o6 == null) { block = 11; continue; }
                case 9:
                    i6 = ((api.java.lang.Boolean) o6).booleanValue();
                case 10:
                    i8 = i6;
                    block = 12; continue;
                case 11:
                    i6 = 0;
                    o6 = null;
                    block = 10; continue;
                case 12:
                    o11 = api.A.ExtensionMeta.$allocate();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    o6 = ((api.Q.ExtensionMetaImpExEntry) o5).c();
                    o16 = o6;
                    block = 15; continue;
                case 14:
                    o16 = o2;
                case 15:
                    if (o5 == null) { block = 17; continue; }
                case 16:
                    o6 = ((api.Q.ExtensionMetaImpExEntry) o5).d();
                    o22 = o6;
                    block = 18; continue;
                case 17:
                    o22 = o2;
                case 18:
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    o15 = o11;
                    ((api.A.ExtensionMeta) o15).$init(o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26);
                    if (o5 == null) { block = 22; continue; }
                case 19:
                    o5 = ((api.Q.ExtensionMetaImpExEntry) o5).b();
                    if (o5 == null) { block = 22; continue; }
                case 20:
                    l5 = ((api.java.lang.Long) o5).longValue();
                case 21:
                    l12 = l5;
                    block = 23; continue;
                case 22:
                    l5 = 0L;
                    block = 21; continue;
                case 23:
                    o9 = "";
                    o10 = "";
                    o6 = o14;
                    ((api.A.Extension) o6).$init(o7, i8, o9, o10, o11, l12);
                    o4 = api.m6.Tuples$t.a(o4, o14);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 3; continue;
                case 24:
                    o2 = o3;
                case 25:
                    o0 = api.Q.ExtensionsSettingsImpExData.$allocate();
                    ((api.Q.ExtensionsSettingsImpExData) o0).$init(o1, o2);
                    return o0;
            }
        }
    }

    /** c()LQ/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Q.ExtensionsSettingsImpExData.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q.ExtensionsSettingsImpExData) o0).$init(o1, o1);
        return o0;
    }
}
