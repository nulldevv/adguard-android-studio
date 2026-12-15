package lowered.androidx.recyclerview.widget;

/** MessageThreadUtil.java (androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) */
public final class MessageThreadUtil$SyncQueueItem {
    /** Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public static Object sPool;
    /** Ljava/lang/Object; */
    public static Object sPoolLock;
    public int arg1;
    public int arg2;
    public int arg3;
    public int arg4;
    public int arg5;
    /** Ljava/lang/Object; */
    public Object data;
    /** Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public Object next;
    public int what;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPoolLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** obtainMessage(III)Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public static Object obtainMessage(int arg1, int arg2, int arg3) throws Throwable {
        Object o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i0 = arg1;
        i1 = arg2;
        i2 = arg3;
        oA0 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(i0, i1, i2, i3, i4, i5, o6);
        return oA0;
    }

    /** obtainMessage(IIIIIILjava/lang/Object;)Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public static Object obtainMessage$2(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPoolLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPool;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.$allocate();
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).$init();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).next;
                        api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPool = o2;
                        i2 = 0;
                        o2 = null;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).next = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).what = arg1;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).arg1 = arg2;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).arg2 = arg3;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).arg3 = arg4;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).arg4 = arg5;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).arg5 = arg6;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).data = arg7;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) oA0;
            }
        }
    }

    /** obtainMessage(IILjava/lang/Object;)Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public static Object obtainMessage$3(int arg1, int arg2, Object arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i0 = arg1;
        i1 = arg2;
        o6 = arg3;
        oA0 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(i0, i1, i2, i3, i4, i5, o6);
        return oA0;
    }

    /** recycle()V */
    public static void recycle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).next = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).arg5 = i1;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).arg4 = i1;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).arg3 = i1;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).arg2 = i1;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).arg1 = i1;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).what = i1;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).data = o0;
                    o0 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPoolLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPool;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) self).next = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.sPool = self;
                        bridge.Runtime.unlock(o0);
                        return;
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
                    throw (Throwable) o1;
            }
        }
    }
}
