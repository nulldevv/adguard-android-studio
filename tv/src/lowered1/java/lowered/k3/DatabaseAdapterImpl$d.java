package lowered.k3;

/** DatabaseAdapterImpl.kt (k3.b$d) */
public final class DatabaseAdapterImpl$d {
    /** Lk3/b; */
    public Object e;
    public boolean i;

    /** <init>(Lk3/b;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.k3.DatabaseAdapterImpl$d) self).e = arg1;
        ((api.k3.DatabaseAdapterImpl$d) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ll3/b;)Ljava/lang/CharSequence; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "col";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.k3.DatabaseAdapterImpl$d) self).e;
                    o1 = ((api.l3.ColumnInfo) arg1).getColumnType();
                    o0 = api.k3.DatabaseAdapterImpl.g0(o0, o1);
                    i1 = ((api.k3.DatabaseAdapterImpl$d) self).i;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.l3.ColumnInfo) arg1).getConstraints();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.l3.ColumnConstraint.class);
                    i4 = (o4 instanceof api.l3.ColumnConstraint$d ? 1 : 0);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 5:
                    o3 = o2;
                    block = 7; continue;
                case 6:
                    o2 = ((api.l3.ColumnInfo) arg1).getConstraints();
                    block = 5; continue;
                case 7:
                    o9 = api.k3.DatabaseAdapterImpl$d$a.$allocate();
                    o1 = ((api.k3.DatabaseAdapterImpl$d) self).e;
                    ((api.k3.DatabaseAdapterImpl$d$a) o9).$init(o1);
                    i10 = 28;
                    i11 = 0;
                    o11 = null;
                    o4 = " ";
                    o5 = " ";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o1 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    arg1 = ((api.l3.ColumnInfo) arg1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg1 = api.V7.o.c1(arg1);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.l3.ColumnInfo.class);
        arg1 = ((api.k3.DatabaseAdapterImpl$d) self).a(arg1);
        return arg1;
    }
}
