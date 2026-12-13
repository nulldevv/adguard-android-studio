package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import ch.qos.logback.core.CoreConstants;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache3;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.Executors5;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.FileUtils;
import java.io.File;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import p197V7.Strings2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.m, reason: use source file name */
/* JADX INFO: compiled from: SessionCaptureStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001!BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010\"J+\u0010(\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00150\u0013H\u0016¢\u0006\u0004\b(\u0010)J3\u0010.\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010*2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00150\nH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m19802d2 = {"Lio/sentry/android/replay/capture/m;", "Lio/sentry/android/replay/capture/a;", "Lio/sentry/q2;", "options", "Lio/sentry/O;", "hub", "Lio/sentry/transport/p;", "dateProvider", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V", "", "taskName", "Lkotlin/Function1;", "Lio/sentry/android/replay/capture/h$c;", "Lm6/E;", "onSegmentCreated", "J", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "recorderConfig", "", "segmentId", "replayId", "Lio/sentry/r2$b;", "replayType", "h", "(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V", "a", "()V", "stop", "", "isTerminating", "Ljava/util/Date;", "onSegmentSent", "n", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "store", "o", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V", "g", "(Lio/sentry/android/replay/s;)V", "Lio/sentry/android/replay/capture/h;", "j", "()Lio/sentry/android/replay/capture/h;", "u", "Lio/sentry/q2;", "v", "Lio/sentry/O;", "w", "Lio/sentry/transport/p;", "x", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class SessionCaptureStrategy extends BaseCaptureStrategy {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$b */
    /* JADX INFO: compiled from: SessionCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Lm6/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17125a(CaptureStrategy.c segment) {
            Intrinsics.m19859f(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) segment;
                CaptureStrategy.c.Created.m17111b(created, SessionCaptureStrategy.this.hub, null, 2, null);
                SessionCaptureStrategy sessionCaptureStrategy = SessionCaptureStrategy.this;
                sessionCaptureStrategy.mo17058l(sessionCaptureStrategy.mo17059m() + 1);
                SessionCaptureStrategy.this.mo17057k(created.getReplay().m18173g0());
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m17125a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$c */
    /* JADX INFO: compiled from: SessionCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Lm6/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17126a(CaptureStrategy.c segment) {
            Intrinsics.m19859f(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created.m17111b((CaptureStrategy.c.Created) segment, SessionCaptureStrategy.this.hub, null, 2, null);
                SessionCaptureStrategy sessionCaptureStrategy = SessionCaptureStrategy.this;
                sessionCaptureStrategy.mo17058l(sessionCaptureStrategy.mo17059m() + 1);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m17126a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$d */
    /* JADX INFO: compiled from: SessionCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Lm6/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<CaptureStrategy.c, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ File f15085i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file) {
            super(1);
            this.f15085i = file;
        }

        /* JADX INFO: renamed from: a */
        public final void m17127a(CaptureStrategy.c segment) {
            Intrinsics.m19859f(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created.m17111b((CaptureStrategy.c.Created) segment, SessionCaptureStrategy.this.hub, null, 2, null);
            }
            FileUtils.m18534a(this.f15085i);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m17127a(cVar);
            return Unit.f18551a;
        }
    }

    public /* synthetic */ SessionCaptureStrategy(SentryOptions sentryOptions, IHub iHub, ICurrentDateProvider iCurrentDateProvider, ScheduledExecutorService scheduledExecutorService, Function2 function2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(sentryOptions, iHub, iCurrentDateProvider, (i9 & 8) != 0 ? null : scheduledExecutorService, (i9 & 16) != 0 ? null : function2);
    }

    /* JADX INFO: renamed from: J */
    private final void m17120J(String taskName, final Function1<? super CaptureStrategy.c, Unit> onSegmentCreated) {
        long jMo16682a = this.dateProvider.mo16682a();
        final Date dateM17068y = m17068y();
        if (dateM17068y == null) {
            return;
        }
        final int iMo17059m = mo17059m();
        final long time = jMo16682a - dateM17068y.getTime();
        final SentryId sentryIdMo17056i = mo17056i();
        final int recordingHeight = m17063t().getRecordingHeight();
        final int recordingWidth = m17063t().getRecordingWidth();
        Executors5.m17244h(m17064u(), this.options, "SessionCaptureStrategy." + taskName, new Runnable() { // from class: io.sentry.android.replay.capture.i
            @Override // java.lang.Runnable
            public final void run() {
                SessionCaptureStrategy.m17121K(this.f15064e, time, dateM17068y, sentryIdMo17056i, iMo17059m, recordingHeight, recordingWidth, onSegmentCreated);
            }
        });
    }

    /* JADX INFO: renamed from: K */
    public static final void m17121K(SessionCaptureStrategy this$0, long j9, Date currentSegmentTimestamp, SentryId replayId, int i9, int i10, int i11, Function1 onSegmentCreated) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(currentSegmentTimestamp, "$currentSegmentTimestamp");
        Intrinsics.m19859f(replayId, "$replayId");
        Intrinsics.m19859f(onSegmentCreated, "$onSegmentCreated");
        onSegmentCreated.invoke(BaseCaptureStrategy.m17045p(this$0, j9, currentSegmentTimestamp, replayId, i9, i10, i11, null, null, 0, null, null, null, 4032, null));
    }

    /* JADX INFO: renamed from: L */
    public static final void m17122L(SessionCaptureStrategy this$0, Function2 store, long j9, int i9, int i10) {
        SessionCaptureStrategy sessionCaptureStrategy;
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(store, "$store");
        ReplayCache3 cache = this$0.getCache();
        if (cache != null) {
            store.mo26418invoke(cache, Long.valueOf(j9));
        }
        Date dateM17068y = this$0.m17068y();
        if (dateM17068y == null) {
            this$0.options.getLogger().mo15857c(SentryLevel.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
            return;
        }
        if (this$0.getIsTerminating().get()) {
            this$0.options.getLogger().mo15857c(SentryLevel.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
            return;
        }
        long jMo16682a = this$0.dateProvider.mo16682a();
        if (jMo16682a - dateM17068y.getTime() >= this$0.options.getExperimental().m18736a().m18344k()) {
            CaptureStrategy.c cVarM17045p = BaseCaptureStrategy.m17045p(this$0, this$0.options.getExperimental().m18736a().m18344k(), dateM17068y, this$0.mo17056i(), this$0.mo17059m(), i9, i10, null, null, 0, null, null, null, 4032, null);
            if (cVarM17045p instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) cVarM17045p;
                sessionCaptureStrategy = this$0;
                CaptureStrategy.c.Created.m17111b(created, sessionCaptureStrategy.hub, null, 2, null);
                sessionCaptureStrategy.mo17058l(this$0.mo17059m() + 1);
                sessionCaptureStrategy.mo17057k(created.getReplay().m18173g0());
            } else {
                sessionCaptureStrategy = this$0;
            }
        } else {
            sessionCaptureStrategy = this$0;
        }
        if (jMo16682a - this$0.getReplayStartTimestamp().get() >= sessionCaptureStrategy.options.getExperimental().m18736a().m18342i()) {
            sessionCaptureStrategy.options.getReplayController().stop();
            sessionCaptureStrategy.options.getLogger().mo15857c(SentryLevel.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: M */
    public static final void m17123M(SessionCaptureStrategy this$0, IScope it) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(it, "it");
        it.mo16209d(this$0.mo17056i());
        String strMo16227v = it.mo16227v();
        this$0.m17049D(strMo16227v != null ? Strings2.m7173T0(strMo16227v, CoreConstants.DOT, null, 2, null) : null);
    }

    /* JADX INFO: renamed from: N */
    public static final void m17124N(IScope it) {
        Intrinsics.m19859f(it, "it");
        it.mo16209d(SentryId.f15745i);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: a */
    public void mo17050a() {
        m17120J("pause", new c());
        super.mo17050a();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: g */
    public void mo17054g(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        m17120J("onConfigurationChanged", new b());
        super.mo17054g(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: h */
    public void mo17055h(ScreenshotRecorderConfig recorderConfig, int segmentId, SentryId replayId, SentryReplayEvent.b replayType) {
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        Intrinsics.m19859f(replayId, "replayId");
        super.mo17055h(recorderConfig, segmentId, replayId, replayType);
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.j
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    SessionCaptureStrategy.m17123M(this.f15072a, iScope);
                }
            });
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: n */
    public void mo17096n(boolean isTerminating, Function1<? super Date, Unit> onSegmentSent) {
        Intrinsics.m19859f(onSegmentSent, "onSegmentSent");
        this.options.getLogger().mo15857c(SentryLevel.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        getIsTerminating().set(isTerminating);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: o */
    public void mo17097o(Bitmap bitmap, final Function2<? super ReplayCache3, ? super Long, Unit> store) {
        Intrinsics.m19859f(store, "store");
        final long jMo16682a = this.dateProvider.mo16682a();
        final int recordingHeight = m17063t().getRecordingHeight();
        final int recordingWidth = m17063t().getRecordingWidth();
        Executors5.m17244h(m17064u(), this.options, "SessionCaptureStrategy.add_frame", new Runnable() { // from class: io.sentry.android.replay.capture.l
            @Override // java.lang.Runnable
            public final void run() {
                SessionCaptureStrategy.m17122L(this.f15073e, store, jMo16682a, recordingHeight, recordingWidth);
            }
        });
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache3 cache = getCache();
        m17120J("stop", new d(cache != null ? cache.m17149o0() : null));
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.k
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    SessionCaptureStrategy.m17124N(iScope);
                }
            });
        }
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCaptureStrategy(SentryOptions options, IHub iHub, ICurrentDateProvider dateProvider, ScheduledExecutorService scheduledExecutorService, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        super(options, iHub, dateProvider, scheduledExecutorService, function2);
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(dateProvider, "dateProvider");
        this.options = options;
        this.hub = iHub;
        this.dateProvider = dateProvider;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: j */
    public CaptureStrategy mo17095j() {
        return this;
    }
}
