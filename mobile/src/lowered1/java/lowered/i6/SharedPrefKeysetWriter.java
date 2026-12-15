package lowered.i6;

/** SharedPrefKeysetWriter.java (i6.d) */
public final class SharedPrefKeysetWriter {
    /** Landroid/content/SharedPreferences$Editor; */
    public Object a;
    public String b;

    /** <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    ((api.i6.SharedPrefKeysetWriter) self).b = arg2;
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.android.preference.PreferenceManager.getDefaultSharedPreferences(arg1);
                    arg1 = ((api.android.content.SharedPreferences) arg1).edit();
                    ((api.i6.SharedPrefKeysetWriter) self).a = arg1;
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((api.android.content.Context) arg1).getSharedPreferences(arg3, iA2);
                    arg1 = ((api.android.content.SharedPreferences) arg1).edit();
                    ((api.i6.SharedPrefKeysetWriter) self).a = arg1;
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "keysetName cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Lo6/z;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i6.SharedPrefKeysetWriter) self).a;
                    o1 = ((api.i6.SharedPrefKeysetWriter) self).b;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).h();
                    arg1 = api.q6.Hex.b(arg1);
                    arg1 = ((api.android.content.SharedPreferences$Editor) o0).putString(o1, arg1);
                    iA1 = ((api.android.content.SharedPreferences$Editor) arg1).commit();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.io.IOException.$allocate();
                    o0 = "Failed to write to SharedPreferences";
                    ((api.java.io.IOException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lo6/I;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i6.SharedPrefKeysetWriter) self).a;
                    o1 = ((api.i6.SharedPrefKeysetWriter) self).b;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).h();
                    arg1 = api.q6.Hex.b(arg1);
                    arg1 = ((api.android.content.SharedPreferences$Editor) o0).putString(o1, arg1);
                    iA1 = ((api.android.content.SharedPreferences$Editor) arg1).commit();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.io.IOException.$allocate();
                    o0 = "Failed to write to SharedPreferences";
                    ((api.java.io.IOException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
