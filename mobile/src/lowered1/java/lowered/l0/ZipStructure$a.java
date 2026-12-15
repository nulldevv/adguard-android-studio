package lowered.l0;

/** ZipStructure.kt (l0.a$a) */
public final class ZipStructure$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.l0.ZipStructure$a) self).$init();
        return;
    }

    /** a(Ll0/a$a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l0.ZipStructure$a) arg1).c(arg2);
        return arg1;
    }

    /** b(Lr4/m;Ljava/lang/String;)Ll0/a; */
    public static Object b(Object self, Object zipper, Object zipPath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zipper";
                    api.kotlin.jvm.internal.Intrinsics.g(zipper, o0);
                    o0 = "zipPath";
                    api.kotlin.jvm.internal.Intrinsics.g(zipPath, o0);
                    zipper = ((api.r4.Zipper) zipper).c(zipPath);
                    i0 = 0;
                    o0 = null;
                    if (zipper != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    o2 = ((api.java.lang.Iterable) zipper).iterator();
                    i3 = 0;
                    o3 = null;
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.r4.ZipEntryInfo.class);
                    o5 = api.l0.ZipStructure.c;
                    o6 = ((api.r4.ZipEntryInfo) o4).a();
                    o5 = ((api.l0.ZipStructure$a) o5).c(o6);
                    i6 = ((api.java.util.Map) o1).containsKey(o5);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    o6 = api.l0.ZipStructure.a();
                    o7 = ((api.r4.ZipEntryInfo) o4).a();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Duplicate entry found in ZIP: ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = " (normalized: ";
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    o7 = ")";
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.C3.Logger) o6).warn(o7);
                    i3 = i3 + 1;
                case 6:
                    ((api.java.util.Map) o1).put(o5, o4);
                    block = 3; continue;
                case 7:
                    if (i3 <= 0) { block = 9; continue; }
                case 8:
                    o2 = api.l0.ZipStructure.a();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "ZIP contains ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = " duplicate entries";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).warn(o3);
                case 9:
                    o2 = api.l0.ZipStructure.a();
                    i3 = ((api.java.util.Map) o1).size();
                    iA1 = ((api.java.util.List) zipper).size();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Loaded ZIP structure: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = " unique entries from ";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(iA1);
                    zipper = " total";
                    ((api.java.lang.StringBuilder) o4).append(zipper);
                    zipper = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).debug(zipper);
                    zipper = api.l0.ZipStructure.$allocate();
                    ((api.l0.ZipStructure) zipper).$init(zipPath, o1, o0);
                    return zipper;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object path) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i1 = 92;
        i2 = 47;
        i3 = 0;
        o3 = null;
        o0 = path;
        path = api.N8.o.D(o0, i1, i2, i3, i4, o5);
        i0 = 1;
        o0 = new char[i0];
        i1 = 47;
        i2 = 0;
        o2 = null;
        ((char[]) o0)[i2] = (char) i1;
        path = api.N8.o.g1(path, o0);
        return path;
    }
}
