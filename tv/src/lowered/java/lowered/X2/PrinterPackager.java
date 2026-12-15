package lowered.X2;

/** PrinterPackager.kt (X2.d) */
public final class PrinterPackager {
    /** Lkotlin/jvm/functions/Function1; */
    public Object print;
    public String title;
    /** LX2/c$d; */
    public Object titleGravity;
    public int columnStartOffset;
    public int columnEndOffset;
    /** Ljava/util/List; */
    public Object columns;
    /** Ljava/util/HashMap; */
    public Object maxLengths;
    /** Ljava/util/ArrayList; */
    public Object rows;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object print) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "print";
        api.kotlin.jvm.internal.Intrinsics.f(print, o0);
        ((api.java.lang.Object) self).$init();
        ((api.X2.PrinterPackager) self).print = print;
        print = api.X2.Printer$d.Center;
        ((api.X2.PrinterPackager) self).titleGravity = print;
        iA1 = 1;
        ((api.X2.PrinterPackager) self).columnStartOffset = iA1;
        ((api.X2.PrinterPackager) self).columnEndOffset = iA1;
        print = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) print).$init();
        ((api.X2.PrinterPackager) self).columns = print;
        print = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) print).$init();
        ((api.X2.PrinterPackager) self).maxLengths = print;
        print = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) print).$init();
        ((api.X2.PrinterPackager) self).rows = print;
        return;
    }

    /** a(Ljava/util/List;)V */
    public static void a(Object self, Object row) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.f(row, o0);
                    o0 = ((api.java.lang.Iterable) row).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = ((api.X2.PrinterPackager) self).maxLengths;
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.String) o2).length();
                    i5 = ((api.X2.PrinterPackager) self).columnStartOffset;
                    i2 = i2 + i5;
                    i5 = ((api.X2.PrinterPackager) self).columnEndOffset;
                    i2 = i2 + i5;
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    if (i4 >= i2) { block = 7; continue; }
                case 6:
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o4 = ((api.X2.PrinterPackager) self).maxLengths;
                    ((api.java.util.Map) o4).put(o1, o2);
                case 7:
                    i1 = i3;
                    block = 1; continue;
                case 8:
                    o0 = ((api.X2.PrinterPackager) self).rows;
                    o1 = api.X2.Printer$b$a.$allocate();
                    ((api.X2.Printer$b$a) o1).$init(row);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** b()I */
    public static int getColumnEndOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X2.PrinterPackager) self).columnEndOffset;
        return i0;
    }

    /** c()I */
    public static int getColumnStartOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X2.PrinterPackager) self).columnStartOffset;
        return i0;
    }

    /** d()Ljava/util/HashMap; */
    public static Object getMaxLengths(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.PrinterPackager) self).maxLengths;
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X2.PrinterPackager) self).rows;
                    o1 = ((api.X2.PrinterPackager) self).columns;
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    o1 = ((api.X2.PrinterPackager) self).columns;
                    i1 = ((api.java.util.List) o1).size();
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 >= i1) { block = 6; continue; }
                case 5:
                    o4 = "";
                    ((api.java.util.ArrayList) o2).add(o4);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    o1 = api.X2.Printer$b$a.$allocate();
                    ((api.X2.Printer$b$a) o1).$init(o2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0;
        o0 = ((api.X2.PrinterPackager) self).print;
        o7 = api.X2.Printer.$allocate();
        o2 = ((api.X2.PrinterPackager) self).title;
        o3 = ((api.X2.PrinterPackager) self).titleGravity;
        o4 = api.X2.Printer$c.$allocate();
        o1 = ((api.X2.PrinterPackager) self).columns;
        o5 = ((api.X2.PrinterPackager) self).rows;
        o6 = ((api.X2.PrinterPackager) self).maxLengths;
        ((api.X2.Printer$c) o4).$init(o1, o5, o6);
        i5 = ((api.X2.PrinterPackager) self).columnStartOffset;
        i6 = ((api.X2.PrinterPackager) self).columnEndOffset;
        o1 = o7;
        ((api.X2.Printer) o1).$init(o2, o3, o4, i5, i6);
        o1 = ((api.X2.Printer) o7).f();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** g(Ljava/util/List;)V */
    public static void setColumns(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X2.PrinterPackager) self).columns = arg1;
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        ((api.X2.PrinterPackager) self).title = arg1;
        return;
    }
}
