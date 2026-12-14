package lowered.r3;

/** r3.a$a */
public final class a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.r3.a$a) self).$init();
        return;
    }

    /** a(Lr3/a$a;Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.r3.a$a) arg1).c(arg2, arg3);
        return arg1;
    }

    /** b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.security.crypto.MasterKey$Builder.$allocate();
        ((api.androidx.security.crypto.MasterKey$Builder) o0).$init(arg1);
        o1 = api.androidx.security.crypto.MasterKey$KeyScheme.AES256_GCM;
        o0 = ((api.androidx.security.crypto.MasterKey$Builder) o0).setKeyScheme(o1);
        o0 = ((api.androidx.security.crypto.MasterKey$Builder) o0).build();
        o1 = api.androidx.security.crypto.EncryptedSharedPreferences$PrefKeyEncryptionScheme.AES256_SIV;
        o2 = api.androidx.security.crypto.EncryptedSharedPreferences$PrefValueEncryptionScheme.AES256_GCM;
        arg1 = api.androidx.security.crypto.EncryptedSharedPreferences.create$2(arg1, arg2, o0, o1, o2);
        arg2 = "create(...)";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        return arg1;
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Keystore unavailable, falling back to plain SharedPreferences: ";
                    o1 = "Can\'t get access to encrypted preferences, recreating: ";
                case 1:
                    try {
                        arg1 = ((api.r3.a$a) self).b(arg1, arg2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o2 = caughtError;
                    o3 = api.r3.a.v();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.n) o3).warn(o1, o2);
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    o3 = api.r3.a.v();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.n) o3).warn(o1, o2);
                case 5:
                    ((api.android.content.Context) arg1).deleteSharedPreferences(arg2);
                case 6:
                    try {
                        arg1 = ((api.r3.a$a) self).b(arg1, arg2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    o1 = caughtError;
                    o2 = api.r3.a.v();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o2).warn(o0, o1);
                    block = 10; continue;
                case 9:
                    o1 = caughtError;
                    o2 = api.r3.a.v();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o2).warn(o0, o1);
                case 10:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.content.Context) arg1).getSharedPreferences(arg2, i0);
                    arg2 = "getSharedPreferences(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    return arg1;
            }
        }
    }
}
