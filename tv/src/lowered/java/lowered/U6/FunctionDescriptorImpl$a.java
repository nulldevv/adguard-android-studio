package lowered.U6;

/** FunctionDescriptorImpl.java (U6.p$a) */
public final class FunctionDescriptorImpl$a {
    /** LI7/q0; */
    public Object e;
    /** LU6/p; */
    public Object i;

    /** <init>(LU6/p;LI7/q0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.U6.FunctionDescriptorImpl$a) self).i = arg1;
        ((api.U6.FunctionDescriptorImpl$a) self).e = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Collection; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o0).$init();
                    o1 = ((api.U6.FunctionDescriptorImpl$a) self).i;
                    o1 = ((api.U6.FunctionDescriptorImpl) o1).e();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.FunctionDescriptor.class);
                    o3 = ((api.U6.FunctionDescriptorImpl$a) self).e;
                    o2 = ((api.R6.FunctionDescriptor) o2).c(o3);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$a) self).a();
        return o0;
    }
}
