package lowered.com.fasterxml.jackson.databind.util;

/** ObjectBuffer.java (com.fasterxml.jackson.databind.util.ObjectBuffer) */
public final class ObjectBuffer {
    public static final int MAX_CHUNK = 262144;
    public static final int SMALL_CHUNK = 16384;
    /** [Ljava/lang/Object; */
    public Object[] _freeBuffer;
    /** Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public Object _head;
    public int _size;
    /** Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public Object _tail;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _copyTo(Ljava/lang/Object;I[Ljava/lang/Object;I)V */
    public static void _copyTo(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null, oA4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._head;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Object[].class);
                    i4 = java.lang.reflect.Array.getLength(o3);
                    api.java.lang.System.arraycopy(o3, i1, arg1, i2, i4);
                    i2 = i2 + i4;
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 3:
                    api.java.lang.System.arraycopy(arg3, i1, arg1, i2, arg4);
                    i2 = i2 + arg4;
                    if (i2 != arg2) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA4 = "Should have gotten ";
                    ((api.java.lang.StringBuilder) arg3).append(oA4);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    oA2 = " entries, got ";
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.java.lang.StringBuilder) arg3).append(i2);
                    oA2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _reset()V */
    public static void _reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._tail;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer = o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._tail = o0;
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._head = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._size = i0;
                    return;
            }
        }
    }

    /** appendCompletedChunk([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object appendCompletedChunk(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.LinkedNode.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).$init(arg1, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._head;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._tail = o0;
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._head = o0;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._tail;
                    ((api.com.fasterxml.jackson.databind.util.LinkedNode) o1).linkNext(o0);
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._tail = o0;
                case 3:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._size;
                    i0 = i0 + iA1;
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._size = i0;
                    i0 = 16384;
                    if (iA1 >= i0) { block = 5; continue; }
                case 4:
                    iA1 = iA1 + iA1;
                    block = 7; continue;
                case 5:
                    i0 = 0x40000;
                    if (iA1 >= i0) { block = 7; continue; }
                case 6:
                    i0 = iA1 >> 2;
                    iA1 = iA1 + i0;
                case 7:
                    arg1 = new api.java.lang.Object[iA1];
                    return arg1;
            }
        }
    }

    /** bufferedSize()I */
    public static int bufferedSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._size;
        return i0;
    }

    /** completeAndClearBuffer([Ljava/lang/Object;ILjava/util/List;)V */
    public static void completeAndClearBuffer(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._head;
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Object[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 3:
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) o2)[i1];
                    ((api.java.util.List) arg3).add(o4);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 6:
                    if (i1 >= arg2) { block = 8; continue; }
                case 7:
                    o0 = ((Object[]) arg1)[i1];
                    ((api.java.util.List) arg3).add(o0);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._reset();
                    return;
            }
        }
    }

    /** completeAndClearBuffer([Ljava/lang/Object;I)[Ljava/lang/Object; */
    public static Object completeAndClearBuffer$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._size;
        i0 = i0 + arg2;
        o1 = new api.java.lang.Object[i0];
        ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._copyTo(o1, i0, arg1, arg2);
        ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._reset();
        return o1;
    }

    /** completeAndClearBuffer([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object; */
    public static Object completeAndClearBuffer$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._size;
        i0 = i0 + arg2;
        arg3 = api.java.lang.reflect.Array.newInstance(arg3, i0);
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
        ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._copyTo(arg3, i0, arg1, arg2);
        ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._reset();
        return arg3;
    }

    /** initialCapacity()I */
    public static int initialCapacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    return i0;
            }
        }
    }

    /** resetAndStart()[Ljava/lang/Object; */
    public static Object resetAndStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._reset();
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    o0 = new api.java.lang.Object[i0];
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** resetAndStart([Ljava/lang/Object;I)[Ljava/lang/Object; */
    public static Object resetAndStart$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._reset();
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    i0 = 12;
                    i0 = api.java.lang.Math.max(i0, arg2);
                    o0 = new api.java.lang.Object[i0];
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer = o0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer;
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(arg1, i1, o0, i1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) self)._freeBuffer;
                    return arg1;
            }
        }
    }
}
