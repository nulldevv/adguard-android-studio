package lowered.e2;

/** DataConverters.kt (e2.a) */
public final class DataConverters {
    /** Le2/a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object asianLocales;
    /** Ljava/util/Set; */
    public static Object hindiLocales;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = api.e2.DataConverters.$allocate();
        ((api.e2.DataConverters) o0).$init();
        api.e2.DataConverters.a = o0;
        o6 = "zh";
        o7 = "ja";
        o1 = "ko-KO";
        o2 = "ko";
        o3 = "zh-rCN";
        o4 = "zh-rTW";
        o5 = "zh-rHK";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.n6.V.i(o0);
        api.e2.DataConverters.asianLocales = o0;
        o0 = "hi";
        o0 = api.n6.V.c(o0);
        api.e2.DataConverters.hindiLocales = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Le2/a;LB4/f;Le2/a$a;ILjava/lang/Object;)Lu4/b; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.e2.DataConverters$a.SinceZeroOrLess;
                case 2:
                    arg1 = ((api.e2.DataConverters) arg1).a(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(LB4/f;Le2/a$a;)Lu4/b; */
    public static Object a(Object self, Object localization, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                    i3 = 1;
                    i4 = 2;
                    o5 = "localization";
                    api.kotlin.jvm.internal.Intrinsics.f(localization, o5);
                    o5 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.f(strategy, o5);
                    o5 = ((api.B4.Localization) localization).a();
                    o5 = ((api.B4.LocaleInfo) o5).a();
                    localization = ((api.B4.Localization) localization).a();
                    localization = ((api.B4.LocaleInfo) localization).c();
                    localization = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) localization};
                    localization = api.n6.V.i(localization);
                    o5 = api.e2.DataConverters.asianLocales;
                    o5 = api.n6.q.d1(o5);
                    o6 = ((api.java.lang.Iterable) localization).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 4; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o6).next();
                    i7 = ((api.java.util.Set) o5).contains(o7);
                    if (i7 == 0) { block = 1; continue; }
                case 3:
                    localization = api.e2.DataConverters$b.Asian;
                    block = 9; continue;
                case 4:
                    o5 = api.e2.DataConverters.hindiLocales;
                    o5 = api.n6.q.d1(o5);
                    localization = ((api.java.lang.Iterable) localization).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) localization).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) localization).next();
                    i6 = ((api.java.util.Set) o5).contains(o6);
                    if (i6 == 0) { block = 5; continue; }
                case 7:
                    localization = api.e2.DataConverters$b.Hindi;
                    block = 9; continue;
                case 8:
                    localization = api.e2.DataConverters$b.General;
                case 9:
                    o5 = api.e2.DataConverters$c.b;
                    iA1 = ((api.java.lang.Enum) localization).ordinal();
                    iA1 = ((int[]) o5)[iA1];
                    if (iA1 == i3) { block = 23; continue; }
                case 10:
                    if (iA1 == i4) { block = 18; continue; }
                case 11:
                    if (iA1 != i2) { block = 17; continue; }
                case 12:
                    localization = api.e2.DataConverters$c.a;
                    iA2 = ((api.java.lang.Enum) strategy).ordinal();
                    iA1 = ((int[]) localization)[iA2];
                    if (iA1 == i3) { block = 16; continue; }
                case 13:
                    if (iA1 != i4) { block = 15; continue; }
                case 14:
                    localization = api.w4.NumberDegreeConverter.$allocate();
                    strategy = new api.w4.NumberDegreeSchema[i2];
                    o0 = api.w4.NumberDegreeSchema$l.b;
                    ((Object[]) strategy)[i1] = o0;
                    o0 = api.w4.NumberDegreeSchema$g.b;
                    ((Object[]) strategy)[i3] = o0;
                    o0 = api.w4.NumberDegreeSchema$c.b;
                    ((Object[]) strategy)[i4] = o0;
                    strategy = api.n6.q.p(strategy);
                    o0 = api.w4.NumberDegreeUnit.Units;
                    ((api.w4.NumberDegreeConverter) localization).$init(strategy, o0);
                    block = 28; continue;
                case 15:
                    localization = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) localization).$init();
                    throw (Throwable) localization;
                case 16:
                    localization = api.w4.NumberDegreeConverter.$allocate();
                    ((api.w4.NumberDegreeConverter) localization).$init();
                    block = 28; continue;
                case 17:
                    localization = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) localization).$init();
                    throw (Throwable) localization;
                case 18:
                    localization = api.e2.DataConverters$c.a;
                    iA2 = ((api.java.lang.Enum) strategy).ordinal();
                    iA1 = ((int[]) localization)[iA2];
                    if (iA1 == i3) { block = 22; continue; }
                case 19:
                    if (iA1 != i4) { block = 21; continue; }
                case 20:
                    localization = api.w4.HindiNumberDegreeConverter.$allocate();
                    strategy = new api.w4.NumberDegreeSchema[i0];
                    o0 = api.w4.NumberDegreeSchema$l.b;
                    ((Object[]) strategy)[i1] = o0;
                    o0 = api.w4.NumberDegreeSchema$g.b;
                    ((Object[]) strategy)[i3] = o0;
                    o0 = api.w4.NumberDegreeSchema$i.b;
                    ((Object[]) strategy)[i4] = o0;
                    o0 = api.w4.NumberDegreeSchema$h.b;
                    ((Object[]) strategy)[i2] = o0;
                    strategy = api.n6.q.p(strategy);
                    o0 = api.w4.NumberDegreeUnit.Units;
                    ((api.w4.HindiNumberDegreeConverter) localization).$init(strategy, o0);
                    block = 28; continue;
                case 21:
                    localization = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) localization).$init();
                    throw (Throwable) localization;
                case 22:
                    localization = api.w4.HindiNumberDegreeConverter.$allocate();
                    ((api.w4.HindiNumberDegreeConverter) localization).$init();
                    block = 28; continue;
                case 23:
                    localization = api.e2.DataConverters$c.a;
                    iA2 = ((api.java.lang.Enum) strategy).ordinal();
                    iA1 = ((int[]) localization)[iA2];
                    if (iA1 == i3) { block = 27; continue; }
                case 24:
                    if (iA1 != i4) { block = 26; continue; }
                case 25:
                    localization = api.w4.AsianNumberDegreeConverter.$allocate();
                    strategy = new api.w4.NumberDegreeSchema[i0];
                    o0 = api.w4.NumberDegreeSchema$l.b;
                    ((Object[]) strategy)[i1] = o0;
                    o0 = api.w4.NumberDegreeSchema$g.b;
                    ((Object[]) strategy)[i3] = o0;
                    o0 = api.w4.NumberDegreeSchema$d.b;
                    ((Object[]) strategy)[i4] = o0;
                    o0 = api.w4.NumberDegreeSchema$b.b;
                    ((Object[]) strategy)[i2] = o0;
                    strategy = api.n6.q.p(strategy);
                    o0 = api.w4.NumberDegreeUnit.Units;
                    ((api.w4.AsianNumberDegreeConverter) localization).$init(strategy, o0);
                    block = 28; continue;
                case 26:
                    localization = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) localization).$init();
                    throw (Throwable) localization;
                case 27:
                    localization = api.w4.AsianNumberDegreeConverter.$allocate();
                    ((api.w4.AsianNumberDegreeConverter) localization).$init();
                case 28:
                    return localization;
            }
        }
    }
}
