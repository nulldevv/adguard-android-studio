package lowered.Z3;

/** DefaultStoriesPlayer.kt (Z3.a) */
public final class DefaultStoriesPlayer {
    /** Lb4/b; */
    public Object config;
    /** LZ3/j; */
    public Object scheduler;
    /** LB6/a; */
    public Object timeProvider;
    /** LZ3/i; */
    public Object _playback;
    /** Landroid/os/Handler; */
    public Object mainHandler;
    /** Landroidx/lifecycle/LiveData; */
    public Object playback;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object _content;
    /** Landroidx/lifecycle/LiveData; */
    public Object content;
    /** Lc4/h; */
    public Object closeEvents;
    /** Lc4/h; */
    public Object groupChangeRequests;
    /** LZ3/k; */
    public Object playbackState;
    public long publication;
    public int publicationDepth;
    /** Ljava/util/List; */
    public Object deferredEffects;
    /** Ljava/lang/Object; */
    public Object loadingRequest;
    public boolean pageShownPending;
    /** Ljava/util/List; */
    public Object groups;
    /** Ljava/util/Set; */
    public Object pauseReasons;
    public long timeLeftMs;
    public long timerStartedAtMs;
    public boolean timerArmed;
    public long timerGeneration;

    /** <init>(La4/b;La4/c;Lb4/b;LZ3/j;LB6/a;)V */
    public static void initialize(Object self, Object dataSource, Object observer, Object config, Object scheduler, Object timeProvider) throws Throwable {
        long lA1 = 0L;
        observer = "dataSource";
        api.kotlin.jvm.internal.Intrinsics.f(dataSource, observer);
        dataSource = "config";
        api.kotlin.jvm.internal.Intrinsics.f(config, dataSource);
        dataSource = "scheduler";
        api.kotlin.jvm.internal.Intrinsics.f(scheduler, dataSource);
        dataSource = "timeProvider";
        api.kotlin.jvm.internal.Intrinsics.f(timeProvider, dataSource);
        ((api.java.lang.Object) self).$init();
        ((api.Z3.DefaultStoriesPlayer) self).config = config;
        ((api.Z3.DefaultStoriesPlayer) self).scheduler = scheduler;
        ((api.Z3.DefaultStoriesPlayer) self).timeProvider = timeProvider;
        dataSource = api.Z3.StoryPlaybackLiveData.$allocate();
        ((api.Z3.StoryPlaybackLiveData) dataSource).$init();
        ((api.Z3.DefaultStoriesPlayer) self)._playback = dataSource;
        observer = api.android.os.Handler.$allocate();
        scheduler = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) observer).$init(scheduler);
        ((api.Z3.DefaultStoriesPlayer) self).mainHandler = observer;
        ((api.Z3.DefaultStoriesPlayer) self).playback = dataSource;
        dataSource = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) dataSource).$init();
        ((api.Z3.DefaultStoriesPlayer) self)._content = dataSource;
        ((api.Z3.DefaultStoriesPlayer) self).content = dataSource;
        dataSource = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) dataSource).$init();
        ((api.Z3.DefaultStoriesPlayer) self).closeEvents = dataSource;
        dataSource = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) dataSource).$init();
        ((api.Z3.DefaultStoriesPlayer) self).groupChangeRequests = dataSource;
        dataSource = api.Z3.StoryPlaybackState$b.a;
        ((api.Z3.DefaultStoriesPlayer) self).playbackState = dataSource;
        dataSource = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dataSource).$init();
        ((api.Z3.DefaultStoriesPlayer) self).deferredEffects = dataSource;
        dataSource = api.n6.q.m();
        ((api.Z3.DefaultStoriesPlayer) self).groups = dataSource;
        dataSource = api.n6.V.d();
        ((api.Z3.DefaultStoriesPlayer) self).pauseReasons = dataSource;
        lA1 = ((api.b4.StoryViewerConfig) config).getPageDurationMs();
        ((api.Z3.DefaultStoriesPlayer) self).timeLeftMs = lA1;
        return;
    }

    /** a(La4/a;)V */
    public static void a(Object self, Object reason) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reason";
                    api.kotlin.jvm.internal.Intrinsics.f(reason, o0);
                    o0 = ((api.Z3.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.Z3.StoryPlaybackState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.Z3.DefaultStoriesPlayer) self).loadingRequest = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.Z3.DefaultStoriesPlayer) self).pageShownPending = i0;
                    ((api.Z3.DefaultStoriesPlayer) self).c();
                    ((api.Z3.DefaultStoriesPlayer) self).b();
                    ((api.Z3.DefaultStoriesPlayer) self).g(o1);
                    o0 = ((api.Z3.DefaultStoriesPlayer) self).getCloseEvents();
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(reason);
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.Z3.DefaultStoriesPlayer) self).timerGeneration;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.Z3.DefaultStoriesPlayer) self).timerGeneration = l0;
        o0 = ((api.Z3.DefaultStoriesPlayer) self).scheduler;
        ((api.Z3.StoryPlaybackScheduler) o0).cancel();
        i0 = 0;
        o0 = null;
        ((api.Z3.DefaultStoriesPlayer) self).timerArmed = i0;
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z3.DefaultStoriesPlayer) self).timerArmed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = ((api.Z3.DefaultStoriesPlayer) self).getRemainingMs();
                    ((api.Z3.DefaultStoriesPlayer) self).b();
                    ((api.Z3.DefaultStoriesPlayer) self).timeLeftMs = l0;
                    return;
            }
        }
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z3.DefaultStoriesPlayer) self).publication;
                    l2 = 1L;
                    l0 = l0 + l2;
                    ((api.Z3.DefaultStoriesPlayer) self).publication = l0;
                    i2 = ((api.Z3.DefaultStoriesPlayer) self).publicationDepth;
                    i2 = i2 + 1;
                    ((api.Z3.DefaultStoriesPlayer) self).publicationDepth = i2;
                case 1:
                    try {
                        o2 = ((api.Z3.DefaultStoriesPlayer) self)._playback;
                        o3 = api.b4.StoryPlaybackSnapshot.$allocate();
                        o4 = ((api.Z3.DefaultStoriesPlayer) self).playbackState;
                        i5 = 0;
                        o5 = null;
                        ((api.b4.StoryPlaybackSnapshot) o3).$init(o5, o4);
                        ((api.androidx.lifecycle.MutableLiveData) o2).setValue(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    i2 = ((api.Z3.DefaultStoriesPlayer) self).publicationDepth;
                    i2 = i2 + -1;
                    ((api.Z3.DefaultStoriesPlayer) self).publicationDepth = i2;
                    if (i2 != 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.Z3.DefaultStoriesPlayer) self)._playback;
                    i2 = ((api.Z3.StoryPlaybackLiveData) o2).isNotifying();
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.Z3.DefaultStoriesPlayer) self).deferredEffects;
                    o2 = api.n6.q.Z0(o2);
                    o3 = ((api.Z3.DefaultStoriesPlayer) self).deferredEffects;
                    ((api.java.util.List) o3).clear();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.B6.Functions$a.class);
                    ((api.B6.Functions$a) o3).invoke();
                    block = 5; continue;
                case 7:
                    return l0;
                case 8:
                    o0 = caughtError;
                    i1 = ((api.Z3.DefaultStoriesPlayer) self).publicationDepth;
                    i1 = i1 + -1;
                    ((api.Z3.DefaultStoriesPlayer) self).publicationDepth = i1;
                    throw (Throwable) o0;
            }
        }
    }

    /** e()Lc4/h; */
    public static Object getCloseEvents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z3.DefaultStoriesPlayer) self).closeEvents;
        return o0;
    }

    /** f()J */
    public static long getRemainingMs(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z3.DefaultStoriesPlayer) self).timerArmed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.Z3.DefaultStoriesPlayer) self).timeLeftMs;
                    o2 = ((api.Z3.DefaultStoriesPlayer) self).timeProvider;
                    o2 = ((api.B6.Functions$a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) o2).longValue();
                    l4 = ((api.Z3.DefaultStoriesPlayer) self).timerStartedAtMs;
                    l2 = l2 - l4;
                    l0 = l0 - l2;
                    l2 = 0L;
                    l0 = api.H6.l.d(l0, l2);
                    block = 3; continue;
                case 2:
                    l0 = ((api.Z3.DefaultStoriesPlayer) self).timeLeftMs;
                case 3:
                    return l0;
            }
        }
    }

    /** g(LZ3/k;)J */
    public static long g(Object self, Object newState) throws Throwable {
        long l0 = 0L;
        ((api.Z3.DefaultStoriesPlayer) self).playbackState = newState;
        l0 = ((api.Z3.DefaultStoriesPlayer) self).d();
        return l0;
    }
}
