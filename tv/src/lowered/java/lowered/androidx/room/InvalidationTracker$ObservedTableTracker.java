package lowered.androidx.room;

/** InvalidationTracker.kt (androidx.room.InvalidationTracker$ObservedTableTracker) */
public final class InvalidationTracker$ObservedTableTracker {
    public static final int ADD = 1;
    /** Landroidx/room/InvalidationTracker$ObservedTableTracker$Companion; */
    public static Object Companion;
    public static final int NO_OP = 0;
    public static final int REMOVE = 2;
    public boolean needsSync;
    /** [J */
    public long[] tableObservers;
    /** [I */
    public int[] triggerStateChanges;
    /** [Z */
    public boolean[] triggerStates;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.InvalidationTracker$ObservedTableTracker$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.InvalidationTracker$ObservedTableTracker$Companion) o0).$init(o1);
        api.androidx.room.InvalidationTracker$ObservedTableTracker.Companion = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int tableCount) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = new long[tableCount];
        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).tableObservers = o0;
        o0 = new boolean[tableCount];
        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStates = o0;
        oA1 = new int[tableCount];
        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStateChanges = oA1;
        return;
    }

    /** getNeedsSync()Z */
    public static int getNeedsSync(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync;
        return i0;
    }

    /** getTableObservers()[J */
    public static Object getTableObservers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).tableObservers;
        return o0;
    }

    /** getTablesToSync()[I */
    public static Object getTablesToSync(Object self) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        long l5 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    try {
                        o0 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).tableObservers;
                        i1 = java.lang.reflect.Array.getLength(o0);
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                        i4 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 5:
                    try {
                        if (i3 >= i1) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 6:
                    try {
                        l5 = ((long[]) o0)[i3];
                        i7 = i4 + 1;
                        l8 = 0L;
                        i5 = Long.compare(l5, l8);
                        i6 = 1;
                        if (i5 <= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    try {
                        i5 = i6;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        i5 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        o8 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStates;
                        i9 = ((byte[]) o8)[i4];
                        if (i5 == i9) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        o9 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStateChanges;
                        if (i5 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        i6 = 2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        ((int[]) o9)[i4] = i6;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        o6 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStateChanges;
                        ((int[]) o6)[i4] = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        ((byte[]) o8)[i4] = (byte) i5;
                        i3 = i3 + 1;
                        i4 = i7;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync = i2;
                        o0 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStateChanges;
                        o0 = ((api.java.lang.Object) o0).$clone();
                        o0 = bridge.Runtime.cast(o0, int[].class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 19:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** onAdded([I)Z */
    public static int onAdded(Object self, Object tableIds) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "tableIds";
                    api.kotlin.jvm.internal.Intrinsics.f(tableIds, o1);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(tableIds);
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i4 = ((int[]) tableIds)[i2];
                        o5 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).tableObservers;
                        l6 = ((long[]) o5)[i4];
                        l8 = 1L;
                        l8 = l8 + l6;
                        ((long[]) o5)[i4] = l8;
                        l4 = 0L;
                        i4 = Long.compare(l6, l4);
                        if (i4 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync = i0;
                        i3 = i0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        tableIds = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = i2 + i0;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        tableIds = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return i3;
                case 9:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) tableIds;
            }
        }
    }

    /** onRemoved([I)Z */
    public static int onRemoved(Object self, Object tableIds) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l6 = 0L, l8 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "tableIds";
                    api.kotlin.jvm.internal.Intrinsics.f(tableIds, o1);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(tableIds);
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i4 = ((int[]) tableIds)[i2];
                        o5 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).tableObservers;
                        l6 = ((long[]) o5)[i4];
                        l8 = 1L;
                        l10 = l6 - l8;
                        ((long[]) o5)[i4] = l10;
                        i4 = Long.compare(l6, l8);
                        if (i4 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync = i0;
                        i3 = i0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        tableIds = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = i2 + i0;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        tableIds = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return i3;
                case 9:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) tableIds;
            }
        }
    }

    /** resetTriggerState()V */
    public static void resetTriggerState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).triggerStates;
                        i1 = 0;
                        o1 = null;
                        api.java.util.Arrays.fill$3(o0, i1);
                        i0 = 1;
                        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync = i0;
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** setNeedsSync(Z)V */
    public static void setNeedsSync(Object self, int arg1) throws Throwable {
        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) self).needsSync = arg1;
        return;
    }
}
