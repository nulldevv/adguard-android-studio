package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** DefaultStoriesPlayer.kt (com.adguard.mobile.multikit.common.ui.stories.a) */
public final class DefaultStoriesPlayer {
    public long timerGeneration;
    /** Ld5/c; */
    public Object dataSource;
    /** Ld5/d; */
    public Object observer;
    /** Le5/d; */
    public Object config;
    /** Lc5/o; */
    public Object scheduler;
    /** Lt7/a; */
    public Object timeProvider;
    /** Lc5/n; */
    public Object _playback;
    /** Landroid/os/Handler; */
    public Object mainHandler;
    /** Landroidx/lifecycle/LiveData; */
    public Object playback;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object _content;
    /** Landroidx/lifecycle/LiveData; */
    public Object content;
    /** Lg5/l; */
    public Object closeEvents;
    /** Lg5/l; */
    public Object groupChangeRequests;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/c; */
    public Object playbackState;
    /** Lc5/p; */
    public Object position;
    public long publication;
    public int publicationDepth;
    /** Ljava/util/List; */
    public Object deferredEffects;
    /** Ljava/lang/Object; */
    public Object loadingRequest;
    public boolean pageShownPending;
    /** Ljava/util/List; */
    public Object groups;
    public int groupIndex;
    public int pageIndex;
    /** Ljava/util/Set; */
    public Object pauseReasons;
    public long timeLeftMs;
    public long timerStartedAtMs;
    public boolean timerArmed;

