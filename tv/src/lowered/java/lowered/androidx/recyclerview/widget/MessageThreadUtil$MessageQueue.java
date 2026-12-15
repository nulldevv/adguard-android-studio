package lowered.androidx.recyclerview.widget;

/** MessageThreadUtil.java (androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) */
public final class MessageThreadUtil$MessageQueue {
    /** Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public Object mRoot;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** next()Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    try {
                        o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).next;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** removeMessages(I)V */
    public static void removeMessages(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).what;
                        if (i1 != arg1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).next;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot = o1;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).recycle();
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        if (o0 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).next;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).next;
                        i3 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).what;
                        if (i3 != arg1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).next = o2;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o1).recycle();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = o1;
                case 12:
                    o1 = o2;
                    block = 7; continue;
                case 13:
                    bridge.Runtime.unlock(self);
                    return;
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** sendMessage(Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem;)V */
    public static void sendMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 9; continue;
                case 5:
                    try {
                        o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).next;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).next = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** sendMessageAtFrontOfQueue(Landroidx/recyclerview/widget/MessageThreadUtil$SyncQueueItem;)V */
    public static void sendMessageAtFrontOfQueue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) arg1).next = o0;
                        ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) self).mRoot = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
