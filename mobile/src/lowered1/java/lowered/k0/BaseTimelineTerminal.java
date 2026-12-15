package lowered.k0;

/** BaseTimelineTerminal.kt (k0.a) */
public abstract class BaseTimelineTerminal {
    /** Lk0/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    public int a;
    /** Ln4/n; */
    public Object point;

    /** c(Landroid/net/Uri;)LL/j; */
    public abstract Object c(Object uri);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.BaseTimelineTerminal$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.BaseTimelineTerminal$a) o0).$init(o1);
        api.k0.BaseTimelineTerminal.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.k0.TimelineTerminal.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.k0.BaseTimelineTerminal.d = o0;
        return;
    }

    /** <init>(ILn4/n;)V */
    public static void initialize(Object self, int id, Object point) throws Throwable {
        Object o0 = null;
        o0 = "point";
        api.kotlin.jvm.internal.Intrinsics.g(point, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k0.BaseTimelineTerminal) self).a = id;
        ((api.k0.BaseTimelineTerminal) self).point = point;
        return;
    }

    /** a(Landroid/net/Uri;)LL/j; */
    public static Object a(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = api.k0.BaseTimelineTerminal.d;
                case 1:
                    try {
                        uri = ((api.k0.BaseTimelineTerminal) self).c(uri);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    uri = caughtError;
                    i1 = ((api.k0.BaseTimelineTerminal) self).getId();
                    o2 = ((api.k0.BaseTimelineTerminal) self).getPoint();
                    i2 = ((api.n4.TimelinePoint) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The error occurred while loading the cross dimensional ImpEx space, Terminal ID: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o1 = ", Timeline point ID: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).error(o1, uri);
                    iA1 = 0;
                    uri = null;
                case 4:
                    return uri;
            }
        }
    }

    /** b()Ln4/n; */
    public static Object getPoint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k0.BaseTimelineTerminal) self).point;
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;Ll4/c;)Z */
    public static int d(Object self, Object path, Object content, Object fsAdapter) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "path";
                    api.kotlin.jvm.internal.Intrinsics.g(path, o0);
                    o0 = "content";
                    api.kotlin.jvm.internal.Intrinsics.g(content, o0);
                    o0 = "fsAdapter";
                    api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
                    o0 = ((api.l4.FileSystemAdapter) fsAdapter).s();
                    path = ((api.l4.Url) o0).b(path);
                    i0 = ((api.l4.FileSystemAdapter) fsAdapter).o(path);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.l4.FileSystemAdapter) fsAdapter).g(path);
                case 2:
                    iA1 = ((api.l4.FileSystemAdapter) fsAdapter).j(path, content);
                    return iA1;
            }
        }
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k0.BaseTimelineTerminal) self).a;
        return i0;
    }
}