    /** <init>(Ld5/c;Ld5/d;Le5/d;Lc5/o;Lt7/a;)V */
    public static void initialize(Object self, Object dataSource, Object observer, Object config, Object scheduler, Object timeProvider) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "dataSource";
        api.kotlin.jvm.internal.Intrinsics.g(dataSource, o0);
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = "scheduler";
        api.kotlin.jvm.internal.Intrinsics.g(scheduler, o0);
        o0 = "timeProvider";
        api.kotlin.jvm.internal.Intrinsics.g(timeProvider, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).dataSource = dataSource;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).observer = observer;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config = config;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).scheduler = scheduler;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeProvider = timeProvider;
        dataSource = api.c5.StoryPlaybackLiveData.$allocate();
        ((api.c5.StoryPlaybackLiveData) dataSource).$init();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self)._playback = dataSource;
        observer = api.android.os.Handler.$allocate();
        scheduler = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) observer).$init(scheduler);
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).mainHandler = observer;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playback = dataSource;
        dataSource = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) dataSource).$init();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self)._content = dataSource;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).content = dataSource;
        dataSource = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dataSource).$init();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).closeEvents = dataSource;
        dataSource = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dataSource).$init();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupChangeRequests = dataSource;
        dataSource = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$c.a;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState = dataSource;
        dataSource = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dataSource).$init();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).deferredEffects = dataSource;
        dataSource = api.f7.q.m();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups = dataSource;
        dataSource = api.f7.V.d();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons = dataSource;
        lA1 = ((api.e5.StoryViewerConfig) config).getPageDurationMs();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs = lA1;
        return;
    }

    /** m(Lt7/a;)V */
    public static void m(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer.y(arg1);
        return;
    }

    /** n(Lcom/adguard/mobile/multikit/common/ui/stories/a;J)V */
    public static void n(Object arg1, long arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).z(arg2);
        return;
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/stories/a;)Lcom/adguard/mobile/multikit/common/ui/stories/c; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).playbackState;
        return arg1;
    }

    /** p(Lcom/adguard/mobile/multikit/common/ui/stories/a;)J */
    public static long p(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).publication;
        return l0;
    }

    /** q(Lcom/adguard/mobile/multikit/common/ui/stories/a;)J */
    public static long q(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).timeLeftMs;
        return l0;
    }

    /** r(Lcom/adguard/mobile/multikit/common/ui/stories/a;)Z */
    public static int r(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).timerArmed;
        return iA0;
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/stories/a;)J */
    public static long s(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).timerGeneration;
        return l0;
    }

    /** t(Lcom/adguard/mobile/multikit/common/ui/stories/a;)V */
    public static void t(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).G();
        return;
    }

    /** u(Lcom/adguard/mobile/multikit/common/ui/stories/a;Ljava/lang/Object;Le5/e;)V */
    public static void u(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).H(arg2, arg3);
        return;
    }

    /** v(Lcom/adguard/mobile/multikit/common/ui/stories/a;J)V */
    public static void v(Object arg1, long arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).timeLeftMs = arg2;
        return;
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/stories/a;Z)V */
    public static void w(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) arg1).timerArmed = arg2;
        return;
    }

    /** y(Lt7/a;)V */
    public static void y(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "$effect";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerGeneration;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerGeneration = l0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).scheduler;
        ((api.c5.StoryPlaybackScheduler) o0).cancel();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerArmed = i0;
        return;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerArmed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).getRemainingMs();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).A();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs = l0;
                    return;
            }
        }
    }

    /** C(Lcom/adguard/mobile/multikit/common/ui/stories/c;)J */
    public static long C(Object self, Object newState) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        o0 = api.c5.StoryPosition.$allocate();
        i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
        i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex;
        o3 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
        i3 = ((api.java.util.List) o3).size();
        ((api.c5.StoryPosition) o0).$init(i1, i2, i3);
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).position = o0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState = newState;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).D();
        return l0;
    }

    /** D()J */
    public static long D(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publication;
                    l2 = 1L;
                    l0 = l0 + l2;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publication = l0;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth;
                    i2 = i2 + 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth = i2;
                case 1:
                    try {
                        o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self)._playback;
                        o3 = api.e5.StoryPlaybackSnapshot.$allocate();
                        o4 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).position;
                        o5 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                        ((api.e5.StoryPlaybackSnapshot) o3).$init(o4, o5);
                        ((api.androidx.lifecycle.MutableLiveData) o2).setValue(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth;
                    i2 = i2 + -1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth = i2;
                    if (i2 != 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self)._playback;
                    i2 = ((api.c5.StoryPlaybackLiveData) o2).isNotifying();
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).deferredEffects;
                    o2 = api.f7.q.Z0(o2);
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).deferredEffects;
                    ((api.java.util.List) o3).clear();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.t7.Functions$a.class);
                    ((api.t7.Functions$a) o3).invoke();
                    block = 5; continue;
                case 7:
                    return l0;
                case 8:
                    o0 = caughtError;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth;
                    i1 = i1 + -1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth = i1;
                    throw (Throwable) o0;
            }
        }
    }

    /** E(J)V */
    public static void E(Object self, long revision) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$b) o0).$init(self, revision);
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).x(o0);
        return;
    }

    /** F()J */
    public static long getRemainingMs(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerArmed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeProvider;
                    o2 = ((api.t7.Functions$a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) o2).longValue();
                    l4 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerStartedAtMs;
                    l2 = l2 - l4;
                    l0 = l0 - l2;
                    l2 = 0L;
                    l0 = api.z7.l.d(l0, l2);
                    block = 3; continue;
                case 2:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs;
                case 3:
                    return l0;
            }
        }
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageShownPending;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    o0 = api.f7.q.o0(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.e5.StoryGroupDescriptor.class);
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.e5.StoryGroupDescriptor) o0).a();
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex;
                    o0 = api.f7.q.o0(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.e5.StoryPageDescriptor.class);
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o0 = ((api.e5.StoryPageDescriptor) o0).b();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageShownPending = i1;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).observer;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex;
                    ((api.d5.StoryViewerObserver) o1).a(i2, i3, o0);
                case 10:
                    return;
            }
        }
    }

    /** H(Ljava/lang/Object;Le5/e;)V */
    public static void H(Object self, Object request, Object content) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest;
                    if (o0 != request) { block = 15; continue; }
                case 1:
                    request = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(request, o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    iA1 = 0;
                    request = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest = request;
                    request = ((api.e5.StoryViewerContent) content).a();
                    iA1 = ((api.java.util.List) request).isEmpty();
                    if (iA1 != 0) { block = 14; continue; }
                case 4:
                    request = ((api.e5.StoryViewerContent) content).a();
                    i0 = (request instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.java.util.Collection) request).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    request = ((api.java.lang.Iterable) request).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) request).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) request).next();
                    o0 = bridge.Runtime.cast(o0, api.e5.StoryGroupDescriptor.class);
                    o0 = ((api.e5.StoryGroupDescriptor) o0).a();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 8; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    request = ((api.e5.StoryViewerContent) content).a();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups = request;
                    iA1 = ((api.e5.StoryViewerContent) content).b();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                    iA1 = api.z7.l.j(iA1, i1, i0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex = iA1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex = i1;
                    request = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
                    l0 = ((api.e5.StoryViewerConfig) request).getPageDurationMs();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs = l0;
                    request = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).C(request);
                    request = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(request, o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    request = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self)._content;
                    ((api.androidx.lifecycle.MutableLiveData) request).setValue(content);
                case 13:
                    return;
                case 14:
                    request = api.d5.StoryViewerCloseReason.EmptyContent;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).i(request);
                case 15:
                    return;
            }
        }
    }

    /** I(Ld5/a;)V */
    public static void I(Object self, Object direction) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).B();
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$e.a;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(o0);
        o2 = api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$e) o2).$init(self, l0, direction);
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).x(o2);
        return;
    }

    /** J(Lcom/adguard/mobile/multikit/common/ui/stories/c;)J */
    public static long J(Object self, Object newState) throws Throwable {
        long l0 = 0L;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState = newState;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).D();
        return l0;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).A();
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
        l0 = ((api.e5.StoryViewerConfig) o0).getPageDurationMs();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs = l0;
        i0 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageShownPending = i0;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).C(o0);
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).E(l0);
        return;
    }

    /** a()Landroidx/lifecycle/LiveData; */
    public static Object getPlayback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playback;
        return o0;
    }

    /** b()Lg5/l; */
    public static Object getGroupChangeRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupChangeRequests;
        return o0;
    }

    /** c()J */
    public static long getPageDurationMs(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
        l0 = ((api.e5.StoryViewerConfig) o0).getPageDurationMs();
        return l0;
    }

    /** d()Lg5/l; */
    public static Object getCloseEvents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).closeEvents;
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerArmed;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
                    l0 = ((api.e5.StoryViewerConfig) o0).getPageDurationMs();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs = l0;
                case 6:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.c5.StoryPauseReason.PagerDrag;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).j(o0);
                    block = 10; continue;
                case 8:
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).E(l0);
                case 10:
                    return;
            }
        }
    }

    /** f()F */
    public static float getPageProgress(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
                    l0 = ((api.e5.StoryViewerConfig) o0).getPageDurationMs();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).getRemainingMs();
                    i0 = Float.floatToRawIntBits((float) l2);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
                    l2 = ((api.e5.StoryViewerConfig) o2).getPageDurationMs();
                    i2 = Float.floatToRawIntBits((float) l2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    i2 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                case 2:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** g()Landroidx/lifecycle/LiveData; */
    public static Object getContent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).content;
        return o0;
    }

    /** h(Landroid/os/Bundle;)V */
    public static void h(Object self, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest;
                    if (o0 != null) { block = 11; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest = o0;
                case 5:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).dataSource;
                        o2 = api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$c.$allocate();
                        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$c) o2).$init(self, o0);
                        ((api.d5.StoryViewerDataSource) o1).a(arguments, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arguments = caughtError;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest;
                    if (o1 != o0) { block = 10; continue; }
                case 8:
                    iA1 = 0;
                    arguments = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest = arguments;
                    arguments = api.d5.StoryViewerCloseReason.EmptyContent;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).i(arguments);
                case 9:
                    return;
                case 10:
                    throw (Throwable) arguments;
                case 11:
                    return;
            }
        }
    }

    /** i(Ld5/b;)V */
    public static void i(Object self, Object reason) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reason";
                    api.kotlin.jvm.internal.Intrinsics.g(reason, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).loadingRequest = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageShownPending = i0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).B();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).A();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).getCloseEvents();
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(reason);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).observer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.d5.StoryViewerObserver) o0).b(reason);
                case 4:
                    return;
            }
        }
    }

    /** j(Lc5/l;)V */
    public static void j(Object self, Object reason) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reason";
                    api.kotlin.jvm.internal.Intrinsics.g(reason, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    i0 = ((api.java.util.Set) o0).contains(reason);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    reason = api.f7.V.k(o0, reason);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons = reason;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    i0 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    iA1 = ((api.java.util.Collection) reason).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    reason = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d.$allocate();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d) reason).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(reason);
                    block = 8; continue;
                case 7:
                    reason = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(reason);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).E(l0);
                case 8:
                    return;
            }
        }
    }

    /** k(Ld5/a;)Z */
    public static int k(Object self, Object direction) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "direction";
                    api.kotlin.jvm.internal.Intrinsics.g(direction, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$c.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 15; continue; }
                case 1:
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    o0 = api.d5.StoryGroupChangeDirection.Next;
                    i1 = 1;
                    if (direction != o0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    iA1 = iA1 + i1;
                    block = 6; continue;
                case 5:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    iA1 = iA1 - i1;
                case 6:
                    if (iA1 < 0) { block = 15; continue; }
                case 7:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i0 = ((api.java.util.List) o0).size();
                    if (iA1 >= i0) { block = 15; continue; }
                case 8:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).A();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex = iA1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex = i2;
                    direction = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).config;
                    l2 = ((api.e5.StoryViewerConfig) direction).getPageDurationMs();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeLeftMs = l2;
                    direction = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    o0 = api.c5.StoryPauseReason.PagerDrag;
                    direction = api.f7.V.k(direction, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons = direction;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageShownPending = i1;
                    iA1 = ((api.java.util.Set) direction).isEmpty();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    direction = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    block = 11; continue;
                case 10:
                    direction = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d.$allocate();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d) direction).$init(o0);
                case 11:
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).C(direction);
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(direction, o0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).E(l2);
                    block = 14; continue;
                case 13:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$d) o0).$init(self, l2, direction);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).x(o0);
                case 14:
                    return i1;
                case 15:
                    return i2;
            }
        }
    }

    /** l(Lc5/l;)V */
    public static void l(Object self, Object reason) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reason";
                    api.kotlin.jvm.internal.Intrinsics.g(reason, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    i0 = ((api.java.util.Set) o0).contains(reason);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    reason = api.f7.V.m(o0, reason);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons = reason;
                    reason = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(reason, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(reason, o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).B();
                    reason = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d.$allocate();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d) reason).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(reason);
                    block = 9; continue;
                case 7:
                    iA1 = (reason instanceof api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    reason = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d.$allocate();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d) reason).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(reason);
                case 9:
                    return;
            }
        }
    }

    /** next()V */
    public static void next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    o0 = api.f7.q.o0(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.e5.StoryGroupDescriptor.class);
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.e5.StoryGroupDescriptor) o0).a();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex;
                    i0 = i0 + 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex = i0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).K();
                    block = 10; continue;
                case 7:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + -1;
                    if (i0 >= i1) { block = 9; continue; }
                case 8:
                    o0 = api.d5.StoryGroupChangeDirection.Next;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).I(o0);
                    block = 10; continue;
                case 9:
                    o0 = api.d5.StoryViewerCloseReason.ContentExhausted;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).i(o0);
                case 10:
                    return;
                case 11:
                    o0 = api.d5.StoryViewerCloseReason.EmptyContent;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).i(o0);
                    return;
            }
        }
    }

    /** previous()V */
    public static void previous(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex;
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageIndex = i0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).K();
                    block = 7; continue;
                case 4:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groupIndex;
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    o0 = api.d5.StoryGroupChangeDirection.Previous;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).I(o0);
                    block = 7; continue;
                case 6:
                    o0 = api.d5.StoryViewerCloseReason.ContentExhausted;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).i(o0);
                case 7:
                    return;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).playbackState;
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).groups;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pageShownPending = i0;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    block = 6; continue;
                case 5:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d.$allocate();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).pauseReasons;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$d) o0).$init(o1);
                case 6:
                    l1 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).J(o0);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryPlaybackState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).E(l1);
                case 8:
                    return;
            }
        }
    }

    /** x(Lt7/a;)V */
    public static void x(Object self, Object effect) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).publicationDepth;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).deferredEffects;
                    ((api.java.util.Collection) o0).add(effect);
                    block = 5; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self)._playback;
                    i0 = ((api.c5.StoryPlaybackLiveData) o0).isNotifying();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).mainHandler;
                    o1 = api.c5.a.$allocate();
                    ((api.c5.a) o1).$init(effect);
                    ((api.android.os.Handler) o0).post(o1);
                    block = 5; continue;
                case 4:
                    ((api.t7.Functions$a) effect).invoke();
                case 5:
                    return;
            }
        }
    }

    /** z(J)V */
    public static void z(Object self, long delayMs) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l0 = 0L, l3 = 0L;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).A();
        i0 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerArmed = i0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timeProvider;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerStartedAtMs = l0;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).timerGeneration;
        o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer) self).scheduler;
        l3 = 1L;
        delayMs = api.z7.l.d(delayMs, l3);
        o3 = api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.DefaultStoriesPlayer$a) o3).$init(l0, self);
        ((api.c5.StoryPlaybackScheduler) o2).a(delayMs, o3);
        return;
    }
}
