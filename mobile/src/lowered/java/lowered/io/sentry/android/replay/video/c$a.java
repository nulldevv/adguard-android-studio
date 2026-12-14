package lowered.io.sentry.android.replay.video;

/** io.sentry.android.replay.video.c$a */
public final class c$a {
    /** Lio/sentry/android/replay/video/c$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.video.c$a.$allocate();
        ((api.io.sentry.android.replay.video.c$a) o0).$init();
        api.io.sentry.android.replay.video.c$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.media.MediaCodecList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.android.media.MediaCodecList) o0).$init(i1);
                    o0 = ((api.android.media.MediaCodecList) o0).getCodecInfos();
                    o2 = "MediaCodecList(MediaCode\u2026)\n            .codecInfos";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.android.media.MediaCodecInfo) o4).getName();
                    o5 = "it.name";
                    api.kotlin.jvm.internal.p.f(o4, o5);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    o7 = "c2.exynos";
                    i4 = api.N8.o.P(o4, o7, i1, i5, o6);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.java.lang.Boolean.valueOf(i1);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.c$a) self).invoke();
        return o0;
    }
}
