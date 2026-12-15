package lowered.io.sentry;

/** ReplayRecording.java (io.sentry.a1$a) */
public final class ReplayRecording$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.rrweb.RRWebEventType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.io.sentry.ReplayRecording$a.b = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.io.sentry.rrweb.RRWebEventType.IncrementalSnapshot;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 2;
                case 3:
                    try {
                        o2 = api.io.sentry.ReplayRecording$a.b;
                        o3 = api.io.sentry.rrweb.RRWebEventType.Meta;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o2 = api.io.sentry.ReplayRecording$a.b;
                        o3 = api.io.sentry.rrweb.RRWebEventType.Custom;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 3;
                        ((int[]) o2)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    o2 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$b.values();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    o2 = new int[i2];
                    api.io.sentry.ReplayRecording$a.a = o2;
                case 6:
                    try {
                        o3 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$b.MouseInteraction;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = api.io.sentry.ReplayRecording$a.a;
                        o2 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$b.TouchMove;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o1)[i2] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    return;
            }
        }
    }
}
