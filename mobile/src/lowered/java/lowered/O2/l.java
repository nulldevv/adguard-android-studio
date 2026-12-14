package lowered.O2;

/** O2.l */
public final class l {
    /** LO2/l$a; */
    public static Object e;
    /** Ljava/util/Set; */
    public Object a;
    /** LO2/m; */
    public Object b;
    /** Landroid/net/Uri; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.O2.l$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O2.l$a) o0).$init(o1);
        api.O2.l.e = o0;
        return;
    }

    /** <init>(Ljava/util/Set;LO2/m;Landroid/net/Uri;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "skipped";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "pendingCheck";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "selectedCategories";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O2.l) self).a = arg1;
        ((api.O2.l) self).b = arg2;
        ((api.O2.l) self).c = arg3;
        ((api.O2.l) self).d = arg4;
        return;
    }

    /** a()LO2/m; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.l) self).b;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.l) self).d;
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.l) self).a;
        return o0;
    }

    /** d()Landroid/net/Uri; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.l) self).c;
        return o0;
    }

    /** e(Landroid/os/Bundle;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.O2.l) self).a;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.O2.n.class);
                    o3 = ((api.java.lang.Enum) o3).name();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    o3 = new api.java.lang.String[i0];
                    o1 = ((api.java.util.Collection) o1).toArray(o3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String[].class);
                    o3 = "pending_import.skipped";
                    ((api.android.os.BaseBundle) arg1).putStringArray(o3, o1);
                    o1 = ((api.O2.l) self).b;
                    o1 = ((api.java.lang.Enum) o1).name();
                    o3 = "pending_import.pending_check";
                    ((api.android.os.BaseBundle) arg1).putString(o3, o1);
                    o1 = ((api.O2.l) self).c;
                    o1 = ((api.android.net.Uri) o1).$toString();
                    o3 = "pending_import.uri";
                    ((api.android.os.BaseBundle) arg1).putString(o3, o1);
                    o1 = ((api.O2.l) self).d;
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.L.a.class);
                    o2 = ((api.java.lang.Enum) o2).name();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 4; continue;
                case 6:
                    o0 = new api.java.lang.String[i0];
                    o0 = ((api.java.util.Collection) o3).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    o1 = "pending_import.selected_categories";
                    ((api.android.os.BaseBundle) arg1).putStringArray(o1, o0);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.O2.l ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.l.class);
                    o1 = ((api.O2.l) self).a;
                    o3 = ((api.O2.l) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.O2.l) self).b;
                    o3 = ((api.O2.l) arg1).b;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.O2.l) self).c;
                    o3 = ((api.O2.l) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.O2.l) self).d;
                    arg1 = ((api.O2.l) arg1).d;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.O2.l) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.O2.l) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.O2.l) self).c;
        i1 = ((api.android.net.Uri) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.O2.l) self).d;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.O2.l) self).a;
        o1 = ((api.O2.l) self).b;
        o2 = ((api.O2.l) self).c;
        o3 = ((api.O2.l) self).d;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "PendingImport(skipped=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", pendingCheck=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", uri=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", selectedCategories=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
