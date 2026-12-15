package lowered.N2;

/** ExportViewModel.kt (N2.a$f) */
public final class ExportViewModel$f {
    /** LO2/d$e; */
    public Object e;

    /** <init>(LO2/d$e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.N2.ExportViewModel$f) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LO2/e;)LO2/e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = ((api.O2.ExportUiState$e) arg1).d();
                    i2 = (o1 instanceof api.O2.ExportUiState$a$f$a ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.O2.ExportUiState$a$f$a.class);
                    block = 3; continue;
                case 2:
                    o1 = o3;
                case 3:
                    if (o1 == null) { block = 8; continue; }
                case 4:
                    i2 = ((api.O2.ExportUiState$a$f$a) o1).c();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o3;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o4 = self;
                    block = 15; continue;
                case 9:
                    o2 = ((api.O2.ExportUiState$a$f$a) o1).d();
                    o4 = self;
                    o5 = ((api.N2.ExportViewModel$f) o4).e;
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.f7.q.x(o2, i7);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 11:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.O2.CategoryItem.class);
                    o7 = ((api.O2.CategoryItem) o8).getCategory();
                    o9 = ((api.O2.d$e) o5).a();
                    if (o7 != o9) { block = 13; continue; }
                case 12:
                    i10 = ((api.O2.d$e) o5).b();
                    i15 = 61;
                    i16 = 0;
                    o16 = null;
                    i9 = 0;
                    o9 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o8 = api.O2.CategoryItem.b(o8, o9, i10, i11, o12, o13, i14, i15, o16);
                case 13:
                    ((api.java.util.Collection) o6).add(o8);
                    block = 10; continue;
                case 14:
                    i2 = 0;
                    o2 = null;
                    i5 = 2;
                    o1 = api.O2.ExportUiState$a$f$a.b(o1, o6, i2, i5, o3);
                    i2 = 1;
                    o0 = api.O2.ExportUiState$e.b(o0, o3, o1, i2, o3);
                case 15:
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.O2.ExportUiState$e.class);
        arg1 = ((api.N2.ExportViewModel$f) self).a(arg1);
        return arg1;
    }
}
