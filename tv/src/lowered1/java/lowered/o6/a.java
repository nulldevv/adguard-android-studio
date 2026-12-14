package lowered.o6;

/** o6.a */
public abstract class a {

    /** c(Ljava/util/Map$Entry;)Z */
    public abstract boolean c(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.f) self).$init();
        return;
    }

    /** b(Ljava/util/Map$Entry;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "element";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        iA1 = ((api.o6.a) self).c(arg1);
        return iA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Map$Entry ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    iA1 = ((api.o6.a) self).b(arg1);
                    return iA1;
            }
        }
    }

    /** d(Ljava/util/Map$Entry;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.AbstractCollection) self).$parent$remove(arg1);
        return iA1;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Map$Entry ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    iA1 = ((api.o6.a) self).d(arg1);
                    return iA1;
            }
        }
    }
}
