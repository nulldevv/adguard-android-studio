package lowered.io.sentry.util;

/** MapObjectReader.java (io.sentry.util.o) */
public final class MapObjectReader {
    /** Ljava/util/Deque; */
    public Object e;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.io.sentry.util.MapObjectReader) self).e = o0;
        o1 = api.java.util.AbstractMap$SimpleEntry.$allocate();
        i2 = 0;
        o2 = null;
        ((api.java.util.AbstractMap$SimpleEntry) o1).$init(o2, arg1);
        ((api.java.util.Deque) o0).addLast(o1);
        return;
    }

    /** B(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o0 = ((api.java.util.Deque) o0).peekLast();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.JsonDeserializer) arg2).a(self, arg1);
                    return arg1;
                case 5:
                    arg1 = ((api.io.sentry.util.MapObjectReader) self).e;
                    ((api.java.util.Deque) arg1).removeLast();
                    return o0;
            }
        }
    }

    /** C0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/List; */
    public static Object C0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.util.MapObjectReader) self).o();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    try {
                        ((api.io.sentry.util.MapObjectReader) self).f();
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        i1 = ((api.io.sentry.util.MapObjectReader) self).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    if (i1 == 0) { block = 11; continue; }
                case 4:
                    try {
                        o1 = ((api.io.sentry.JsonDeserializer) arg2).a(self, arg1);
                        ((api.java.util.List) o0).add(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        o2 = api.io.sentry.SentryLevel.WARNING;
                        o3 = "Failed to deserialize object in list.";
                        ((api.io.sentry.ILogger) arg1).b(o2, o3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).peek();
                        o2 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                        if (o1 == o2) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        ((api.io.sentry.util.MapObjectReader) self).i();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    return o0;
                case 13:
                    arg2 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** D()Ljava/lang/Long; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) o0).longValue();
                    o0 = api.java.lang.Long.valueOf(l0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** L(Lio/sentry/ILogger;)Ljava/util/TimeZone; */
    public static Object L(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.util.MapObjectReader) self).P();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.TimeZone.getTimeZone(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** M()F */
    public static float M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    return Float.intBitsToFloat(i0);
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Expected float";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** O()D */
    public static double O(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                    return Double.longBitsToDouble(l0);
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Expected double";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** P()Ljava/lang/String; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.util.MapObjectReader) self).u();
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** U(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public static Object U(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.util.MapObjectReader) self).o();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    try {
                        ((api.io.sentry.util.MapObjectReader) self).l();
                        o0 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o0).$init();
                        i1 = ((api.io.sentry.util.MapObjectReader) self).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    if (i1 == 0) { block = 12; continue; }
                case 4:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).Z();
                        o2 = ((api.io.sentry.JsonDeserializer) arg2).a(self, arg1);
                        ((api.java.util.Map) o0).put(o1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        o2 = api.io.sentry.SentryLevel.WARNING;
                        o3 = "Failed to deserialize object in map.";
                        ((api.io.sentry.ILogger) arg1).b(o2, o3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).peek();
                        o2 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                        if (o1 == o2) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).peek();
                        o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                        if (o1 == o2) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        ((api.io.sentry.util.MapObjectReader) self).j();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    return o0;
                case 14:
                    arg2 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** V(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V */
    public static void V(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.util.MapObjectReader) self).w0();
                        ((api.java.util.Map) arg2).put(arg3, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error deserializing unknown key: %s";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg1).a(o0, arg2, o1, arg3);
                case 3:
                    return;
            }
        }
    }

    /** Y()Ljava/lang/Double; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** Z()Ljava/lang/String; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o0 = ((api.java.util.Deque) o0).peekLast();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    return o0;
                case 3:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a name but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.util.MapObjectReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.util.MapObjectReader) self).e;
        ((api.java.util.Collection) o0).clear();
        return;
    }

    /** d0(Lio/sentry/ILogger;)Ljava/util/Date; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.util.MapObjectReader) self).P();
        arg1 = api.io.sentry.ObjectReader.B0(o0, arg1);
        return arg1;
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    return i0;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Expected int";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o0 = ((api.java.util.Deque) o0).removeLast();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    i1 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o2 = api.java.util.AbstractMap$SimpleEntry.$allocate();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.END_ARRAY;
                    i4 = 0;
                    o4 = null;
                    ((api.java.util.AbstractMap$SimpleEntry) o2).$init(o4, o3);
                    ((api.java.util.Deque) o1).addLast(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                case 3:
                    if (i1 < 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o3 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o5 = api.java.util.AbstractMap$SimpleEntry.$allocate();
                    ((api.java.util.AbstractMap$SimpleEntry) o5).$init(o4, o2);
                    ((api.java.util.Deque) o3).addLast(o5);
                    i1 = i1 + -1;
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Current token is not an object";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "No more entries";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    i0 = ((api.java.util.Deque) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    ((api.java.util.Deque) o0).removeLast();
                case 2:
                    return;
            }
        }
    }

    /** i0()Ljava/lang/Boolean; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.util.MapObjectReader) self).u();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        return o0;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    i0 = ((api.java.util.Deque) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    ((api.java.util.Deque) o0).removeLast();
                case 2:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o0 = ((api.java.util.Deque) o0).removeLast();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    i1 = (o0 instanceof api.java.util.Map ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o2 = api.java.util.AbstractMap$SimpleEntry.$allocate();
                    i3 = 0;
                    o3 = null;
                    o4 = api.io.sentry.vendor.gson.stream.JsonToken.END_OBJECT;
                    ((api.java.util.AbstractMap$SimpleEntry) o2).$init(o3, o4);
                    ((api.java.util.Deque) o1).addLast(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.util.MapObjectReader) self).e;
                    ((api.java.util.Deque) o2).addLast(o1);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Current token is not an object";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "No more entries";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.util.MapObjectReader) self).e;
        i0 = ((api.java.util.Collection) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }

    /** n0()Ljava/lang/Float; */
    public static Object n0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected null but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.util.MapObjectReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** p0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.util.MapObjectReader) self).B(arg1, arg2);
        return arg1;
    }

    /** peek()Lio/sentry/vendor/gson/stream/b; */
    public static Object peek(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.END_DOCUMENT;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).e;
                    o0 = ((api.java.util.Deque) o0).peekLast();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.END_DOCUMENT;
                    return o0;
                case 4:
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    return o0;
                case 6:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    i1 = (o0 instanceof api.java.util.Map ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                    return o0;
                case 8:
                    i1 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_ARRAY;
                    return o0;
                case 10:
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.STRING;
                    return o0;
                case 12:
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NUMBER;
                    return o0;
                case 14:
                    i1 = (o0 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.BOOLEAN;
                    return o0;
                case 16:
                    i1 = (o0 instanceof api.io.sentry.vendor.gson.stream.JsonToken ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.vendor.gson.stream.JsonToken.class);
                    return o0;
                case 18:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.END_DOCUMENT;
                    return o0;
            }
        }
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Expected string";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ljava/lang/Object; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o0 = ((api.io.sentry.util.MapObjectReader) self).B(o0, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        return;
    }

    /** w0()Ljava/lang/Object; */
    public static Object w0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.util.MapObjectReader) self).u();
        return o0;
    }

    /** x0()J */
    public static long x0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) o0).longValue();
                    return l0;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Expected long";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** y()Ljava/lang/Integer; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).u();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** z(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.MapObjectReader) self).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.util.MapObjectReader) self).o();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                case 3:
                    try {
                        ((api.io.sentry.util.MapObjectReader) self).l();
                        i1 = ((api.io.sentry.util.MapObjectReader) self).m();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).Z();
                        o2 = ((api.io.sentry.util.MapObjectReader) self).C0(arg1, arg2);
                        if (o2 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Map) o0).put(o1, o2);
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).peek();
                        o2 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                        if (o1 == o2) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.io.sentry.util.MapObjectReader) self).peek();
                        o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                        if (o1 == o2) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.io.sentry.util.MapObjectReader) self).j();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    return o0;
                case 11:
                    arg2 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
