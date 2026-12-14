package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.WorkTypeConverters */
public final class WorkTypeConverters {
    /** Landroidx/work/impl/model/WorkTypeConverters; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.model.WorkTypeConverters.$allocate();
        ((api.androidx.work.impl.model.WorkTypeConverters) o0).$init();
        api.androidx.work.impl.model.WorkTypeConverters.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** backoffPolicyToInt(Landroidx/work/BackoffPolicy;)I */
    public static int backoffPolicyToInt(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backoffPolicy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$1;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** byteArrayToSetOfTriggers([B)Ljava/util/Set; */
    public static Object byteArrayToSetOfTriggers(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bytes";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) o1).$init(arg1);
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    try {
                        o2 = api.java.io.ObjectInputStream.$allocate();
                        ((api.java.io.ObjectInputStream) o2).$init(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.io.ObjectInputStream) o2).readInt();
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        if (i4 >= i3) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.java.io.ObjectInputStream) o2).readUTF();
                        o5 = api.android.net.Uri.parse(o5);
                        i6 = ((api.java.io.ObjectInputStream) o2).readBoolean();
                        o7 = api.androidx.work.Constraints$ContentUriTrigger.$allocate();
                        o8 = "uri";
                        api.kotlin.jvm.internal.p.f(o5, o8);
                        ((api.androidx.work.Constraints$ContentUriTrigger) o7).$init(o5, i6);
                        ((api.java.util.Set) o0).add(o7);
                        i4 = i4 + 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o3 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o3 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        api.q7.c.a(o2, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 17; continue;
                case 11:
                    arg1 = caughtError;
                    block = 19; continue;
                case 12:
                    o2 = caughtError;
                    block = 16; continue;
                case 13:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o4 = caughtError;
                case 15:
                    try {
                        api.q7.c.a(o2, o3);
                        throw (Throwable) o4;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        ((api.java.lang.Throwable) o2).printStackTrace();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        o2 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    api.q7.c.a(o1, arg1);
                    return o0;
                case 19:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    o0 = caughtError;
                    api.q7.c.a(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** intToBackoffPolicy(I)Landroidx/work/BackoffPolicy; */
    public static Object intToBackoffPolicy(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    oA0 = api.androidx.work.BackoffPolicy.LINEAR;
                    block = 5; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = " to BackoffPolicy";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 4:
                    oA0 = api.androidx.work.BackoffPolicy.EXPONENTIAL;
                case 5:
                    return oA0;
            }
        }
    }

    /** intToNetworkType(I)Landroidx/work/NetworkType; */
    public static Object intToNetworkType(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 13; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 12; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 11; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 10; continue; }
                case 4:
                    i0 = 4;
                    if (arg1 == i0) { block = 9; continue; }
                case 5:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 8; continue; }
                case 6:
                    i0 = 5;
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    oA0 = api.androidx.work.NetworkType.TEMPORARILY_UNMETERED;
                    return oA0;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = " to NetworkType";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 9:
                    oA0 = api.androidx.work.NetworkType.METERED;
                    block = 14; continue;
                case 10:
                    oA0 = api.androidx.work.NetworkType.NOT_ROAMING;
                    block = 14; continue;
                case 11:
                    oA0 = api.androidx.work.NetworkType.UNMETERED;
                    block = 14; continue;
                case 12:
                    oA0 = api.androidx.work.NetworkType.CONNECTED;
                    block = 14; continue;
                case 13:
                    oA0 = api.androidx.work.NetworkType.NOT_REQUIRED;
                case 14:
                    return oA0;
            }
        }
    }

    /** intToOutOfQuotaPolicy(I)Landroidx/work/OutOfQuotaPolicy; */
    public static Object intToOutOfQuotaPolicy(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    oA0 = api.androidx.work.OutOfQuotaPolicy.DROP_WORK_REQUEST;
                    block = 5; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = " to OutOfQuotaPolicy";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 4:
                    oA0 = api.androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
                case 5:
                    return oA0;
            }
        }
    }

    /** intToState(I)Landroidx/work/WorkInfo$State; */
    public static Object intToState(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 12; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 11; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 4;
                    if (arg1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 5;
                    if (arg1 != i0) { block = 7; continue; }
                case 6:
                    oA0 = api.androidx.work.WorkInfo$State.CANCELLED;
                    block = 13; continue;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = " to State";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 8:
                    oA0 = api.androidx.work.WorkInfo$State.BLOCKED;
                    block = 13; continue;
                case 9:
                    oA0 = api.androidx.work.WorkInfo$State.FAILED;
                    block = 13; continue;
                case 10:
                    oA0 = api.androidx.work.WorkInfo$State.SUCCEEDED;
                    block = 13; continue;
                case 11:
                    oA0 = api.androidx.work.WorkInfo$State.RUNNING;
                    block = 13; continue;
                case 12:
                    oA0 = api.androidx.work.WorkInfo$State.ENQUEUED;
                case 13:
                    return oA0;
            }
        }
    }

    /** networkTypeToInt(Landroidx/work/NetworkType;)I */
    public static int networkTypeToInt(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "networkType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$2;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 11; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 9; continue; }
                case 3:
                    i2 = 4;
                    if (i0 == i2) { block = 11; continue; }
                case 4:
                    i1 = 5;
                    if (i0 == i1) { block = 9; continue; }
                case 5:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 30;
                    if (i0 < i2) { block = 8; continue; }
                case 6:
                    o0 = api.androidx.work.NetworkType.TEMPORARILY_UNMETERED;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " to int";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 9:
                    i1 = i2;
                    block = 11; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    return i1;
            }
        }
    }

    /** outOfQuotaPolicyToInt(Landroidx/work/OutOfQuotaPolicy;)I */
    public static int outOfQuotaPolicyToInt(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "policy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$3;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** setOfTriggersToByteArray(Ljava/util/Set;)[B */
    public static Object setOfTriggersToByteArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "triggers";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.java.util.Set) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = new byte[iA0];
                    return arg1;
                case 2:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 3:
                    try {
                        o1 = api.java.io.ObjectOutputStream.$allocate();
                        ((api.java.io.ObjectOutputStream) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.Set) arg1).size();
                        ((api.java.io.ObjectOutputStream) o1).writeInt(i2);
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.Constraints$ContentUriTrigger.class);
                        o3 = ((api.androidx.work.Constraints$ContentUriTrigger) o2).getUri();
                        o3 = ((api.android.net.Uri) o3).$toString();
                        ((api.java.io.ObjectOutputStream) o1).writeUTF(o3);
                        i2 = ((api.androidx.work.Constraints$ContentUriTrigger) o2).isTriggeredForDescendants();
                        ((api.java.io.ObjectOutputStream) o1).writeBoolean(i2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    iA0 = 0;
                    arg1 = null;
                case 10:
                    try {
                        api.q7.c.a(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    api.q7.c.a(o0, arg1);
                    arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    o0 = "outputStream.toByteArray()";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    return arg1;
                case 12:
                    arg1 = caughtError;
                    block = 16; continue;
                case 13:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o2 = caughtError;
                case 15:
                    try {
                        api.q7.c.a(o1, arg1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    o1 = caughtError;
                    api.q7.c.a(o0, arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** stateToInt(Landroidx/work/WorkInfo$State;)I */
    public static int stateToInt(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$0;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA0 = 5;
                    block = 8; continue;
                case 3:
                    iA0 = 4;
                    block = 8; continue;
                case 4:
                    iA0 = 3;
                    block = 8; continue;
                case 5:
                    iA0 = 2;
                    block = 8; continue;
                case 6:
                    iA0 = 1;
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return iA0;
            }
        }
    }
}
