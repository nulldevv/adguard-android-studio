package lowered.androidx.security.crypto;

/** EncryptedSharedPreferences.java (androidx.security.crypto.EncryptedSharedPreferences$Editor) */
public final class EncryptedSharedPreferences$Editor {
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object mClearRequested;
    /** Landroid/content/SharedPreferences$Editor; */
    public Object mEditor;
    /** Landroidx/security/crypto/EncryptedSharedPreferences; */
    public Object mEncryptedSharedPreferences;
    /** Ljava/util/List; */
    public Object mKeysChanged;

    /** <init>(Landroidx/security/crypto/EncryptedSharedPreferences;Landroid/content/SharedPreferences$Editor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mClearRequested = o0;
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences = arg1;
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEditor = arg2;
        arg1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) arg1).$init();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged = arg1;
        return;
    }

    /** clearKeysIfNeeded()V */
    public static void clearKeysIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mClearRequested;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).getAndSet(i1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o0).getAll();
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
                    i2 = ((api.java.util.List) o2).contains(o1);
                    if (i2 != 0) { block = 2; continue; }
                case 4:
                    o2 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    i2 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o2).isReservedKey(o1);
                    if (i2 != 0) { block = 2; continue; }
                case 5:
                    o2 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEditor;
                    o3 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o3).encryptKey(o1);
                    ((api.android.content.SharedPreferences$Editor) o2).remove(o1);
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** notifyListeners()V */
    public static void notifyListeners(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o0).mListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.SharedPreferences$OnSharedPreferenceChangeListener.class);
                    o2 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
                    o2 = ((api.java.util.List) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    ((api.android.content.SharedPreferences$OnSharedPreferenceChangeListener) o1).onSharedPreferenceChanged(o4, o3);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** putEncryptedObject(Ljava/lang/String;[B)V */
    public static void putEncryptedObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    i0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o0).isReservedKey(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
                    ((api.java.util.List) o0).add(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = "__NULL__";
                case 3:
                    try {
                        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                        arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o0).encryptKeyValuePair(arg1, arg2);
                        arg2 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEditor;
                        o0 = ((api.android.util.Pair) arg1).first;
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        arg1 = ((api.android.util.Pair) arg1).second;
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                        ((api.android.content.SharedPreferences$Editor) arg2).putString(o0, arg1);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return;
                case 5:
                    arg1 = caughtError;
                    arg2 = api.java.lang.SecurityException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Could not encrypt data: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.SecurityException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 6:
                    arg2 = api.java.lang.SecurityException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " is a reserved key for the encryption keyset.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.SecurityException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).clearKeysIfNeeded();
        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEditor;
        ((api.android.content.SharedPreferences$Editor) o0).apply();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).notifyListeners();
        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** clear()Landroid/content/SharedPreferences$Editor; */
    public static Object clear(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mClearRequested;
        i1 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
        return self;
    }

    /** commit()Z */
    public static int commit(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).clearKeysIfNeeded();
                case 1:
                    try {
                        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEditor;
                        i0 = ((api.android.content.SharedPreferences$Editor) o0).commit();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).notifyListeners();
                    o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
                    ((api.java.util.List) o1).clear();
                    return i0;
                case 3:
                    o0 = caughtError;
                    ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).notifyListeners();
                    o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
                    ((api.java.util.List) o1).clear();
                    throw (Throwable) o0;
            }
        }
    }

    /** putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor; */
    public static Object putBoolean(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        i0 = 5;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        o1 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.BOOLEAN;
        i1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType) o1).getId();
        ((api.java.nio.ByteBuffer) o0).putInt(i1);
        ((api.java.nio.ByteBuffer) o0).put(arg2);
        oA2 = ((api.java.nio.ByteBuffer) o0).array();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).putEncryptedObject(arg1, oA2);
        return self;
    }

    /** putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor; */
    public static Object putFloat(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        i0 = 8;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        o1 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.FLOAT;
        i1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType) o1).getId();
        ((api.java.nio.ByteBuffer) o0).putInt(i1);
        ((api.java.nio.ByteBuffer) o0).putFloat(Float.intBitsToFloat(bits2));
        oA2 = ((api.java.nio.ByteBuffer) o0).array();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).putEncryptedObject(arg1, oA2);
        return self;
    }

    /** putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor; */
    public static Object putInt(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        i0 = 8;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        o1 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.INT;
        i1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType) o1).getId();
        ((api.java.nio.ByteBuffer) o0).putInt(i1);
        ((api.java.nio.ByteBuffer) o0).putInt(arg2);
        oA2 = ((api.java.nio.ByteBuffer) o0).array();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).putEncryptedObject(arg1, oA2);
        return self;
    }

    /** putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor; */
    public static Object putLong(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        i0 = 12;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        o1 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.LONG;
        i1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType) o1).getId();
        ((api.java.nio.ByteBuffer) o0).putInt(i1);
        ((api.java.nio.ByteBuffer) o0).putLong(arg2);
        oA2 = ((api.java.nio.ByteBuffer) o0).array();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).putEncryptedObject(arg1, oA2);
        return self;
    }

    /** putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor; */
    public static Object putString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = "__NULL__";
                case 2:
                    o0 = api.java.nio.charset.StandardCharsets.UTF_8;
                    arg2 = ((api.java.lang.String) arg2).getBytes(o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = i0 + 8;
                    o1 = api.java.nio.ByteBuffer.allocate(i1);
                    o2 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.STRING;
                    i2 = ((api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType) o2).getId();
                    ((api.java.nio.ByteBuffer) o1).putInt(i2);
                    ((api.java.nio.ByteBuffer) o1).putInt(i0);
                    ((api.java.nio.ByteBuffer) o1).put$2(arg2);
                    arg2 = ((api.java.nio.ByteBuffer) o1).array();
                    ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).putEncryptedObject(arg1, arg2);
                    return self;
            }
        }
    }

    /** putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor; */
    public static Object putStringSet(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.collection.ArraySet.$allocate();
                    ((api.androidx.collection.ArraySet) arg2).$init();
                    o0 = "__NULL__";
                    ((api.java.util.Set) arg2).add(o0);
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Set) arg2).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = ((api.java.util.Set) arg2).size();
                    i1 = i1 * 4;
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o2 = ((api.java.lang.String) o2).getBytes(o3);
                    ((api.java.util.List) o0).add(o2);
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i1 = i1 + i2;
                    block = 3; continue;
                case 5:
                    i1 = i1 + 4;
                    arg2 = api.java.nio.ByteBuffer.allocate(i1);
                    o1 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.STRING_SET;
                    i1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType) o1).getId();
                    ((api.java.nio.ByteBuffer) arg2).putInt(i1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    ((api.java.nio.ByteBuffer) arg2).putInt(i2);
                    ((api.java.nio.ByteBuffer) arg2).put$2(o1);
                    block = 6; continue;
                case 8:
                    arg2 = ((api.java.nio.ByteBuffer) arg2).array();
                    ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).putEncryptedObject(arg1, arg2);
                    return self;
            }
        }
    }

    /** remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    i0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o0).isReservedKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEditor;
                    o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mEncryptedSharedPreferences;
                    o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) o1).encryptKey(arg1);
                    ((api.android.content.SharedPreferences$Editor) o0).remove(o1);
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) self).mKeysChanged;
                    ((api.java.util.List) o0).add(arg1);
                    return self;
                case 2:
                    o0 = api.java.lang.SecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is a reserved key for the encryption keyset.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.SecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
