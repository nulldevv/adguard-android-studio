package lowered.R6;

/** CompositeException.java (R6.a) */
public final class CompositeException {
    /** Ljava/util/List; */
    public Object e;
    public String i;
    /** Ljava/lang/Throwable; */
    public Object j;

    /** <init>(Ljava/lang/Iterable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.RuntimeException) self).$init();
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Throwable.class);
                    i2 = (o1 instanceof api.R6.CompositeException ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.R6.CompositeException.class);
                    o1 = ((api.R6.CompositeException) o1).b();
                    ((api.java.util.Set) o0).addAll(o1);
                    block = 2; continue;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.java.util.Set) o0).add(o1);
                    block = 2; continue;
                case 7:
                    o1 = api.java.lang.NullPointerException.$allocate();
                    o2 = "Throwable was null!";
                    ((api.java.lang.NullPointerException) o1).$init(o2);
                    ((api.java.util.Set) o0).add(o1);
                    block = 2; continue;
                case 8:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o1 = "errors was null";
                    ((api.java.lang.NullPointerException) arg1).$init(o1);
                    ((api.java.util.Set) o0).add(arg1);
                case 9:
                    iA1 = ((api.java.util.Set) o0).isEmpty();
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(o0);
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.R6.CompositeException) self).e = arg1;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    iA1 = ((api.java.util.List) arg1).size();
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = " exceptions occurred. ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.R6.CompositeException) self).i = arg1;
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "errors is empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>([Ljava/lang/Throwable;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "exceptions was null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    arg1 = api.java.util.Collections.singletonList(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.java.util.Arrays.asList(arg1);
                case 3:
                    ((api.R6.CompositeException) self).$init(arg1);
                    return;
            }
        }
    }

    /** a(LR6/a$b;Ljava/lang/Throwable;Ljava/lang/String;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.R6.CompositeException$b) arg1).a(arg3);
                    arg3 = ((api.R6.CompositeException$b) arg3).a(arg2);
                    i0 = 10;
                    o0 = api.java.lang.Character.valueOf(i0);
                    ((api.R6.CompositeException$b) arg3).a(o0);
                    arg3 = ((api.java.lang.Throwable) arg2).getStackTrace();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg3)[i2];
                    o4 = "\t\tat ";
                    o4 = ((api.R6.CompositeException$b) arg1).a(o4);
                    o3 = ((api.R6.CompositeException$b) o4).a(o3);
                    ((api.R6.CompositeException$b) o3).a(o0);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg3 = ((api.java.lang.Throwable) arg2).getCause();
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    arg3 = "\tCaused by: ";
                    ((api.R6.CompositeException$b) arg1).a(arg3);
                    arg2 = ((api.java.lang.Throwable) arg2).getCause();
                    arg3 = "";
                    ((api.R6.CompositeException) self).a(arg1, arg2, arg3);
                case 5:
                    return;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.CompositeException) self).e;
        return o0;
    }

    /** c(LR6/a$b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.CompositeException$b) arg1).a(self);
                    o1 = "\n";
                    ((api.R6.CompositeException$b) o0).a(o1);
                    o0 = ((api.java.lang.Throwable) self).getStackTrace();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = "\tat ";
                    o5 = ((api.R6.CompositeException$b) arg1).a(o5);
                    o4 = ((api.R6.CompositeException$b) o5).a(o4);
                    ((api.R6.CompositeException$b) o4).a(o1);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.R6.CompositeException) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                    i2 = 1;
                    i3 = i2;
                case 4:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Throwable.class);
                    o5 = "  ComposedException ";
                    o5 = ((api.R6.CompositeException$b) arg1).a(o5);
                    o6 = api.java.lang.Integer.valueOf(i3);
                    o5 = ((api.R6.CompositeException$b) o5).a(o6);
                    o6 = " :\n";
                    ((api.R6.CompositeException$b) o5).a(o6);
                    o5 = "\t";
                    ((api.R6.CompositeException) self).a(arg1, o4, o5);
                    i3 = i3 + i2;
                    block = 4; continue;
                case 6:
                    ((api.R6.CompositeException$b) arg1).a(o1);
                    return;
            }
        }
    }

    /** getCause()Ljava/lang/Throwable; */
    public static Object getCause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.R6.CompositeException) self).j;
                        if (o0 != null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        o0 = "line.separator";
                        o0 = api.java.lang.System.getProperty(o0);
                        o1 = ((api.R6.CompositeException) self).e;
                        i1 = ((api.java.util.List) o1).size();
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (i1 <= i2) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        o1 = api.java.util.IdentityHashMap.$allocate();
                        ((api.java.util.IdentityHashMap) o1).$init();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Multiple exceptions (";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        o4 = ((api.R6.CompositeException) self).e;
                        i4 = ((api.java.util.List) o4).size();
                        ((api.java.lang.StringBuilder) o2).append(i4);
                        o4 = ")";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o4 = ((api.R6.CompositeException) self).e;
                        o4 = ((api.java.util.List) o4).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i5 = ((api.java.util.Iterator) o4).hasNext();
                        if (i5 == 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o5 = ((api.java.util.Iterator) o4).next();
                        o5 = bridge.Runtime.cast(o5, api.java.lang.Throwable.class);
                        i6 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        if (o5 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i7 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        if (i7 >= i6) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o8 = "  ";
                        ((api.java.lang.StringBuilder) o2).append(o8);
                        i7 = i7 + 1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = caughtError;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        o7 = "|-- ";
                        ((api.java.lang.StringBuilder) o2).append(o7);
                        o7 = ((api.java.lang.Object) o5).$getClass();
                        o7 = ((api.java.lang.Class) o7).getCanonicalName();
                        ((api.java.lang.StringBuilder) o2).append(o7);
                        o7 = ": ";
                        ((api.java.lang.StringBuilder) o2).append(o7);
                        o7 = ((api.java.lang.Throwable) o5).getMessage();
                        if (o7 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        i8 = ((api.java.lang.String) o7).contains(o0);
                        if (i8 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o7 = ((api.java.lang.String) o7).split(o0);
                        i8 = java.lang.reflect.Array.getLength(o7);
                        i9 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        if (i9 >= i8) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        o10 = ((Object[]) o7)[i9];
                        i11 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        i12 = i6 + 2;
                        if (i11 >= i12) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        o12 = "  ";
                        ((api.java.lang.StringBuilder) o2).append(o12);
                        i11 = i11 + 1;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        ((api.java.lang.StringBuilder) o2).append(o10);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        i9 = i9 + 1;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        ((api.java.lang.StringBuilder) o2).append(o7);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        i7 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        i8 = i6 + 2;
                        if (i7 >= i8) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        o8 = "  ";
                        ((api.java.lang.StringBuilder) o2).append(o8);
                        i7 = i7 + 1;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    try {
                        o7 = ((api.java.lang.Throwable) o5).getStackTrace();
                        i9 = java.lang.reflect.Array.getLength(o7);
                        if (i9 <= 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 24:
                    try {
                        o9 = "at ";
                        ((api.java.lang.StringBuilder) o2).append(o9);
                        o7 = ((Object[]) o7)[i3];
                        ((api.java.lang.StringBuilder) o2).append$2(o7);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 25:
                    try {
                        i7 = ((api.java.util.Map) o1).containsKey(o5);
                        if (i7 != 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 26:
                    try {
                        o7 = api.java.lang.Boolean.TRUE;
                        ((api.java.util.Map) o1).put(o5, o7);
                        o5 = ((api.java.lang.Throwable) o5).getCause();
                        i6 = i6 + 1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 27:
                    try {
                        o5 = ((api.java.lang.Throwable) o5).getCause();
                        if (o5 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 28:
                    try {
                        i6 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 29:
                    try {
                        if (i6 >= i8) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 30:
                    try {
                        o7 = "  ";
                        ((api.java.lang.StringBuilder) o2).append(o7);
                        i6 = i6 + 1;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 31:
                    try {
                        o6 = "|-- ";
                        ((api.java.lang.StringBuilder) o2).append(o6);
                        o6 = "(cause not expanded again) ";
                        ((api.java.lang.StringBuilder) o2).append(o6);
                        o6 = ((api.java.lang.Object) o5).$getClass();
                        o6 = ((api.java.lang.Class) o6).getCanonicalName();
                        ((api.java.lang.StringBuilder) o2).append(o6);
                        o6 = ": ";
                        ((api.java.lang.StringBuilder) o2).append(o6);
                        o5 = ((api.java.lang.Throwable) o5).getMessage();
                        ((api.java.lang.StringBuilder) o2).append(o5);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 32:
                    try {
                        o0 = api.R6.CompositeException$a.$allocate();
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        o1 = ((api.java.lang.String) o1).trim();
                        ((api.R6.CompositeException$a) o0).$init(o1);
                        ((api.R6.CompositeException) self).j = o0;
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 33:
                    try {
                        o0 = ((api.R6.CompositeException) self).e;
                        o0 = ((api.java.util.List) o0).get(i3);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Throwable.class);
                        ((api.R6.CompositeException) self).j = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 34:
                    try {
                        o0 = ((api.R6.CompositeException) self).j;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 35:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 36:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.CompositeException) self).i;
        return o0;
    }

    /** printStackTrace()V */
    public static void printStackTrace(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.System.err;
        ((api.R6.CompositeException) self).printStackTrace(o0);
        return;
    }

    /** printStackTrace(Ljava/io/PrintStream;)V */
    public static void printStackTrace$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.R6.CompositeException$c.$allocate();
        ((api.R6.CompositeException$c) o0).$init(arg1);
        ((api.R6.CompositeException) self).c(o0);
        return;
    }

    /** printStackTrace(Ljava/io/PrintWriter;)V */
    public static void printStackTrace$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.R6.CompositeException$d.$allocate();
        ((api.R6.CompositeException$d) o0).$init(arg1);
        ((api.R6.CompositeException) self).c(o0);
        return;
    }
}
