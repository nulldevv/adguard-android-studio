package lowered.androidx.security.crypto;

/** EncryptedSharedPreferences.java (androidx.security.crypto.EncryptedSharedPreferences) */
public final class EncryptedSharedPreferences {
    public static final String KEY_KEYSET_ALIAS = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
    public static final String NULL_VALUE = "__NULL__";
    public static final String VALUE_KEYSET_ALIAS = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
    public String mFileName;
    /** LX4/e; */
    public Object mKeyDeterministicAead;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mListeners;
    public String mMasterKeyAlias;
    /** Landroid/content/SharedPreferences; */
    public Object mSharedPreferences;
    /** LX4/a; */
    public Object mValueAead;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;LX4/a;LX4/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mFileName = arg1;
        ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mSharedPreferences = arg3;
        ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mMasterKeyAlias = arg2;
        ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mValueAead = arg4;
        ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mKeyDeterministicAead = arg5;
        arg1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) arg1).$init();
        ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mListeners = arg1;
        return;
    }

    /** create(Landroid/content/Context;Ljava/lang/String;Landroidx/security/crypto/MasterKey;Landroidx/security/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;Landroidx/security/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;)Landroid/content/SharedPreferences; */
    public static Object create(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg3 = ((api.androidx.security.crypto.MasterKey) arg3).getKeyAlias();
        arg1 = api.androidx.security.crypto.EncryptedSharedPreferences.create(arg2, arg3, arg1, arg4, arg5);
        return arg1;
    }

    /** create(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Landroidx/security/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;Landroidx/security/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;)Landroid/content/SharedPreferences; */
    public static Object create$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int iA4 = 0;
        api.d5.DeterministicAeadConfig.a();
        api.Y4.AeadConfig.b();
        arg3 = ((api.android.content.Context) arg3).getApplicationContext();
        o0 = api.e5.AndroidKeysetManager$b.$allocate();
        ((api.e5.AndroidKeysetManager$b) o0).$init();
        arg4 = ((api.androidx.security.crypto.EncryptedSharedPreferences$PrefKeyEncryptionScheme) arg4).getKeyTemplate();
        arg4 = ((api.e5.AndroidKeysetManager$b) o0).l(arg4);
        o0 = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
        arg4 = ((api.e5.AndroidKeysetManager$b) arg4).n(arg3, o0, arg1);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "android-keystore://";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg4 = ((api.e5.AndroidKeysetManager$b) arg4).m(o0);
        arg4 = ((api.e5.AndroidKeysetManager$b) arg4).f();
        arg4 = ((api.e5.AndroidKeysetManager) arg4).d();
        o0 = api.e5.AndroidKeysetManager$b.$allocate();
        ((api.e5.AndroidKeysetManager$b) o0).$init();
        arg5 = ((api.androidx.security.crypto.EncryptedSharedPreferences$PrefValueEncryptionScheme) arg5).getKeyTemplate();
        arg5 = ((api.e5.AndroidKeysetManager$b) o0).l(arg5);
        o0 = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
        arg5 = ((api.e5.AndroidKeysetManager$b) arg5).n(arg3, o0, arg1);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg5 = ((api.e5.AndroidKeysetManager$b) arg5).m(o0);
        arg5 = ((api.e5.AndroidKeysetManager$b) arg5).f();
        arg5 = ((api.e5.AndroidKeysetManager) arg5).d();
        o0 = api.X4.DeterministicAead.class;
        arg4 = ((api.X4.KeysetHandle) arg4).k(o0);
        o5 = arg4;
        o5 = bridge.Runtime.cast(o5, api.X4.DeterministicAead.class);
        arg4 = api.X4.Aead.class;
        arg4 = ((api.X4.KeysetHandle) arg5).k(arg4);
        o4 = arg4;
        o4 = bridge.Runtime.cast(o4, api.X4.Aead.class);
        arg4 = api.androidx.security.crypto.EncryptedSharedPreferences.$allocate();
        iA4 = 0;
        arg5 = null;
        o3 = ((api.android.content.Context) arg3).getSharedPreferences(arg1, iA4);
        o0 = arg4;
        o1 = arg1;
        o2 = arg2;
        ((api.androidx.security.crypto.EncryptedSharedPreferences) o0).$init(o1, o2, o3, o4, o5);
        return arg4;
    }

    /** getDecryptedObject(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object getDecryptedObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).isReservedKey(arg1);
                    if (i0 != 0) { block = 27; continue; }
                case 1:
                    o0 = "__NULL__";
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    try {
                        arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).encryptKey(arg1);
                        o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mSharedPreferences;
                        i2 = 0;
                        o2 = null;
                        o1 = ((api.android.content.SharedPreferences) o1).getString(arg1, o2);
                        if (o1 != null) { block = 5; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        return o2;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i3 = 0;
                        o3 = null;
                        o1 = api.m5.Base64.a(o1, i3);
                        o4 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mValueAead;
                        o5 = api.java.nio.charset.StandardCharsets.UTF_8;
                        arg1 = ((api.java.lang.String) arg1).getBytes(o5);
                        arg1 = ((api.X4.Aead) o4).b(o1, arg1);
                        arg1 = api.java.nio.ByteBuffer.wrap(arg1);
                        ((api.java.nio.ByteBuffer) arg1).position(i3);
                        i1 = ((api.java.nio.ByteBuffer) arg1).getInt();
                        o4 = api.androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.fromId(i1);
                        if (o4 == null) { block = 25; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.security.crypto.EncryptedSharedPreferences$1.$SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType;
                        i6 = ((api.java.lang.Enum) o4).ordinal();
                        i1 = ((int[]) o1)[i6];
                        i6 = 1;
                        switch (i1) {
                            case 1: block = 22; continue;
                            case 2: block = 21; continue;
                            case 3: block = 20; continue;
                            case 4: block = 19; continue;
                            case 5: block = 16; continue;
                            case 6: block = 9; continue;
                        }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.lang.SecurityException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Unhandled type for encrypted pref value: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(o4);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.SecurityException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o1 = api.androidx.collection.ArraySet.$allocate();
                        ((api.androidx.collection.ArraySet) o1).$init();
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.java.nio.Buffer) arg1).hasRemaining();
                        if (i4 == 0) { block = 12; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i4 = ((api.java.nio.ByteBuffer) arg1).getInt();
                        o5 = ((api.java.nio.ByteBuffer) arg1).slice();
                        ((api.java.nio.ByteBuffer) o5).limit(i4);
                        i7 = ((api.java.nio.Buffer) arg1).position();
                        i7 = i7 + i4;
                        ((api.java.nio.ByteBuffer) arg1).position(i7);
                        o4 = api.java.nio.charset.StandardCharsets.UTF_8;
                        o4 = ((api.java.nio.charset.Charset) o4).decode(o5);
                        o4 = ((api.java.nio.CharBuffer) o4).$toString();
                        ((api.androidx.collection.ArraySet) o1).add(o4);
                        block = 10; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        iA1 = ((api.androidx.collection.ArraySet) o1).size();
                        if (iA1 != i6) { block = 15; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.androidx.collection.ArraySet) o1).valueAt(i3);
                        iA1 = ((api.java.lang.String) o0).$equals(arg1);
                        if (iA1 == 0) { block = 15; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        return o2;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        return o1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        iA1 = ((api.java.nio.ByteBuffer) arg1).get();
                        if (iA1 == 0) { block = 18; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        i3 = i6;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        arg1 = api.java.lang.Boolean.valueOf(i3);
                        return arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        iA1 = Float.floatToRawIntBits(((api.java.nio.ByteBuffer) arg1).getFloat());
                        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                        return arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        l0 = ((api.java.nio.ByteBuffer) arg1).getLong();
                        arg1 = api.java.lang.Long.valueOf(l0);
                        return arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        iA1 = ((api.java.nio.ByteBuffer) arg1).getInt();
                        arg1 = api.java.lang.Integer.valueOf(iA1);
                        return arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i1 = ((api.java.nio.ByteBuffer) arg1).getInt();
                        o3 = ((api.java.nio.ByteBuffer) arg1).slice();
                        ((api.java.nio.ByteBuffer) arg1).limit(i1);
                        arg1 = ((api.java.nio.charset.Charset) o5).decode(o3);
                        arg1 = ((api.java.nio.CharBuffer) arg1).$toString();
                        i0 = ((api.java.lang.String) arg1).$equals(o0);
                        if (i0 == 0) { block = 24; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        return o2;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        return arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        arg1 = api.java.lang.SecurityException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o2 = "Unknown type ID for encrypted pref value: ";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.SecurityException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    o0 = api.java.lang.SecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not decrypt value. ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.SecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 27:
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

    /** contains(Ljava/lang/String;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).isReservedKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).encryptKey(arg1);
                    o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mSharedPreferences;
                    iA1 = ((api.android.content.SharedPreferences) o0).contains(arg1);
                    return iA1;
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

    /** decryptKey(Ljava/lang/String;)Ljava/lang/String; */
    public static Object decryptKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mKeyDeterministicAead;
                        i1 = 0;
                        o1 = null;
                        arg1 = api.m5.Base64.a(arg1, i1);
                        o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mFileName;
                        o1 = ((api.java.lang.String) o1).getBytes();
                        arg1 = ((api.X4.DeterministicAead) o0).b(arg1, o1);
                        o0 = api.java.lang.String.$allocate();
                        o1 = api.java.nio.charset.StandardCharsets.UTF_8;
                        ((api.java.lang.String) o0).$init(arg1, o1);
                        arg1 = "__NULL__";
                        iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
                case 4:
                    arg1 = caughtError;
                    o0 = api.java.lang.SecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not decrypt key. ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.SecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** edit()Landroid/content/SharedPreferences$Editor; */
    public static Object edit(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.security.crypto.EncryptedSharedPreferences$Editor.$allocate();
        o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mSharedPreferences;
        o1 = ((api.android.content.SharedPreferences) o1).edit();
        ((api.androidx.security.crypto.EncryptedSharedPreferences$Editor) o0).$init(self, o1);
        return o0;
    }

    /** encryptKey(Ljava/lang/String;)Ljava/lang/String; */
    public static Object encryptKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "__NULL__";
                case 2:
                    try {
                        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mKeyDeterministicAead;
                        o1 = api.java.nio.charset.StandardCharsets.UTF_8;
                        arg1 = ((api.java.lang.String) arg1).getBytes(o1);
                        o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mFileName;
                        o1 = ((api.java.lang.String) o1).getBytes();
                        arg1 = ((api.X4.DeterministicAead) o0).a(arg1, o1);
                        arg1 = api.m5.Base64.d(arg1);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    o0 = api.java.lang.SecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not encrypt key. ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.SecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** encryptKeyValuePair(Ljava/lang/String;[B)Landroid/util/Pair; */
    public static Object encryptKeyValuePair(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).encryptKey(arg1);
        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mValueAead;
        o1 = api.java.nio.charset.StandardCharsets.UTF_8;
        o1 = ((api.java.lang.String) arg1).getBytes(o1);
        arg2 = ((api.X4.Aead) o0).a(arg2, o1);
        o0 = api.android.util.Pair.$allocate();
        arg2 = api.m5.Base64.d(arg2);
        ((api.android.util.Pair) o0).$init(arg1, arg2);
        return o0;
    }

    /** getAll()Ljava/util/Map; */
    public static Object getAll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mSharedPreferences;
                    o1 = ((api.android.content.SharedPreferences) o1).getAll();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).isReservedKey(o3);
                    if (i3 != 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).decryptKey(o2);
                    o3 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(o2);
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** getBoolean(Ljava/lang/String;Z)Z */
    public static int getBoolean(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(arg1);
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    arg2 = ((api.java.lang.Boolean) arg1).booleanValue();
                case 2:
                    return arg2;
            }
        }
    }

    /** getFloat(Ljava/lang/String;F)F */
    public static float getFloat(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(arg1);
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    bits2 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                case 2:
                    return Float.intBitsToFloat(bits2);
            }
        }
    }

    /** getInt(Ljava/lang/String;I)I */
    public static int getInt(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(arg1);
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    arg2 = ((api.java.lang.Integer) arg1).intValue();
                case 2:
                    return arg2;
            }
        }
    }

    /** getLong(Ljava/lang/String;J)J */
    public static long getLong(Object self, Object arg1, long arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(arg1);
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    arg2 = ((api.java.lang.Long) arg1).longValue();
                case 2:
                    return arg2;
            }
        }
    }

    /** getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getString(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(arg1);
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                case 2:
                    return arg2;
            }
        }
    }

    /** getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set; */
    public static Object getStringSet(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).getDecryptedObject(arg1);
                    i0 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.collection.ArraySet.$allocate();
                    ((api.androidx.collection.ArraySet) arg1).$init();
                case 3:
                    i0 = ((api.java.util.Set) arg1).size();
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    arg2 = arg1;
                case 5:
                    return arg2;
            }
        }
    }

    /** isReservedKey(Ljava/lang/String;)Z */
    public static int isReservedKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V */
    public static void registerOnSharedPreferenceChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** unregisterOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V */
    public static void unregisterOnSharedPreferenceChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedSharedPreferences) self).mListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }
}
