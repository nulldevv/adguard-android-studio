package lowered.X2;

/** ListPrinterPackager.kt (X2.a) */
public final class ListPrinterPackager$a {

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object print) throws Throwable {
        Object o0 = null;
        o0 = "print";
        api.kotlin.jvm.internal.Intrinsics.f(print, o0);
        ((api.X2.PrinterPackager) self).$init(print);
        return;
    }

    /** i(LB6/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        arg1 = api.n6.q.e(arg1);
        ((api.X2.PrinterPackager) self).a(arg1);
        return;
    }

    /** j(LB6/a;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = api.n6.q.e(o0);
                    ((api.X2.PrinterPackager) self).a(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
