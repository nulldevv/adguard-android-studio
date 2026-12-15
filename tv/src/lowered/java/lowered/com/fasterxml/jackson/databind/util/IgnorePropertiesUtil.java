package lowered.com.fasterxml.jackson.databind.util;

/** IgnorePropertiesUtil.java (com.fasterxml.jackson.databind.util.IgnorePropertiesUtil) */
public final class IgnorePropertiesUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** buildCheckerIfNeeded(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/util/IgnorePropertiesUtil$Checker; */
    public static Object buildCheckerIfNeeded(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.Set) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker.construct(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** combineNamesToInclude(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set; */
    public static Object combineNamesToInclude(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = ((api.java.util.Set) arg1).contains(o1);
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Set) o0).add(o1);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** shouldIgnore(Ljava/lang/Object;Ljava/util/Collection;Ljava/util/Collection;)Z */
    public static int shouldIgnore(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    iA0 = ((api.java.util.Collection) arg2).contains(arg1);
                    return iA0;
                case 5:
                    i1 = 1;
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    iA0 = ((api.java.util.Collection) arg3).contains(arg1);
                    iA0 = iA0 ^ i1;
                    return iA0;
                case 7:
                    iA2 = ((api.java.util.Collection) arg3).contains(arg1);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    iA0 = ((api.java.util.Collection) arg2).contains(arg1);
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }
}
