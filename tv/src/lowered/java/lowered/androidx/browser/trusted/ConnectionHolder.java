package lowered.androidx.browser.trusted;

/** ConnectionHolder.java (androidx.browser.trusted.ConnectionHolder) */
public final class ConnectionHolder {
    public static final int STATE_AWAITING_CONNECTION = 0;
    public static final int STATE_CANCELLED = 3;
    public static final int STATE_CONNECTED = 1;
    public static final int STATE_DISCONNECTED = 2;
    /** Ljava/lang/Exception; */
    public Object mCancellationException;
    /** Ljava/lang/Runnable; */
    public Object mCloseRunnable;
    /** Ljava/util/List; */
    public Object mCompleters;
    /** Landroidx/browser/trusted/TrustedWebActivityServiceConnection; */
    public Object mService;
    public int mState;
    /** Landroidx/browser/trusted/ConnectionHolder$WrapperFactory; */
    public Object mWrapperFactory;

    /** <init>(Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.trusted.ConnectionHolder$WrapperFactory.$allocate();
        ((api.androidx.browser.trusted.ConnectionHolder$WrapperFactory) o0).$init();
        ((api.androidx.browser.trusted.ConnectionHolder) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/Runnable;Landroidx/browser/trusted/ConnectionHolder$WrapperFactory;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.browser.trusted.ConnectionHolder) self).mState = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.browser.trusted.ConnectionHolder) self).mCompleters = o0;
        ((api.androidx.browser.trusted.ConnectionHolder) self).mCloseRunnable = arg1;
        ((api.androidx.browser.trusted.ConnectionHolder) self).mWrapperFactory = arg2;
        return;
    }

    /** a(Landroidx/browser/trusted/ConnectionHolder;Landroidx/concurrent/futures/CallbackToFutureAdapter$Completer;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.browser.trusted.ConnectionHolder) arg1).lambda$getServiceWrapper$0(arg2);
        return arg1;
    }

    /** lambda$getServiceWrapper$0(Landroidx/concurrent/futures/CallbackToFutureAdapter$Completer;)Ljava/lang/Object; */
    public static Object lambda$getServiceWrapper$0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mState;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    iA1 = 2;
                    if (i0 == iA1) { block = 6; continue; }
                case 3:
                    iA1 = 3;
                    if (i0 == iA1) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Connection state is invalid";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCancellationException;
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Service has been disconnected.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mService;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) arg1).set(o0);
                    block = 11; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "ConnectionHolder state is incorrect.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCompleters;
                    ((api.java.util.List) o0).add(arg1);
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ConnectionHolder, state = ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mState;
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** cancel(Ljava/lang/Exception;)V */
    public static void cancel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCompleters;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer.class);
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) o1).setException(arg1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCompleters;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCloseRunnable;
                    ((api.java.lang.Runnable) o0).run();
                    i0 = 3;
                    ((api.androidx.browser.trusted.ConnectionHolder) self).mState = i0;
                    ((api.androidx.browser.trusted.ConnectionHolder) self).mCancellationException = arg1;
                    return;
            }
        }
    }

    /** getServiceWrapper()LW4/a; */
    public static Object getServiceWrapper(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.trusted.a.$allocate();
        ((api.androidx.browser.trusted.a) o0).$init(self);
        o0 = api.androidx.concurrent.futures.CallbackToFutureAdapter.getFuture(o0);
        return o0;
    }

    /** onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V */
    public static void onServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mWrapperFactory;
                    arg1 = ((api.androidx.browser.trusted.ConnectionHolder$WrapperFactory) o0).create(arg1, arg2);
                    ((api.androidx.browser.trusted.ConnectionHolder) self).mService = arg1;
                    arg1 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCompleters;
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer.class);
                    o0 = ((api.androidx.browser.trusted.ConnectionHolder) self).mService;
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) arg2).set(o0);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCompleters;
                    ((api.java.util.List) arg1).clear();
                    iA1 = 1;
                    ((api.androidx.browser.trusted.ConnectionHolder) self).mState = iA1;
                    return;
            }
        }
    }

    /** onServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void onServiceDisconnected(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.browser.trusted.ConnectionHolder) self).mService = arg1;
        arg1 = ((api.androidx.browser.trusted.ConnectionHolder) self).mCloseRunnable;
        ((api.java.lang.Runnable) arg1).run();
        iA1 = 2;
        ((api.androidx.browser.trusted.ConnectionHolder) self).mState = iA1;
        return;
    }
}
