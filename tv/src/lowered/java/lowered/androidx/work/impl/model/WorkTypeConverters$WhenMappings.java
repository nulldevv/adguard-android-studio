package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.WorkTypeConverters$WhenMappings */
public final class WorkTypeConverters$WhenMappings {
    /** [I */
    public static int[] $EnumSwitchMapping$0;
    /** [I */
    public static int[] $EnumSwitchMapping$1;
    /** [I */
    public static int[] $EnumSwitchMapping$2;
    /** [I */
    public static int[] $EnumSwitchMapping$3;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.WorkInfo$State.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.androidx.work.WorkInfo$State.RUNNING;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.androidx.work.WorkInfo$State.SUCCEEDED;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.androidx.work.WorkInfo$State.FAILED;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i5 = 5;
                case 9:
                    try {
                        o6 = api.androidx.work.WorkInfo$State.BLOCKED;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o6 = api.androidx.work.WorkInfo$State.CANCELLED;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 6;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$0 = o0;
                    o0 = api.androidx.work.BackoffPolicy.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 12:
                    try {
                        o6 = api.androidx.work.BackoffPolicy.EXPONENTIAL;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o6 = api.androidx.work.BackoffPolicy.LINEAR;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$1 = o0;
                    o0 = api.androidx.work.NetworkType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 15:
                    try {
                        o6 = api.androidx.work.NetworkType.NOT_REQUIRED;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o6 = api.androidx.work.NetworkType.CONNECTED;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o6 = api.androidx.work.NetworkType.UNMETERED;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o3 = api.androidx.work.NetworkType.NOT_ROAMING;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o3 = api.androidx.work.NetworkType.METERED;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$2 = o0;
                    o0 = api.androidx.work.OutOfQuotaPolicy.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 21:
                    try {
                        o3 = api.androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o1 = api.androidx.work.OutOfQuotaPolicy.DROP_WORK_REQUEST;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    api.androidx.work.impl.model.WorkTypeConverters$WhenMappings.$EnumSwitchMapping$3 = o0;
                    return;
            }
        }
    }
}
