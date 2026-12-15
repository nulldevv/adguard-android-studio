package lowered.io.sentry;

/** JsonReflectionObjectSerializer.java (io.sentry.q0) */
public final class JsonReflectionObjectSerializer {
    /** Ljava/util/Set; */
    public Object a;
    public int b;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.io.sentry.JsonReflectionObjectSerializer) self).a = o0;
        ((api.io.sentry.JsonReflectionObjectSerializer) self).b = arg1;
        return;
    }

    /** a(Ljava/util/Collection;Lio/sentry/ILogger;)Ljava/util/List; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.io.sentry.JsonReflectionObjectSerializer) self).d(o1, arg2);
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** b([Ljava/lang/Object;Lio/sentry/ILogger;)Ljava/util/List; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.io.sentry.JsonReflectionObjectSerializer) self).d(o3, arg2);
                    ((api.java.util.List) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** c(Ljava/util/Map;Lio/sentry/ILogger;)Ljava/util/Map; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.java.util.Map) arg1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = ((api.java.util.Map) arg1).get(o2);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) o2).$toString();
                    o3 = ((api.io.sentry.JsonReflectionObjectSerializer) self).d(o3, arg2);
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 1; continue;
                case 4:
                    o2 = ((api.java.lang.Object) o2).$toString();
                    i3 = 0;
                    o3 = null;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/Object;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg1 instanceof api.java.lang.Character ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 4:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    i1 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    i1 = (arg1 instanceof api.java.util.Locale ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 12:
                    i1 = (arg1 instanceof api.java.util.concurrent.atomic.AtomicIntegerArray ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.atomic.AtomicIntegerArray.class);
                    arg1 = api.io.sentry.util.JsonSerializationUtils.a(arg1);
                    return arg1;
                case 14:
                    i1 = (arg1 instanceof api.java.util.concurrent.atomic.AtomicBoolean ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.atomic.AtomicBoolean.class);
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).get();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
                case 16:
                    i1 = (arg1 instanceof api.java.net.URI ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 18:
                    i1 = (arg1 instanceof api.java.net.InetAddress ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 20:
                    i1 = (arg1 instanceof api.java.util.UUID ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 22:
                    i1 = (arg1 instanceof api.java.util.Currency ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 24:
                    i1 = (arg1 instanceof api.java.util.Calendar ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Calendar.class);
                    arg1 = api.io.sentry.util.JsonSerializationUtils.c(arg1);
                    return arg1;
                case 26:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    i1 = ((api.java.lang.Class) o1).isEnum();
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 28:
                    o1 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a;
                    i1 = ((api.java.util.Set) o1).contains(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o1 = "Cyclic reference detected. Calling toString() on object.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, o2);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 30:
                    o1 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a;
                    ((api.java.util.Set) o1).add(arg1);
                    o1 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a;
                    i1 = ((api.java.util.Set) o1).size();
                    i3 = ((api.io.sentry.JsonReflectionObjectSerializer) self).b;
                    if (i1 <= i3) { block = 32; continue; }
                case 31:
                    o0 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a;
                    ((api.java.util.Set) o0).remove(arg1);
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o1 = "Max depth exceeded. Calling toString() on object.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, o2);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 32:
                    try {
                        o1 = ((api.java.lang.Object) arg1).$getClass();
                        i1 = ((api.java.lang.Class) o1).isArray();
                        if (i1 == 0) { block = 37; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 33:
                    try {
                        o1 = arg1;
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Object[].class);
                        arg2 = ((api.io.sentry.JsonReflectionObjectSerializer) self).b(o1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    try {
                        o0 = arg2;
                        block = 45; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        arg2 = caughtError;
                        block = 49; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 36:
                    try {
                        o1 = caughtError;
                        block = 46; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 37:
                    try {
                        i1 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                        if (i1 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 38:
                    try {
                        o1 = arg1;
                        o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                        arg2 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a(o1, arg2);
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 39:
                    try {
                        i1 = (arg1 instanceof api.java.util.Map ? 1 : 0);
                        if (i1 == 0) { block = 41; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 40:
                    try {
                        o1 = arg1;
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                        arg2 = ((api.io.sentry.JsonReflectionObjectSerializer) self).c(o1, arg2);
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 41:
                    try {
                        o1 = ((api.io.sentry.JsonReflectionObjectSerializer) self).e(arg1, arg2);
                        i2 = ((api.java.util.Map) o1).isEmpty();
                        if (i2 == 0) { block = 44; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 42:
                    try {
                        arg2 = ((api.java.lang.Object) arg1).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 43:
                    block = 34; continue;
                case 44:
                    o0 = o1;
                case 45:
                    arg2 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a;
                    ((api.java.util.Set) arg2).remove(arg1);
                    block = 48; continue;
                case 46:
                    try {
                        o2 = api.io.sentry.SentryLevel.INFO;
                        o3 = "Not serializing object due to throwing sub-path.";
                        ((api.io.sentry.ILogger) arg2).b(o2, o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 47:
                    block = 45; continue;
                case 48:
                    return o0;
                case 49:
                    o0 = ((api.io.sentry.JsonReflectionObjectSerializer) self).a;
                    ((api.java.util.Set) o0).remove(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e(Ljava/lang/Object;Lio/sentry/ILogger;)Ljava/util/Map; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getDeclaredFields();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i2) { block = 11; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i4];
                    i6 = ((api.java.lang.reflect.Field) o5).getModifiers();
                    i6 = api.java.lang.reflect.Modifier.isTransient(i6);
                    if (i6 == 0) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    i6 = ((api.java.lang.reflect.Field) o5).getModifiers();
                    i6 = api.java.lang.reflect.Modifier.isStatic(i6);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o6 = ((api.java.lang.reflect.Field) o5).getName();
                    i7 = 1;
                case 7:
                    try {
                        ((api.java.lang.reflect.AccessibleObject) o5).setAccessible(i7);
                        o7 = ((api.java.lang.reflect.Field) o5).get(arg1);
                        o7 = ((api.io.sentry.JsonReflectionObjectSerializer) self).d(o7, arg2);
                        ((api.java.util.Map) o1).put(o6, o7);
                        ((api.java.lang.reflect.AccessibleObject) o5).setAccessible(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o5 = api.io.sentry.SentryLevel.INFO;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Cannot access field ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ".";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    o7 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) arg2).c(o5, o6, o7);
                case 10:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 11:
                    return o1;
            }
        }
    }
}
