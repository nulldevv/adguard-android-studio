package lowered.androidx.browser.trusted;

/** TrustedWebActivityServiceConnectionPool.java (androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) */
public final class TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask {
    /** Landroid/content/Context; */
    public Object mAppContext;
    /** Landroidx/browser/trusted/ConnectionHolder; */
    public Object mConnection;
    /** Landroid/content/Intent; */
    public Object mIntent;

    /** <init>(Landroid/content/Context;Landroid/content/Intent;Landroidx/browser/trusted/ConnectionHolder;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.android.os.AsyncTask) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mAppContext = arg1;
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mIntent = arg2;
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mConnection = arg3;
        return;
    }

    /** doInBackground([Ljava/lang/Void;)Ljava/lang/Exception; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mAppContext;
                        o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mIntent;
                        o1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mConnection;
                        i2 = 4097;
                        iA1 = ((api.android.content.Context) arg1).bindService(o0, o1, i2);
                        if (iA1 == 0) { block = 2; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        return arg1;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mAppContext;
                        o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mConnection;
                        ((api.android.content.Context) arg1).unbindService(o0);
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        o0 = "Could not bind to the service";
                        ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    o0 = "TWAConnectionPool";
                    o1 = "SecurityException while binding.";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o1, arg1);
                    return arg1;
            }
        }
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void[].class);
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).doInBackground(arg1);
        return arg1;
    }

    /** onPostExecute(Ljava/lang/Exception;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).mConnection;
                    ((api.androidx.browser.trusted.ConnectionHolder) o0).cancel(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Exception.class);
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) self).onPostExecute(arg1);
        return;
    }
}
