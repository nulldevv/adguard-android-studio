package lowered.t4;

/** JvmThreader.kt (t4.m) */
public final class JvmThreader {
    /** Lm6/g; */
    public Object log;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.t4.JvmThreader$b.e;
        o0 = api.m6.h.a(o0);
        ((api.t4.JvmThreader) self).log = o0;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G4.StringBuilder.$allocate();
                    ((api.G4.StringBuilder) o0).$init();
                    o1 = api.java.lang.Thread.getAllStackTraces();
                    o2 = "getAllStackTraces(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.t4.Comparisons$a.$allocate();
                    ((api.t4.Comparisons$a) o2).$init();
                    o1 = api.n6.L.g(o1, o2);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 22; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Thread.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.StackTraceElement[].class);
                    i4 = ((api.G4.StringBuilderBase) o0).d();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.G4.StringBuilder) o0).f();
                    ((api.G4.StringBuilder) o4).f();
                case 4:
                    try {
                        o4 = ((api.java.lang.Thread) o3).getName();
                        l5 = ((api.java.lang.Thread) o3).getId();
                        o7 = ((api.java.lang.Thread) o3).getThreadGroup();
                        i8 = 0;
                        o8 = null;
                        if (o7 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o7 = ((api.java.lang.ThreadGroup) o7).getName();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o2 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o7 = o8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i9 = ((api.java.lang.Thread) o3).getPriority();
                        o10 = ((api.java.lang.Thread) o3).getState();
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        o12 = "\"";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append(o4);
                        o4 = "\" #";
                        ((api.java.lang.StringBuilder) o11).append(o4);
                        ((api.java.lang.StringBuilder) o11).append(l5);
                        o4 = " group=\'";
                        ((api.java.lang.StringBuilder) o11).append(o4);
                        ((api.java.lang.StringBuilder) o11).append(o7);
                        o4 = "\' prio=";
                        ((api.java.lang.StringBuilder) o11).append(o4);
                        ((api.java.lang.StringBuilder) o11).append(i9);
                        o4 = " state=\'";
                        ((api.java.lang.StringBuilder) o11).append(o4);
                        ((api.java.lang.StringBuilder) o11).append$2(o10);
                        o4 = "\'";
                        ((api.java.lang.StringBuilder) o11).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o11).$toString();
                        ((api.G4.StringBuilder) o0).e(o4);
                        i4 = 0;
                        o4 = null;
                        if (o2 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
                        i5 = java.lang.reflect.Array.getLength(o2);
                        i6 = i4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        if (i6 >= i5) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o7 = ((Object[]) o2)[i6];
                        if (o7 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        i6 = i6 + 1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o2 = o8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        if (o2 != null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        o2 = ((api.G4.StringBuilder) o0).f();
                        o4 = "\tStack trace is empty";
                        ((api.G4.StringBuilder) o2).e(o4);
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        i5 = java.lang.reflect.Array.getLength(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        if (i4 >= i5) { block = 1; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        o6 = ((Object[]) o2)[i4];
                        o7 = ((api.G4.StringBuilder) o0).f();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "\tat ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append$2(o6);
                        o6 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.G4.StringBuilder) o7).e(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    i4 = i4 + 1;
                    block = 18; continue;
                case 21:
                    o4 = ((api.t4.JvmThreader) self).getLog();
                    o5 = "The error occurred while dumping stack for all threads";
                    ((api.F2.Logger) o4).debug(o5, o2);
                    o2 = ((api.java.lang.Thread) o3).getName();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Stack hasn\'t been collected for thread \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\', see logs";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.G4.StringBuilder) o0).e(o2);
                    block = 1; continue;
                case 22:
                    o0 = ((api.G4.StringBuilderBase) o0).c();
                    return o0;
            }
        }
    }

    /** b(J)V */
    public static void b(Object self, long millis) throws Throwable {
        api.java.lang.Thread.sleep(millis);
        return;
    }

    /** c()LF2/n; */
    public static Object getLog(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t4.JvmThreader) self).log;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F2.Logger.class);
        return o0;
    }
}
