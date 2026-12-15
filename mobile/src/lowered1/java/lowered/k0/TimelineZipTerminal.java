package lowered.k0;

/** TimelineZipTerminal.kt (k0.g) */
public final class TimelineZipTerminal {
    /** Lk0/g$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Lr4/m; */
    public Object zipper;
    /** Ll0/a; */
    public Object zipStructure;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.TimelineZipTerminal$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.TimelineZipTerminal$a) o0).$init(o1);
        api.k0.TimelineZipTerminal.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.k0.TimelineZipTerminal.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.k0.TimelineZipTerminal.h = o0;
        return;
    }

    /** <init>(ILn4/n;Lr4/m;)V */
    public static void initialize(Object self, int id, Object point, Object zipper) throws Throwable {
        Object o0 = null;
        o0 = "point";
        api.kotlin.jvm.internal.Intrinsics.g(point, o0);
        o0 = "zipper";
        api.kotlin.jvm.internal.Intrinsics.g(zipper, o0);
        ((api.k0.BaseTimelineTerminal) self).$init(id, point);
        ((api.k0.TimelineZipTerminal) self).zipper = zipper;
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k0.TimelineZipTerminal) self).zipStructure = o0;
        o0 = api.k0.TimelineZipTerminal.h;
        o1 = "ZIP structure cleared";
        ((api.C3.Logger) o0).debug(o1);
        return;
    }

    /** f(Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object f(Object self, Object predicate) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "predicate";
                    api.kotlin.jvm.internal.Intrinsics.g(predicate, o0);
                    o0 = ((api.k0.TimelineZipTerminal) self).zipStructure;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.k0.TimelineZipTerminal$b.$allocate();
                    ((api.k0.TimelineZipTerminal$b) o1).$init(predicate);
                    predicate = ((api.l0.ZipStructure) o0).b(o1);
                    if (predicate != null) { block = 3; continue; }
                case 2:
                    predicate = api.f7.q.m();
                case 3:
                    return predicate;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/util/List; */
    public static Object g(Object self, Object dirPath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dirPath";
                    api.kotlin.jvm.internal.Intrinsics.g(dirPath, o0);
                    o0 = ((api.k0.TimelineZipTerminal) self).zipStructure;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    dirPath = ((api.l0.ZipStructure) o0).c(dirPath);
                    if (dirPath == null) { block = 6; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    dirPath = ((api.java.lang.Iterable) dirPath).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) dirPath).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) dirPath).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.r4.ZipEntryInfo.class);
                    i2 = ((api.r4.ZipEntryInfo) o2).b();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 6:
                    o0 = api.f7.q.m();
                case 7:
                    return o0;
            }
        }
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k0.TimelineZipTerminal) self).zipStructure;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l0.ZipStructure) o0).e();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.f7.q.m();
                case 3:
                    return o0;
            }
        }
    }

    /** i(Landroid/net/Uri;)Z */
    public static int i(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = ((api.android.net.Uri) uri).getScheme();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    i2 = 0x2ff57c;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = "file";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.android.net.Uri) uri).getPath();
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    o0 = ((api.android.net.Uri) uri).$toString();
                    block = 7; continue;
                case 6:
                    o0 = ((api.android.net.Uri) uri).$toString();
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = api.l0.ZipStructure.c;
                    o2 = ((api.k0.TimelineZipTerminal) self).zipper;
                    o0 = ((api.l0.ZipStructure$a) o1).b(o2, o0);
                    ((api.k0.TimelineZipTerminal) self).zipStructure = o0;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.k0.TimelineZipTerminal.h;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to load ZIP structure from URI: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(uri);
                    uri = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(uri);
                    iA1 = 0;
                    uri = null;
                    return iA1;
                case 9:
                    uri = api.k0.TimelineZipTerminal.h;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.l0.ZipStructure) o0).getSize();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Loaded ZIP structure: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = " entries";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) uri).info(o0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** j(Ljava/lang/String;)[B */
    public static Object j(Object self, Object relativePath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "relativePath";
                    api.kotlin.jvm.internal.Intrinsics.g(relativePath, o0);
                    o0 = ((api.k0.TimelineZipTerminal) self).zipStructure;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    relativePath = api.k0.TimelineZipTerminal.h;
                    o0 = "ZIP structure not loaded, call loadZipStructure() first";
                    ((api.C3.Logger) relativePath).warn(o0);
                    return o1;
                case 2:
                    i2 = 1;
                    o2 = new char[i2];
                    i3 = 47;
                    i4 = 0;
                    o4 = null;
                    ((char[]) o2)[i4] = (char) i3;
                    relativePath = api.N8.o.g1(relativePath, o2);
                    o2 = ((api.l0.ZipStructure) o0).d(relativePath);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = api.k0.TimelineZipTerminal.h;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "File not found in ZIP: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(relativePath);
                    relativePath = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(relativePath);
                    return o1;
                case 4:
                    relativePath = ((api.k0.TimelineZipTerminal) self).zipper;
                    o0 = ((api.l0.ZipStructure) o0).getZipPath();
                    o1 = ((api.r4.ZipEntryInfo) o2).a();
                    relativePath = ((api.r4.Zipper) relativePath).a(o0, o1);
                    if (relativePath == null) { block = 6; continue; }
                case 5:
                    o0 = api.k0.TimelineZipTerminal.h;
                    o1 = ((api.r4.ZipEntryInfo) o2).a();
                    i2 = java.lang.reflect.Array.getLength(relativePath);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Read file ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " (";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o1 = " bytes)";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    block = 7; continue;
                case 6:
                    o0 = api.k0.TimelineZipTerminal.h;
                    o1 = ((api.r4.ZipEntryInfo) o2).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to read file \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\' from ZIP";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).warn(o1);
                case 7:
                    return relativePath;
            }
        }
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object relativePath) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "relativePath";
                    api.kotlin.jvm.internal.Intrinsics.g(relativePath, o0);
                    relativePath = ((api.k0.TimelineZipTerminal) self).j(relativePath);
                    if (relativePath == null) { block = 2; continue; }
                case 1:
                    relativePath = api.N8.o.r(relativePath);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    relativePath = null;
                case 3:
                    return relativePath;
            }
        }
    }
}
