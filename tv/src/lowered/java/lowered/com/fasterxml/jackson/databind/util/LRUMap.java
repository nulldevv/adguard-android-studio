package lowered.com.fasterxml.jackson.databind.util;

/** LRUMap.java (com.fasterxml.jackson.databind.util.LRUMap) */
public final class LRUMap {
    public static final long serialVersionUID = 1L;
    public transient int _jdkSerializeMaxEntries;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public transient Object _map;
    public transient int _maxEntries;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        i1 = 0x3f4ccccd;
        i2 = 4;
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(arg1, Float.intBitsToFloat(i1), i2);
        ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map = o0;
        ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._maxEntries = arg2;
        return;
    }

    /** readObject(Ljava/io/ObjectInputStream;)V */
    public static void readObject(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.io.ObjectInputStream) arg1).readInt();
        ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._jdkSerializeMaxEntries = iA1;
        return;
    }

    /** writeObject(Ljava/io/ObjectOutputStream;)V */
    public static void writeObject(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._jdkSerializeMaxEntries;
        ((api.java.io.ObjectOutputStream) arg1).writeInt(i0);
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
        ((api.java.util.concurrent.ConcurrentHashMap) o0).clear();
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
        arg1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(arg1);
        return arg1;
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
                    i0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).size();
                    i1 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._maxEntries;
                    if (i0 < i1) { block = 8; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
                        i0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).size();
                        i1 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._maxEntries;
                        if (i0 < i1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.util.LRUMap) self).clear();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
                    arg1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object putIfAbsent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
                    i0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).size();
                    i1 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._maxEntries;
                    if (i0 < i1) { block = 8; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
                        i0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).size();
                        i1 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._maxEntries;
                        if (i0 < i1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.util.LRUMap) self).clear();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
                    arg1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).putIfAbsent(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.LRUMap.$allocate();
        i1 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._jdkSerializeMaxEntries;
        ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).$init(i1, i1);
        return o0;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) self)._map;
        i0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).size();
        return i0;
    }
}
