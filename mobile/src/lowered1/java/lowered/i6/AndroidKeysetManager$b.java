package lowered.i6;

/** AndroidKeysetManager.java (i6.a$b) */
public final class AndroidKeysetManager$b {
    /** Landroid/content/Context; */
    public Object a;
    public String b;
    public String c;
    public String d;
    /** Lb6/a; */
    public Object e;
    public boolean f;
    /** Lb6/l; */
    public Object g;
    /** Lb6/o; */
    public Object h;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.i6.AndroidKeysetManager$b) self).a = o0;
        ((api.i6.AndroidKeysetManager$b) self).b = o0;
        ((api.i6.AndroidKeysetManager$b) self).c = o0;
        ((api.i6.AndroidKeysetManager$b) self).d = o0;
        ((api.i6.AndroidKeysetManager$b) self).e = o0;
        i1 = 1;
        ((api.i6.AndroidKeysetManager$b) self).f = i1;
        ((api.i6.AndroidKeysetManager$b) self).g = o0;
        return;
    }

    /** a(Li6/a$b;)Landroid/content/Context; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.i6.AndroidKeysetManager$b) arg1).a;
        return arg1;
    }

    /** b(Li6/a$b;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.i6.AndroidKeysetManager$b) arg1).b;
        return arg1;
    }

    /** c(Li6/a$b;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.i6.AndroidKeysetManager$b) arg1).c;
        return arg1;
    }

    /** d(Li6/a$b;)Lb6/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.i6.AndroidKeysetManager$b) arg1).e;
        return arg1;
    }

    /** e(Li6/a$b;)Lb6/o; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.i6.AndroidKeysetManager$b) arg1).h;
        return arg1;
    }

    /** h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)[B */
    public static Object h(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 10; continue; }
                case 1:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.android.preference.PreferenceManager.getDefaultSharedPreferences(arg1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.content.Context) arg1).getSharedPreferences(arg3, i0);
                case 4:
                    iA2 = 0;
                    arg3 = null;
                case 5:
                    try {
                        arg1 = ((api.android.content.SharedPreferences) arg1).getString(arg2, arg3);
                        if (arg1 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        return arg3;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        arg1 = api.q6.Hex.a(arg1);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.java.io.CharConversionException.$allocate();
                    arg3 = "can\'t read keyset; the pref value %s is not a valid hex string";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.java.io.CharConversionException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "keysetName cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f()Li6/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.i6.AndroidKeysetManager$b) self).b;
                        if (o0 == null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    try {
                        o0 = api.i6.AndroidKeysetManager.a();
                        bridge.Runtime.lock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.i6.AndroidKeysetManager$b) self).a;
                        o2 = ((api.i6.AndroidKeysetManager$b) self).b;
                        o3 = ((api.i6.AndroidKeysetManager$b) self).c;
                        o1 = api.i6.AndroidKeysetManager$b.h(o1, o2, o3);
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.i6.AndroidKeysetManager$b) self).d;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.i6.AndroidKeysetManager$b) self).k();
                        ((api.i6.AndroidKeysetManager$b) self).e = o1;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.i6.AndroidKeysetManager$b) self).g();
                        ((api.i6.AndroidKeysetManager$b) self).h = o1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.i6.AndroidKeysetManager$b) self).d;
                        if (o2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i2 = api.i6.AndroidKeysetManager.b();
                        if (i2 != 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.i6.AndroidKeysetManager$b) self).j(o1);
                        ((api.i6.AndroidKeysetManager$b) self).h = o1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.i6.AndroidKeysetManager$b) self).i(o1);
                        ((api.i6.AndroidKeysetManager$b) self).h = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o1 = api.i6.AndroidKeysetManager.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.i6.AndroidKeysetManager) o1).$init(self, o2);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 15:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o0 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 18:
                    try {
                        o0 = api.java.lang.IllegalArgumentException.$allocate();
                        o1 = "keysetName cannot be null";
                        ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 19:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** g()Lb6/o; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i6.AndroidKeysetManager$b) self).g;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.b6.KeysetManager.i();
                    o1 = ((api.i6.AndroidKeysetManager$b) self).g;
                    o0 = ((api.b6.KeysetManager) o0).a(o1);
                    o1 = ((api.b6.KeysetManager) o0).d();
                    o1 = ((api.b6.KeysetHandle) o1).i();
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.o6.KeysetInfo) o1).a0(i2);
                    i1 = ((api.o6.KeysetInfo$c) o1).a0();
                    o0 = ((api.b6.KeysetManager) o0).h(i1);
                    o1 = api.i6.SharedPrefKeysetWriter.$allocate();
                    o2 = ((api.i6.AndroidKeysetManager$b) self).a;
                    o3 = ((api.i6.AndroidKeysetManager$b) self).b;
                    o4 = ((api.i6.AndroidKeysetManager$b) self).c;
                    ((api.i6.SharedPrefKeysetWriter) o1).$init(o2, o3, o4);
                    o2 = ((api.i6.AndroidKeysetManager$b) self).e;
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.b6.KeysetManager) o0).d();
                    o3 = ((api.i6.AndroidKeysetManager$b) self).e;
                    ((api.b6.KeysetHandle) o2).r(o1, o3);
                    block = 4; continue;
                case 3:
                    o2 = ((api.b6.KeysetManager) o0).d();
                    api.b6.CleartextKeysetHandle.b(o2, o1);
                case 4:
                    return o0;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "cannot read or generate keyset";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** i([B)Lb6/o; */
    public static Object i(Object self, Object arg1) throws Throwable {
        arg1 = api.b6.BinaryKeysetReader.b(arg1);
        arg1 = api.b6.CleartextKeysetHandle.a(arg1);
        arg1 = api.b6.KeysetManager.j(arg1);
        return arg1;
    }

    /** j([B)Lb6/o; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.i6.AndroidKeystoreKmsClient.$allocate();
                        ((api.i6.AndroidKeystoreKmsClient) o0).$init();
                        o1 = ((api.i6.AndroidKeysetManager$b) self).d;
                        o0 = ((api.i6.AndroidKeystoreKmsClient) o0).b(o1);
                        ((api.i6.AndroidKeysetManager$b) self).e = o0;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.security.ProviderException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 1:
                    try {
                        o0 = api.b6.BinaryKeysetReader.b(arg1);
                        o1 = ((api.i6.AndroidKeysetManager$b) self).e;
                        o0 = api.b6.KeysetHandle.n(o0, o1);
                        arg1 = api.b6.KeysetManager.j(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                case 5:
                    try {
                        arg1 = ((api.i6.AndroidKeysetManager$b) self).i(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    throw (Throwable) o0;
                case 8:
                    o0 = caughtError;
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                case 10:
                    try {
                        arg1 = ((api.i6.AndroidKeysetManager$b) self).i(arg1);
                        o1 = api.i6.AndroidKeysetManager.c();
                        o2 = "cannot use Android Keystore, it\'ll be disabled";
                        api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o2, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return arg1;
                case 12:
                    throw (Throwable) o0;
            }
        }
    }

    /** k()Lb6/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cannot use Android Keystore, it\'ll be disabled";
                    i1 = api.i6.AndroidKeysetManager.b();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.i6.AndroidKeysetManager.c();
                    o1 = "Android Keystore requires at least Android M";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    return o2;
                case 2:
                    o1 = api.i6.AndroidKeystoreKmsClient.$allocate();
                    ((api.i6.AndroidKeystoreKmsClient) o1).$init();
                case 3:
                    try {
                        o3 = ((api.i6.AndroidKeysetManager$b) self).d;
                        i3 = api.i6.AndroidKeystoreKmsClient.d(o3);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.security.ProviderException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.i6.AndroidKeysetManager$b) self).d;
                        o0 = ((api.i6.AndroidKeystoreKmsClient) o1).b(o4);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.security.ProviderException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return o0;
                case 6:
                    o1 = caughtError;
                    block = 8; continue;
                case 7:
                    o1 = caughtError;
                case 8:
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = api.i6.AndroidKeysetManager.c();
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o3, o0, o1);
                    return o2;
                case 10:
                    o0 = api.java.security.KeyStoreException.$allocate();
                    o2 = ((api.i6.AndroidKeysetManager$b) self).d;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "the master key %s exists but is unusable";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((api.java.security.KeyStoreException) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 11:
                    o1 = caughtError;
                    block = 13; continue;
                case 12:
                    o1 = caughtError;
                case 13:
                    o3 = api.i6.AndroidKeysetManager.c();
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o3, o0, o1);
                    return o2;
            }
        }
    }

    /** l(Lb6/l;)Li6/a$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        ((api.i6.AndroidKeysetManager$b) self).g = arg1;
        return self;
    }

    /** m(Ljava/lang/String;)Li6/a$b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android-keystore://";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.i6.AndroidKeysetManager$b) self).f;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.i6.AndroidKeysetManager$b) self).d = arg1;
                    return self;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "cannot call withMasterKeyUri() after calling doNotUseKeystore()";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "key URI must start with android-keystore://";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Li6/a$b; */
    public static Object n(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.i6.AndroidKeysetManager$b) self).a = arg1;
                    ((api.i6.AndroidKeysetManager$b) self).b = arg2;
                    ((api.i6.AndroidKeysetManager$b) self).c = arg3;
                    return self;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "need a keyset name";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "need an Android context";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
