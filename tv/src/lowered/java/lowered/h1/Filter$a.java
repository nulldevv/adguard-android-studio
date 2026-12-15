package lowered.h1;

/** Filter.kt (h1.a$a) */
public final class Filter$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.h1.Filter$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.h1.Filter$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Lh1/a; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i8 = 0, i10 = 0, i12 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = "id";
                    o0 = ((api.f3.DeserializedJsonView) view).b(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i3 = i0;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    o0 = "displayOrder";
                    o0 = ((api.f3.DeserializedJsonView) view).b(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i4 = i0;
                    block = 6; continue;
                case 5:
                    i4 = i1;
                case 6:
                    o0 = "name";
                    o0 = ((api.f3.DeserializedJsonView) view).o(o0);
                    o2 = "";
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o5 = o2;
                    block = 9; continue;
                case 8:
                    o5 = o0;
                case 9:
                    o0 = "description";
                    o6 = ((api.f3.DeserializedJsonView) view).o(o0);
                    o0 = "version";
                    o0 = ((api.f3.DeserializedJsonView) view).o(o0);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o7 = o2;
                    block = 12; continue;
                case 11:
                    o7 = o0;
                case 12:
                    o0 = "group";
                    o0 = ((api.f3.DeserializedJsonView) view).o(o0);
                    i8 = 0;
                    o8 = null;
                    if (o0 == null) { block = 18; continue; }
                case 13:
                    o9 = api.com.adguard.android.model.filter.FilterGroup.values();
                    i10 = java.lang.reflect.Array.getLength(o9);
                case 14:
                    if (i1 >= i10) { block = 18; continue; }
                case 15:
                    o11 = ((Object[]) o9)[i1];
                    o12 = ((api.java.lang.Enum) o11).name();
                    i12 = api.kotlin.jvm.internal.Intrinsics.a(o12, o0);
                    if (i12 == 0) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    i1 = i1 + 1;
                    block = 14; continue;
                case 18:
                    o11 = o8;
                case 19:
                    o0 = "subscriptionUrl";
                    o9 = ((api.f3.DeserializedJsonView) view).o(o0);
                    o0 = "homepage";
                    o0 = ((api.f3.DeserializedJsonView) view).o(o0);
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    o10 = o2;
                    block = 22; continue;
                case 21:
                    o10 = o0;
                case 22:
                    o0 = "lastTimeDownloaded";
                    o0 = ((api.f3.DeserializedJsonView) view).a(o0);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    o2 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o2).$init(l0);
                    o12 = o2;
                    block = 25; continue;
                case 24:
                    o12 = o8;
                case 25:
                    o0 = "tags";
                    o1 = api.h1.Filter$a$a.e;
                    view = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (view == null) { block = 28; continue; }
                case 26:
                    view = api.n6.q.j0(view);
                    if (view == null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    view = api.n6.q.m();
                case 29:
                    o0 = api.h1.Filter.$allocate();
                    o2 = o0;
                    o8 = o11;
                    o11 = view;
                    ((api.h1.Filter) o2).$init(i3, i4, o5, o6, o7, o8, o9, o10, o11, o12);
                    return o0;
            }
        }
    }
}
