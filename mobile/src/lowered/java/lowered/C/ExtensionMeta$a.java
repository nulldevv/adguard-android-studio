package lowered.C;

/** ExtensionMeta.kt (C.c$a) */
public final class ExtensionMeta$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.C.ExtensionMeta$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.C.ExtensionMeta$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LC/c; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null, o24 = null, o25 = null;
        int i2 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = "name";
                    o3 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "description";
                    o4 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "version";
                    o5 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "match";
                    o2 = api.C.ExtensionMeta$a$c.e;
                    o1 = ((api.c4.DeserializedJsonView) o0).m(o1, o2);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f7.q.i0(o1);
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                case 3:
                    o1 = "include";
                    o7 = api.C.ExtensionMeta$a$b.e;
                    o1 = ((api.c4.DeserializedJsonView) o0).m(o1, o7);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.f7.q.i0(o1);
                    o7 = o1;
                    block = 6; continue;
                case 5:
                    i7 = 0;
                    o7 = null;
                case 6:
                    o1 = "exclude";
                    o8 = api.C.ExtensionMeta$a$a.e;
                    o1 = ((api.c4.DeserializedJsonView) o0).m(o1, o8);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = api.f7.q.i0(o1);
                    o8 = o1;
                    block = 9; continue;
                case 8:
                    i8 = 0;
                    o8 = null;
                case 9:
                    o1 = "downloadURL";
                    o9 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "updateURL";
                    o10 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "homepageURL";
                    o11 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "is_style";
                    o12 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = "unsafe_csp_required";
                    o13 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    o14 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o14).$init();
                    o15 = ((api.c4.DeserializedJsonView) view).i();
                    if (o15 == null) { block = 28; continue; }
                case 10:
                    o15 = ((api.java.lang.Iterable) o15).iterator();
                case 11:
                    i16 = ((api.java.util.Iterator) o15).hasNext();
                    if (i16 == 0) { block = 28; continue; }
                case 12:
                    o16 = ((api.java.util.Iterator) o15).next();
                    o2 = o16;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o16 = o15;
                    o15 = "name:";
                    o23 = o13;
                    i13 = 0;
                    o13 = null;
                    o24 = o12;
                    i12 = 2;
                    o25 = o11;
                    i11 = 0;
                    o11 = null;
                    i15 = api.N8.o.K(o2, o15, i13, i12, o11);
                    i11 = 1;
                    o17 = ":";
                    if (i15 == 0) { block = 20; continue; }
                case 13:
                    o13 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    if (o13 == null) { block = 19; continue; }
                case 14:
                    o18 = new api.java.lang.String[] {(api.java.lang.String) o17};
                    i21 = 6;
                    i22 = 0;
                    o22 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o17 = o2;
                    o2 = api.N8.o.D0(o17, o18, i19, i20, i21, o22);
                    i15 = ((api.java.util.List) o2).size();
                    if (i15 != i12) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i2 = 0;
                    o2 = null;
                case 17:
                    if (o2 == null) { block = 19; continue; }
                case 18:
                    o2 = ((api.java.util.List) o2).get(i11);
                    ((api.java.util.Map) o1).put(o2, o13);
                case 19:
                    i11 = 0;
                    o11 = null;
                    block = 27; continue;
                case 20:
                    o15 = "description:";
                    i11 = 0;
                    o11 = null;
                    i13 = api.N8.o.K(o2, o15, i13, i12, o11);
                    if (i13 == 0) { block = 27; continue; }
                case 21:
                    o13 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    if (o13 == null) { block = 27; continue; }
                case 22:
                    o18 = new api.java.lang.String[] {(api.java.lang.String) o17};
                    i21 = 6;
                    i22 = 0;
                    o22 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o17 = o2;
                    o2 = api.N8.o.D0(o17, o18, i19, i20, i21, o22);
                    i15 = ((api.java.util.List) o2).size();
                    if (i15 != i12) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o2 = o11;
                case 25:
                    if (o2 == null) { block = 27; continue; }
                case 26:
                    i12 = 1;
                    o2 = ((api.java.util.List) o2).get(i12);
                    ((api.java.util.Map) o14).put(o2, o13);
                case 27:
                    o15 = o16;
                    o13 = o23;
                    o12 = o24;
                    o11 = o25;
                    block = 11; continue;
                case 28:
                    o25 = o11;
                    o24 = o12;
                    o23 = o13;
                    o0 = api.C.ExtensionMeta.$allocate();
                    o2 = o0;
                    o11 = o25;
                    o12 = o24;
                    o13 = o23;
                    ((api.C.ExtensionMeta) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13);
                    o2 = api.C.ExtensionMeta.b(o0);
                    ((api.java.util.Map) o2).putAll(o1);
                    o1 = api.C.ExtensionMeta.a(o0);
                    ((api.java.util.Map) o1).putAll(o14);
                    return o0;
            }
        }
    }
}
