package lowered.g;

/** TablePrinterPackagerExtensions.kt (g.p) */
public final class TablePrinterPackagerExtensions {

    /** a(LU3/e;Ljava/lang/String;Ljava/util/List;)Le7/E; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "title";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.g.TablePrinterPackagerExtensions$a.$allocate();
                    ((api.g.TablePrinterPackagerExtensions$a) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    if (arg3 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.java.lang.Iterable) arg3).iterator();
                case 2:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    o0 = api.g.TablePrinterPackagerExtensions$b.$allocate();
                    ((api.g.TablePrinterPackagerExtensions$b) o0).$init(arg3);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    block = 2; continue;
                case 4:
                    arg1 = api.e7.Unit.a;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return arg1;
            }
        }
    }
}
