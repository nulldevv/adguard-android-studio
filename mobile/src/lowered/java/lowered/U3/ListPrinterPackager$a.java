package lowered.U3;

/** ListPrinterPackager.kt (U3.a) */
public final class ListPrinterPackager$a {

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object print) throws Throwable {
        Object o0 = null;
        o0 = "print";
        api.kotlin.jvm.internal.Intrinsics.g(print, o0);
        ((api.U3.PrinterPackager) self).$init(print);
        return;
    }

    /** i(Lt7/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.t7.Functions$a) arg1).invoke();
        arg1 = api.f7.q.e(arg1);
        ((api.U3.PrinterPackager) self).a(arg1);
        return;
    }

    /** j(Lt7/a;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = api.f7.q.e(o0);
                    ((api.U3.PrinterPackager) self).a(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
