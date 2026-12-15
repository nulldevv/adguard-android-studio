package lowered.F6;

/** RegistryImpl.java (F6.p) */
public final class RegistryImpl {
    /** Ljava/util/List; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/util/Set; */
    public Object c;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.F6.RegistryImpl) self).a = arg1;
        o0 = api.java.util.ArrayList.$allocate();
        iA1 = ((api.java.util.List) arg1).size();
        ((api.java.util.ArrayList) o0).$init(iA1);
        ((api.F6.RegistryImpl) self).b = o0;
        arg1 = api.java.util.HashSet.$allocate();
        i0 = 3;
        ((api.java.util.HashSet) arg1).$init(i0);
        ((api.F6.RegistryImpl) self).c = arg1;
        return;
    }

    /** a(LF6/i;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F6.RegistryImpl) self).b;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.F6.RegistryImpl) self).c;
                    i0 = ((api.java.util.Set) o0).contains(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.F6.RegistryImpl) self).c;
                    ((api.java.util.Set) o0).add(arg1);
                    ((api.F6.MarkwonPlugin) arg1).d(self);
                    o0 = ((api.F6.RegistryImpl) self).c;
                    ((api.java.util.Set) o0).remove(arg1);
                    o0 = ((api.F6.RegistryImpl) self).b;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.G6.CorePlugin.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.F6.RegistryImpl) self).b;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.List) o0).add(i1, arg1);
                    block = 7; continue;
                case 5:
                    o0 = ((api.F6.RegistryImpl) self).b;
                    ((api.java.util.List) o0).add(arg1);
                    block = 7; continue;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cyclic dependency chain found: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.F6.RegistryImpl) self).c;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    return;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F6.RegistryImpl) self).a;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.F6.MarkwonPlugin.class);
                    ((api.F6.RegistryImpl) self).a(o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.F6.RegistryImpl) self).b;
                    return o0;
            }
        }
    }
}
