package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import io.sentry.DateUtils;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache3;
import io.sentry.android.replay.ReplayFrame;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.Executors5;
import io.sentry.android.replay.util.Sampling;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.FileUtils;
import io.sentry.util.Random3;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.MutableCollections;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.f, reason: use source file name */
/* JADX INFO: compiled from: BufferCaptureStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 J2\u00020\u0001:\u0001\u0014BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J+\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\"\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00130\fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00132\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020302H\u0002¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u0013*\b\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u00020 H\u0002¢\u0006\u0004\b7\u00108J+\u0010=\u001a\u00020\u00132\u0006\u0010:\u001a\u0002092\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00130\u0019H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, m19802d2 = {"Lio/sentry/android/replay/capture/f;", "Lio/sentry/android/replay/capture/a;", "Lio/sentry/q2;", "options", "Lio/sentry/O;", "hub", "Lio/sentry/transport/p;", "dateProvider", "Lio/sentry/util/s;", "random", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Lio/sentry/util/s;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V", "Lm6/E;", "a", "()V", "stop", "", "isTerminating", "Lkotlin/Function1;", "Ljava/util/Date;", "onSegmentSent", "n", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "store", "o", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V", "recorderConfig", "g", "(Lio/sentry/android/replay/s;)V", "Lio/sentry/android/replay/capture/h;", "j", "()Lio/sentry/android/replay/capture/h;", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "Q", "(Ljava/io/File;)V", "", "Lio/sentry/android/replay/capture/h$c$a;", "M", "(Ljava/util/List;)V", "bufferLimit", "S", "(Ljava/util/List;J)V", "", "taskName", "Lio/sentry/android/replay/capture/h$c;", "onSegmentCreated", "O", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "u", "Lio/sentry/q2;", "v", "Lio/sentry/O;", "w", "Lio/sentry/transport/p;", "x", "Lio/sentry/util/s;", "y", "Ljava/util/List;", "bufferedSegments", "z", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class BufferCaptureStrategy extends BaseCaptureStrategy {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Random3 random;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final List<CaptureStrategy.c.Created> bufferedSegments;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$b */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Lm6/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<CaptureStrategy.c, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Date, Unit> f15049i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Date, Unit> function1) {
            super(1);
            this.f15049i = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m17098a(CaptureStrategy.c segment) throws InterruptedException {
            Intrinsics.m19859f(segment, "segment");
            BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
            bufferCaptureStrategy.m17091M(bufferCaptureStrategy.bufferedSegments);
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) segment;
                CaptureStrategy.c.Created.m17111b(created, BufferCaptureStrategy.this.hub, null, 2, null);
                Function1<Date, Unit> function1 = this.f15049i;
                Date dateM18173g0 = created.getReplay().m18173g0();
                Intrinsics.m19858e(dateM18173g0, "segment.replay.timestamp");
                function1.invoke(dateM18173g0);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) throws InterruptedException {
            m17098a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$c */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Lm6/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17099a(CaptureStrategy.c segment) {
            Intrinsics.m19859f(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                BufferCaptureStrategy.this.bufferedSegments.add(segment);
                BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                bufferCaptureStrategy.mo17058l(bufferCaptureStrategy.mo17059m() + 1);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m17099a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$d */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Lm6/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17100a(CaptureStrategy.c segment) {
            Intrinsics.m19859f(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                BufferCaptureStrategy.this.bufferedSegments.add(segment);
                BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                bufferCaptureStrategy.mo17058l(bufferCaptureStrategy.mo17059m() + 1);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m17100a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$e */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c$a;", "it", "", "a", "(Lio/sentry/android/replay/capture/h$c$a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class e extends Lambda implements Function1<CaptureStrategy.c.Created, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f15052e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BufferCaptureStrategy f15053i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f15054j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j9, BufferCaptureStrategy bufferCaptureStrategy, Ref ref) {
            super(1);
            this.f15052e = j9;
            this.f15053i = bufferCaptureStrategy;
            this.f15054j = ref;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CaptureStrategy.c.Created it) {
            Intrinsics.m19859f(it, "it");
            if (it.getReplay().m18173g0().getTime() >= this.f15052e) {
                return Boolean.FALSE;
            }
            BufferCaptureStrategy bufferCaptureStrategy = this.f15053i;
            bufferCaptureStrategy.mo17058l(bufferCaptureStrategy.mo17059m() - 1);
            this.f15053i.m17093Q(it.getReplay().m18174h0());
            this.f15054j.f16743e = true;
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ BufferCaptureStrategy(SentryOptions sentryOptions, IHub iHub, ICurrentDateProvider iCurrentDateProvider, Random3 random3, ScheduledExecutorService scheduledExecutorService, Function2 function2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(sentryOptions, iHub, iCurrentDateProvider, random3, (i9 & 16) != 0 ? null : scheduledExecutorService, (i9 & 32) != 0 ? null : function2);
    }

    /* JADX INFO: renamed from: N */
    public static final void m17087N(BufferCaptureStrategy this$0, IScope it) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(it, "it");
        it.mo16209d(this$0.mo17056i());
    }

    /* JADX INFO: renamed from: P */
    public static final void m17088P(BufferCaptureStrategy this$0, long j9, Date currentSegmentTimestamp, SentryId replayId, int i9, int i10, int i11, Function1 onSegmentCreated) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(currentSegmentTimestamp, "$currentSegmentTimestamp");
        Intrinsics.m19859f(replayId, "$replayId");
        Intrinsics.m19859f(onSegmentCreated, "$onSegmentCreated");
        onSegmentCreated.invoke(BaseCaptureStrategy.m17045p(this$0, j9, currentSegmentTimestamp, replayId, i9, i10, i11, null, null, 0, null, null, null, 4032, null));
    }

    /* JADX INFO: renamed from: R */
    public static final void m17089R(BufferCaptureStrategy this$0, Function2 store, long j9) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(store, "$store");
        ReplayCache3 cache = this$0.getCache();
        if (cache != null) {
            store.mo26418invoke(cache, Long.valueOf(j9));
        }
        long jMo16682a = this$0.dateProvider.mo16682a() - this$0.options.getExperimental().m18736a().m18336c();
        ReplayCache3 cache2 = this$0.getCache();
        this$0.m17049D(cache2 != null ? cache2.m17151v0(jMo16682a) : null);
        this$0.m17094S(this$0.bufferedSegments, jMo16682a);
    }

    /* JADX INFO: renamed from: T */
    public static final void m17090T(File file) {
        FileUtils.m18534a(file);
    }

    /* JADX INFO: renamed from: M */
    public final void m17091M(List<CaptureStrategy.c.Created> list) throws InterruptedException {
        CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) MutableCollections.m22349K(list);
        while (created != null) {
            CaptureStrategy.c.Created.m17111b(created, this.hub, null, 2, null);
            created = (CaptureStrategy.c.Created) MutableCollections.m22349K(list);
            Thread.sleep(100L);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m17092O(String taskName, final Function1<? super CaptureStrategy.c, Unit> onSegmentCreated) {
        Date dateM17632d;
        List<ReplayFrame> listM17146W;
        long jM18336c = this.options.getExperimental().m18736a().m18336c();
        long jMo16682a = this.dateProvider.mo16682a();
        ReplayCache3 cache = getCache();
        if (cache == null || (listM17146W = cache.m17146W()) == null || !(!listM17146W.isEmpty())) {
            dateM17632d = DateUtils.m17632d(jMo16682a - jM18336c);
        } else {
            ReplayCache3 cache2 = getCache();
            Intrinsics.m19856c(cache2);
            dateM17632d = DateUtils.m17632d(((ReplayFrame) _Collections.m21923m0(cache2.m17146W())).getTimestamp());
        }
        final Date date = dateM17632d;
        Intrinsics.m19858e(date, "if (cache?.frames?.isNot…ReplayDuration)\n        }");
        final int iMo17059m = mo17059m();
        final long time = jMo16682a - date.getTime();
        final SentryId sentryIdMo17056i = mo17056i();
        final int recordingHeight = m17063t().getRecordingHeight();
        final int recordingWidth = m17063t().getRecordingWidth();
        Executors5.m17244h(m17064u(), this.options, "BufferCaptureStrategy." + taskName, new Runnable() { // from class: io.sentry.android.replay.capture.b
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.m17088P(this.f15029e, time, date, sentryIdMo17056i, iMo17059m, recordingHeight, recordingWidth, onSegmentCreated);
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    public final void m17093Q(File file) {
        if (file == null) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.options.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.options.getLogger().mo15855a(SentryLevel.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m17094S(List<CaptureStrategy.c.Created> list, long j9) {
        Ref ref = new Ref();
        MutableCollections.m22347I(list, new e(j9, this, ref));
        if (ref.f16743e) {
            int i9 = 0;
            for (Object obj : list) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                ((CaptureStrategy.c.Created) obj).m17114d(i9);
                i9 = i10;
            }
        }
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: a */
    public void mo17050a() {
        m17092O("pause", new d());
        super.mo17050a();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: f */
    public void mo17053f(MotionEvent event) {
        Intrinsics.m19859f(event, "event");
        super.mo17053f(event);
        CaptureStrategy.Companion.m17104g(CaptureStrategy.INSTANCE, m17061r(), this.dateProvider.mo16682a() - this.options.getExperimental().m18736a().m18336c(), null, 4, null);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: g */
    public void mo17054g(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        m17092O("configuration_changed", new c());
        super.mo17054g(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: j */
    public CaptureStrategy mo17095j() {
        if (getIsTerminating().get()) {
            this.options.getLogger().mo15857c(SentryLevel.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        SessionCaptureStrategy sessionCaptureStrategy = new SessionCaptureStrategy(this.options, this.hub, this.dateProvider, m17064u(), null, 16, null);
        sessionCaptureStrategy.mo17055h(m17063t(), mo17059m(), mo17056i(), SentryReplayEvent.b.BUFFER);
        return sessionCaptureStrategy;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: n */
    public void mo17096n(boolean isTerminating, Function1<? super Date, Unit> onSegmentSent) {
        Intrinsics.m19859f(onSegmentSent, "onSegmentSent");
        if (!Sampling.m17263a(this.random, this.options.getExperimental().m18736a().m18340g())) {
            this.options.getLogger().mo15857c(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
            return;
        }
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.d
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    BufferCaptureStrategy.m17087N(this.f15038a, iScope);
                }
            });
        }
        if (!isTerminating) {
            m17092O("capture_replay", new b(onSegmentSent));
        } else {
            getIsTerminating().set(true);
            this.options.getLogger().mo15857c(SentryLevel.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: o */
    public void mo17097o(Bitmap bitmap, final Function2<? super ReplayCache3, ? super Long, Unit> store) {
        Intrinsics.m19859f(store, "store");
        final long jMo16682a = this.dateProvider.mo16682a();
        Executors5.m17244h(m17064u(), this.options, "BufferCaptureStrategy.add_frame", new Runnable() { // from class: io.sentry.android.replay.capture.e
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.m17089R(this.f15039e, store, jMo16682a);
            }
        });
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache3 cache = getCache();
        final File fileM17149o0 = cache != null ? cache.m17149o0() : null;
        Executors5.m17244h(m17064u(), this.options, "BufferCaptureStrategy.stop", new Runnable() { // from class: io.sentry.android.replay.capture.c
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.m17090T(fileM17149o0);
            }
        });
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferCaptureStrategy(SentryOptions options, IHub iHub, ICurrentDateProvider dateProvider, Random3 random, ScheduledExecutorService scheduledExecutorService, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        super(options, iHub, dateProvider, scheduledExecutorService, function2);
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(dateProvider, "dateProvider");
        Intrinsics.m19859f(random, "random");
        this.options = options;
        this.hub = iHub;
        this.dateProvider = dateProvider;
        this.random = random;
        this.bufferedSegments = new ArrayList();
    }
}
