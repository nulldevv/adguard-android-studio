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
import p139N8.Strings2;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.m, reason: use source file name */
/* JADX INFO: compiled from: SessionCaptureStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001!BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010\"J+\u0010(\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00150\u0013H\u0016¢\u0006\u0004\b(\u0010)J3\u0010.\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010*2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00150\nH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m34209d2 = {"Lio/sentry/android/replay/capture/m;", "Lio/sentry/android/replay/capture/a;", "Lio/sentry/q2;", "options", "Lio/sentry/O;", "hub", "Lio/sentry/transport/p;", "dateProvider", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V", "", "taskName", "Lkotlin/Function1;", "Lio/sentry/android/replay/capture/h$c;", "Le7/E;", "onSegmentCreated", "J", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "recorderConfig", "", "segmentId", "replayId", "Lio/sentry/r2$b;", "replayType", "h", "(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V", "a", "()V", "stop", "", "isTerminating", "Ljava/util/Date;", "onSegmentSent", "n", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "store", "o", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V", "g", "(Lio/sentry/android/replay/s;)V", "Lio/sentry/android/replay/capture/h;", "j", "()Lio/sentry/android/replay/capture/h;", "u", "Lio/sentry/q2;", "v", "Lio/sentry/O;", "w", "Lio/sentry/transport/p;", "x", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SessionCaptureStrategy extends BaseCaptureStrategy {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$b */
    /* JADX INFO: compiled from: SessionCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Le7/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31305a(CaptureStrategy.c segment) {
            Intrinsics3.m34267g(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) segment;
                CaptureStrategy.c.Created.m31291b(created, SessionCaptureStrategy.this.hub, null, 2, null);
                SessionCaptureStrategy sessionCaptureStrategy = SessionCaptureStrategy.this;
                sessionCaptureStrategy.mo31237l(sessionCaptureStrategy.mo31238m() + 1);
                SessionCaptureStrategy.this.mo31236k(created.getReplay().m32353g0());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m31305a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$c */
    /* JADX INFO: compiled from: SessionCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Le7/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31306a(CaptureStrategy.c segment) {
            Intrinsics3.m34267g(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created.m31291b((CaptureStrategy.c.Created) segment, SessionCaptureStrategy.this.hub, null, 2, null);
                SessionCaptureStrategy sessionCaptureStrategy = SessionCaptureStrategy.this;
                sessionCaptureStrategy.mo31237l(sessionCaptureStrategy.mo31238m() + 1);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m31306a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$d */
    /* JADX INFO: compiled from: SessionCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Le7/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<CaptureStrategy.c, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ File f34937i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file) {
            super(1);
            this.f34937i = file;
        }

        /* JADX INFO: renamed from: a */
        public final void m31307a(CaptureStrategy.c segment) {
            Intrinsics3.m34267g(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created.m31291b((CaptureStrategy.c.Created) segment, SessionCaptureStrategy.this.hub, null, 2, null);
            }
            FileUtils.m32714a(this.f34937i);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m31307a(cVar);
            return Unit.f31232a;
        }
    }

    public /* synthetic */ SessionCaptureStrategy(SentryOptions sentryOptions, IHub iHub, ICurrentDateProvider iCurrentDateProvider, ScheduledExecutorService scheduledExecutorService, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sentryOptions, iHub, iCurrentDateProvider, (i10 & 8) != 0 ? null : scheduledExecutorService, (i10 & 16) != 0 ? null : function2);
    }

    /* JADX INFO: renamed from: J */
    private final void m31300J(String taskName, final Function1<? super CaptureStrategy.c, Unit> onSegmentCreated) {
        long jMo30862a = this.dateProvider.mo30862a();
        final Date dateM31247y = m31247y();
        if (dateM31247y == null) {
            return;
        }
        final int iMo31238m = mo31238m();
        final long time = jMo30862a - dateM31247y.getTime();
        final SentryId sentryIdMo31235i = mo31235i();
        final int recordingHeight = m31242t().getRecordingHeight();
        final int recordingWidth = m31242t().getRecordingWidth();
        Executors5.m31424h(m31243u(), this.options, "SessionCaptureStrategy." + taskName, new Runnable() { // from class: io.sentry.android.replay.capture.i
            @Override // java.lang.Runnable
            public final void run() {
                SessionCaptureStrategy.m31301K(this.f34916e, time, dateM31247y, sentryIdMo31235i, iMo31238m, recordingHeight, recordingWidth, onSegmentCreated);
            }
        });
    }

    /* JADX INFO: renamed from: K */
    public static final void m31301K(SessionCaptureStrategy this$0, long j10, Date currentSegmentTimestamp, SentryId replayId, int i10, int i11, int i12, Function1 onSegmentCreated) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(currentSegmentTimestamp, "$currentSegmentTimestamp");
        Intrinsics3.m34267g(replayId, "$replayId");
        Intrinsics3.m34267g(onSegmentCreated, "$onSegmentCreated");
        onSegmentCreated.invoke(BaseCaptureStrategy.m31224p(this$0, j10, currentSegmentTimestamp, replayId, i10, i11, i12, null, null, 0, null, null, null, 4032, null));
    }

    /* JADX INFO: renamed from: L */
    public static final void m31302L(SessionCaptureStrategy this$0, Function2 store, long j10, int i10, int i11) {
        SessionCaptureStrategy sessionCaptureStrategy;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(store, "$store");
        ReplayCache3 cache = this$0.getCache();
        if (cache != null) {
            store.mo40893invoke(cache, Long.valueOf(j10));
        }
        Date dateM31247y = this$0.m31247y();
        if (dateM31247y == null) {
            this$0.options.getLogger().mo30037c(SentryLevel.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
            return;
        }
        if (this$0.getIsTerminating().get()) {
            this$0.options.getLogger().mo30037c(SentryLevel.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
            return;
        }
        long jMo30862a = this$0.dateProvider.mo30862a();
        if (jMo30862a - dateM31247y.getTime() >= this$0.options.getExperimental().m32916a().m32524k()) {
            CaptureStrategy.c cVarM31224p = BaseCaptureStrategy.m31224p(this$0, this$0.options.getExperimental().m32916a().m32524k(), dateM31247y, this$0.mo31235i(), this$0.mo31238m(), i10, i11, null, null, 0, null, null, null, 4032, null);
            if (cVarM31224p instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) cVarM31224p;
                sessionCaptureStrategy = this$0;
                CaptureStrategy.c.Created.m31291b(created, sessionCaptureStrategy.hub, null, 2, null);
                sessionCaptureStrategy.mo31237l(this$0.mo31238m() + 1);
                sessionCaptureStrategy.mo31236k(created.getReplay().m32353g0());
            } else {
                sessionCaptureStrategy = this$0;
            }
        } else {
            sessionCaptureStrategy = this$0;
        }
        if (jMo30862a - this$0.getReplayStartTimestamp().get() >= sessionCaptureStrategy.options.getExperimental().m32916a().m32522i()) {
            sessionCaptureStrategy.options.getReplayController().stop();
            sessionCaptureStrategy.options.getLogger().mo30037c(SentryLevel.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: M */
    public static final void m31303M(SessionCaptureStrategy this$0, IScope it) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(it, "it");
        it.mo30389d(this$0.mo31235i());
        String strMo30407v = it.mo30407v();
        this$0.m31228D(strMo30407v != null ? Strings2.m9027T0(strMo30407v, CoreConstants.DOT, null, 2, null) : null);
    }

    /* JADX INFO: renamed from: N */
    public static final void m31304N(IScope it) {
        Intrinsics3.m34267g(it, "it");
        it.mo30389d(SentryId.f35597i);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: a */
    public void mo31229a() {
        m31300J("pause", new c());
        super.mo31229a();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: g */
    public void mo31233g(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        m31300J("onConfigurationChanged", new b());
        super.mo31233g(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: h */
    public void mo31234h(ScreenshotRecorderConfig recorderConfig, int segmentId, SentryId replayId, SentryReplayEvent.b replayType) {
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        Intrinsics3.m34267g(replayId, "replayId");
        super.mo31234h(recorderConfig, segmentId, replayId, replayType);
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.j
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    SessionCaptureStrategy.m31303M(this.f34924a, iScope);
                }
            });
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: n */
    public void mo31276n(boolean isTerminating, Function1<? super Date, Unit> onSegmentSent) {
        Intrinsics3.m34267g(onSegmentSent, "onSegmentSent");
        this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        getIsTerminating().set(isTerminating);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: o */
    public void mo31277o(Bitmap bitmap, final Function2<? super ReplayCache3, ? super Long, Unit> store) {
        Intrinsics3.m34267g(store, "store");
        final long jMo30862a = this.dateProvider.mo30862a();
        final int recordingHeight = m31242t().getRecordingHeight();
        final int recordingWidth = m31242t().getRecordingWidth();
        Executors5.m31424h(m31243u(), this.options, "SessionCaptureStrategy.add_frame", new Runnable() { // from class: io.sentry.android.replay.capture.l
            @Override // java.lang.Runnable
            public final void run() {
                SessionCaptureStrategy.m31302L(this.f34925e, store, jMo30862a, recordingHeight, recordingWidth);
            }
        });
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache3 cache = getCache();
        m31300J("stop", new d(cache != null ? cache.m31329p0() : null));
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.k
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    SessionCaptureStrategy.m31304N(iScope);
                }
            });
        }
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCaptureStrategy(SentryOptions options, IHub iHub, ICurrentDateProvider dateProvider, ScheduledExecutorService scheduledExecutorService, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        super(options, iHub, dateProvider, scheduledExecutorService, function2);
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(dateProvider, "dateProvider");
        this.options = options;
        this.hub = iHub;
        this.dateProvider = dateProvider;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: j */
    public CaptureStrategy mo31275j() {
        return this;
    }
}
