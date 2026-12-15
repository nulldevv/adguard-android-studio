package lowered.androidx.localbroadcastmanager.content;

/** LocalBroadcastManager.java (androidx.localbroadcastmanager.content.LocalBroadcastManager) */
public final class LocalBroadcastManager {
    public static final boolean DEBUG = false;
    public static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    public static final String TAG = "LocalBroadcastManager";
    /** Landroidx/localbroadcastmanager/content/LocalBroadcastManager; */
    public static Object mInstance;
    /** Ljava/lang/Object; */
    public static Object mLock;
    /** Ljava/util/HashMap; */
    public Object mActions;
    /** Landroid/content/Context; */
    public Object mAppContext;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Ljava/util/ArrayList; */
    public Object mPendingBroadcasts;
    /** Ljava/util/HashMap; */
    public Object mReceivers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.localbroadcastmanager.content.LocalBroadcastManager.mLock = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mActions = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mPendingBroadcasts = o0;
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mAppContext = arg1;
        o0 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager$1.$allocate();
        arg1 = ((api.android.content.Context) arg1).getMainLooper();
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$1) o0).$init(self, arg1);
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mHandler = o0;
        return;
    }

    /** getInstance(Landroid/content/Context;)Landroidx/localbroadcastmanager/content/LocalBroadcastManager; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager.mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager.mInstance;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager.$allocate();
                        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).$init(arg1);
                        api.androidx.localbroadcastmanager.content.LocalBroadcastManager.mInstance = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager.mInstance;
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** executePendingBroadcasts()V */
    public static void executePendingBroadcasts(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mPendingBroadcasts;
                        i1 = ((api.java.util.ArrayList) o1).size();
                        if (i1 > 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = new api.androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord[i1];
                        o3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mPendingBroadcasts;
                        ((api.java.util.ArrayList) o3).toArray(o2);
                        o3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mPendingBroadcasts;
                        ((api.java.util.ArrayList) o3).clear();
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    i0 = 0;
                    o0 = null;
                    i3 = i0;
                case 6:
                    if (i3 >= i1) { block = 0; continue; }
                case 7:
                    o4 = ((Object[]) o2)[i3];
                    o5 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord) o4).receivers;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    i6 = i0;
                case 8:
                    if (i6 >= i5) { block = 12; continue; }
                case 9:
                    o7 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord) o4).receivers;
                    o7 = ((api.java.util.ArrayList) o7).get(i6);
                    o7 = bridge.Runtime.cast(o7, api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.class);
                    i8 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o7).dead;
                    if (i8 != 0) { block = 11; continue; }
                case 10:
                    o7 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o7).receiver;
                    o8 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mAppContext;
                    o9 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord) o4).intent;
                    ((api.android.content.BroadcastReceiver) o7).onReceive(o8, o9);
                case 11:
                    i6 = i6 + 1;
                    block = 8; continue;
                case 12:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    throw (Throwable) o1;
            }
        }
    }

    /** registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V */
    public static void registerReceiver(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.$allocate();
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o1).$init(arg2, arg1);
                        o2 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers;
                        o2 = ((api.java.util.HashMap) o2).get(arg1);
                        o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                        i3 = 1;
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o4 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers;
                        ((api.java.util.HashMap) o4).put(arg1, o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.ArrayList) o2).add(o1);
                        iA1 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.android.content.IntentFilter) arg2).countActions();
                        if (iA1 >= i2) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.android.content.IntentFilter) arg2).getAction(iA1);
                        o4 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mActions;
                        o4 = ((api.java.util.HashMap) o4).get(o2);
                        o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                        if (o4 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o4 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o4).$init(i3);
                        o5 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mActions;
                        ((api.java.util.HashMap) o5).put(o2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.ArrayList) o4).add(o1);
                        iA1 = iA1 + 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** sendBroadcast(Landroid/content/Intent;)Z */
    public static int sendBroadcast(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, o20 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i11 = 0, i16 = 0, i17 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).mReceivers;
                    bridge.Runtime.lock(o2);
                case 1:
                    try {
                        o10 = ((api.android.content.Intent) arg1).getAction();
                        o3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).mAppContext;
                        o3 = ((api.android.content.Context) o3).getContentResolver();
                        o11 = ((api.android.content.Intent) o0).resolveTypeIfNeeded(o3);
                        o12 = ((api.android.content.Intent) arg1).getData();
                        o13 = ((api.android.content.Intent) arg1).getScheme();
                        o14 = ((api.android.content.Intent) arg1).getCategories();
                        i3 = ((api.android.content.Intent) arg1).getFlags();
                        i3 = i3 & 8;
                        if (i3 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i16 = 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i16 = 0;
                        o16 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (i16 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o3 = "LocalBroadcastManager";
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Resolving type ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o11);
                        o5 = " scheme ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o13);
                        o5 = " of intent ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o0);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.android.util.Log.v(o3, o4);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).mActions;
                        o4 = ((api.android.content.Intent) arg1).getAction();
                        o3 = ((api.java.util.HashMap) o3).get(o4);
                        o8 = o3;
                        o8 = bridge.Runtime.cast(o8, api.java.util.ArrayList.class);
                        if (o8 == null) { block = 45; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        if (i16 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o3 = "LocalBroadcastManager";
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Action list: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o8);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.android.util.Log.v(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i3 = 0;
                        o3 = null;
                        o7 = o3;
                        i6 = 0;
                        o6 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.java.util.ArrayList) o8).size();
                        if (i6 >= i3) { block = 38; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.java.util.ArrayList) o8).get(i6);
                        o5 = o3;
                        o5 = bridge.Runtime.cast(o5, api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.class);
                        if (i16 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o3 = "LocalBroadcastManager";
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o9 = "Matching against filter ";
                        ((api.java.lang.StringBuilder) o4).append(o9);
                        o9 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o5).filter;
                        ((api.java.lang.StringBuilder) o4).append$2(o9);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.android.util.Log.v(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        i3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o5).broadcasting;
                        if (i3 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        if (i16 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        o3 = "LocalBroadcastManager";
                        o4 = "  Filter\'s target already added";
                        api.android.util.Log.v(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        i17 = i6;
                        o19 = o8;
                        o18 = o10;
                        o20 = o11;
                        i11 = 1;
                        o10 = o7;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        o3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o5).filter;
                        o9 = "LocalBroadcastManager";
                        o4 = o10;
                        o15 = o5;
                        o5 = o11;
                        i17 = i6;
                        o6 = o13;
                        o18 = o10;
                        o10 = o7;
                        o7 = o12;
                        o19 = o8;
                        o8 = o14;
                        o20 = o11;
                        i11 = 1;
                        i3 = ((api.android.content.IntentFilter) o3).match(o4, o5, o6, o7, o8, o9);
                        if (i3 < 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        if (i16 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    try {
                        o4 = "LocalBroadcastManager";
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "  Filter matched!  match=0x";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o3 = api.java.lang.Integer.toHexString(i3);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o5).$toString();
                        api.android.util.Log.v(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 21:
                    try {
                        if (o10 != null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 23:
                    try {
                        o7 = o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 24:
                    try {
                        ((api.java.util.ArrayList) o7).add(o15);
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o15).broadcasting = i11;
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 25:
                    try {
                        if (i16 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 26:
                    try {
                        i4 = -4;
                        if (i3 == i4) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 27:
                    try {
                        i4 = -3;
                        if (i3 == i4) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 28:
                    try {
                        i4 = -2;
                        if (i3 == i4) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 29:
                    try {
                        i4 = -1;
                        if (i3 == i4) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 30:
                    try {
                        o3 = "unknown reason";
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 31:
                    try {
                        o3 = "type";
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 32:
                    try {
                        o3 = "data";
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 33:
                    try {
                        o3 = "action";
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 34:
                    try {
                        o3 = "category";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 35:
                    try {
                        o4 = "LocalBroadcastManager";
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "  Filter did not match: ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o5).$toString();
                        api.android.util.Log.v(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 36:
                    try {
                        o7 = o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 37:
                    try {
                        i6 = i17 + 1;
                        o10 = o18;
                        o8 = o19;
                        o11 = o20;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 38:
                    try {
                        o10 = o7;
                        i11 = 1;
                        if (o10 == null) { block = 45; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 39:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 40:
                    try {
                        i4 = ((api.java.util.ArrayList) o10).size();
                        if (i3 >= i4) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 41:
                    try {
                        o4 = ((api.java.util.ArrayList) o10).get(i3);
                        o4 = bridge.Runtime.cast(o4, api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.class);
                        i5 = 0;
                        o5 = null;
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o4).broadcasting = i5;
                        i3 = i3 + 1;
                        block = 40; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 42:
                    try {
                        o3 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).mPendingBroadcasts;
                        o4 = api.androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord.$allocate();
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord) o4).$init(o0, o10);
                        ((api.java.util.ArrayList) o3).add(o4);
                        o0 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).mHandler;
                        i0 = ((api.android.os.Handler) o0).hasMessages(i11);
                        if (i0 != 0) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 43:
                    try {
                        o0 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) o1).mHandler;
                        ((api.android.os.Handler) o0).sendEmptyMessage(i11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 44:
                    try {
                        bridge.Runtime.unlock(o2);
                        return i11;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 45:
                    try {
                        bridge.Runtime.unlock(o2);
                        i0 = 0;
                        o0 = null;
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 46:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 47:
                    throw (Throwable) o0;
            }
        }
    }

    /** sendBroadcastSync(Landroid/content/Intent;)V */
    public static void sendBroadcastSync(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).sendBroadcast(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).executePendingBroadcasts();
                case 2:
                    return;
            }
        }
    }

    /** unregisterReceiver(Landroid/content/BroadcastReceiver;)V */
    public static void unregisterReceiver(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mReceivers;
                        o1 = ((api.java.util.HashMap) o1).remove(arg1);
                        o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.ArrayList) o1).size();
                        i3 = 1;
                        i2 = i2 - i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (i2 < 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.java.util.ArrayList) o1).get(i2);
                        o4 = bridge.Runtime.cast(o4, api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.class);
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o4).dead = i3;
                        i5 = 0;
                        o5 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o4).filter;
                        i6 = ((api.android.content.IntentFilter) o6).countActions();
                        if (i5 >= i6) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o6 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o4).filter;
                        o6 = ((api.android.content.IntentFilter) o6).getAction(i5);
                        o7 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mActions;
                        o7 = ((api.java.util.HashMap) o7).get(o6);
                        o7 = bridge.Runtime.cast(o7, api.java.util.ArrayList.class);
                        if (o7 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i8 = ((api.java.util.ArrayList) o7).size();
                        i8 = i8 - i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        if (i8 < 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o9 = ((api.java.util.ArrayList) o7).get(i8);
                        o9 = bridge.Runtime.cast(o9, api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.class);
                        o10 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o9).receiver;
                        if (o10 != arg1) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) o9).dead = i3;
                        ((api.java.util.ArrayList) o7).remove(i8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        i8 = i8 + -1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i7 = ((api.java.util.ArrayList) o7).size();
                        if (i7 > 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o7 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) self).mActions;
                        ((api.java.util.HashMap) o7).remove(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        i5 = i5 + 1;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        i2 = i2 + -1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    throw (Throwable) arg1;
            }
        }
    }
}
