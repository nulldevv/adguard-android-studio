package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.StringCollectionUtil */
public final class StringCollectionUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** removeMatching(Ljava/util/Collection;Ljava/util/Collection;)V */
    public static void removeMatching(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.java.util.regex.Pattern.compile(o1);
                    o2 = ((api.java.util.Collection) arg1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.regex.Pattern) o1).matcher(o3);
                    i4 = ((api.java.util.regex.Matcher) o4).matches();
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o3);
                    block = 3; continue;
                case 6:
                    ((api.java.util.Collection) arg1).removeAll(o0);
                    return;
            }
        }
    }

    /** removeMatching(Ljava/util/Collection;[Ljava/lang/String;)V */
    public static void removeMatching$2(Object arg1, Object arg2) throws Throwable {
        arg2 = api.java.util.Arrays.asList(arg2);
        api.ch.qos.logback.core.util.StringCollectionUtil.removeMatching$2(arg1, arg2);
        return;
    }

    /** retainMatching(Ljava/util/Collection;Ljava/util/Collection;)V */
    public static void retainMatching(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.java.util.regex.Pattern.compile(o1);
                    o2 = ((api.java.util.Collection) arg1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.regex.Pattern) o1).matcher(o3);
                    i4 = ((api.java.util.regex.Matcher) o4).matches();
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.List) o0).add(o3);
                    block = 5; continue;
                case 8:
                    ((api.java.util.Collection) arg1).retainAll(o0);
                    return;
            }
        }
    }

    /** retainMatching(Ljava/util/Collection;[Ljava/lang/String;)V */
    public static void retainMatching$2(Object arg1, Object arg2) throws Throwable {
        arg2 = api.java.util.Arrays.asList(arg2);
        api.ch.qos.logback.core.util.StringCollectionUtil.retainMatching$2(arg1, arg2);
        return;
    }
}
