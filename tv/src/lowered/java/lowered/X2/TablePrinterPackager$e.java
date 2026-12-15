package lowered.X2;

/** TablePrinterPackager.kt (X2.e) */
public final class TablePrinterPackager$e {

    /** <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object columns, Object print) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "columns";
                    api.kotlin.jvm.internal.Intrinsics.f(columns, o0);
                    o0 = "print";
                    api.kotlin.jvm.internal.Intrinsics.f(print, o0);
                    ((api.X2.PrinterPackager) self).$init(print);
                    ((api.X2.PrinterPackager) self).setColumns(columns);
                    columns = ((api.java.lang.Iterable) columns).iterator();
                    iA2 = 0;
                    print = null;
                case 1:
                    i0 = ((api.java.util.Iterator) columns).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) columns).next();
                    i1 = iA2 + 1;
                    if (iA2 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    print = api.java.lang.Integer.valueOf(iA2);
                    o2 = ((api.X2.PrinterPackager) self).getMaxLengths();
                    i0 = ((api.java.lang.String) o0).length();
                    i3 = ((api.X2.PrinterPackager) self).getColumnStartOffset();
                    i0 = i0 + i3;
                    i3 = ((api.X2.PrinterPackager) self).getColumnEndOffset();
                    i0 = i0 + i3;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.Map) o2).put(print, o0);
                    iA2 = i1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** i(LB6/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.X2.PrinterPackager) self).a(arg1);
        return;
    }
}
