package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import io.sentry.DateUtils2;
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
import io.sentry.util.Random;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.f, reason: use source file name */
/* JADX INFO: compiled from: BufferCaptureStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 J2\u00020\u0001:\u0001\u0014BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J+\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\"\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00130\fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00132\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020302H\u0002¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u0013*\b\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u00020 H\u0002¢\u0006\u0004\b7\u00108J+\u0010=\u001a\u00020\u00132\u0006\u0010:\u001a\u0002092\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00130\u0019H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, m34209d2 = {"Lio/sentry/android/replay/capture/f;", "Lio/sentry/android/replay/capture/a;", "Lio/sentry/q2;", "options", "Lio/sentry/O;", "hub", "Lio/sentry/transport/p;", "dateProvider", "Lio/sentry/util/s;", "random", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Lio/sentry/util/s;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V", "Le7/E;", "a", "()V", "stop", "", "isTerminating", "Lkotlin/Function1;", "Ljava/util/Date;", "onSegmentSent", "n", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "store", "o", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V", "recorderConfig", "g", "(Lio/sentry/android/replay/s;)V", "Lio/sentry/android/replay/capture/h;", "j", "()Lio/sentry/android/replay/capture/h;", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "Q", "(Ljava/io/File;)V", "", "Lio/sentry/android/replay/capture/h$c$a;", "M", "(Ljava/util/List;)V", "bufferLimit", "S", "(Ljava/util/List;J)V", "", "taskName", "Lio/sentry/android/replay/capture/h$c;", "onSegmentCreated", "O", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "u", "Lio/sentry/q2;", "v", "Lio/sentry/O;", "w", "Lio/sentry/transport/p;", "x", "Lio/sentry/util/s;", "y", "Ljava/util/List;", "bufferedSegments", "z", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class BufferCaptureStrategy extends BaseCaptureStrategy {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Random random;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final List<CaptureStrategy.c.Created> bufferedSegments;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$b */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Le7/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<CaptureStrategy.c, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Date, Unit> f34901i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Date, Unit> function1) {
            super(1);
            this.f34901i = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m31278a(CaptureStrategy.c segment) throws InterruptedException {
            Intrinsics3.m34267g(segment, "segment");
            BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
            bufferCaptureStrategy.m31271M(bufferCaptureStrategy.bufferedSegments);
            if (segment instanceof CaptureStrategy.c.Created) {
                CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) segment;
                CaptureStrategy.c.Created.m31291b(created, BufferCaptureStrategy.this.hub, null, 2, null);
                Function1<Date, Unit> function1 = this.f34901i;
                Date dateM32353g0 = created.getReplay().m32353g0();
                Intrinsics3.m34266f(dateM32353g0, "segment.replay.timestamp");
                function1.invoke(dateM32353g0);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) throws InterruptedException {
            m31278a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$c */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Le7/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31279a(CaptureStrategy.c segment) {
            Intrinsics3.m34267g(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                BufferCaptureStrategy.this.bufferedSegments.add(segment);
                BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                bufferCaptureStrategy.mo31237l(bufferCaptureStrategy.mo31238m() + 1);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m31279a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$d */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c;", "segment", "Le7/E;", "a", "(Lio/sentry/android/replay/capture/h$c;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<CaptureStrategy.c, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31280a(CaptureStrategy.c segment) {
            Intrinsics3.m34267g(segment, "segment");
            if (segment instanceof CaptureStrategy.c.Created) {
                BufferCaptureStrategy.this.bufferedSegments.add(segment);
                BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                bufferCaptureStrategy.mo31237l(bufferCaptureStrategy.mo31238m() + 1);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy.c cVar) {
            m31280a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$e */
    /* JADX INFO: compiled from: BufferCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/capture/h$c$a;", "it", "", "a", "(Lio/sentry/android/replay/capture/h$c$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class e extends Lambda implements Function1<CaptureStrategy.c.Created, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f34904e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BufferCaptureStrategy f34905i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f34906j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, BufferCaptureStrategy bufferCaptureStrategy, Ref ref) {
            super(1);
            this.f34904e = j10;
            this.f34905i = bufferCaptureStrategy;
            this.f34906j = ref;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CaptureStrategy.c.Created it) {
            Intrinsics3.m34267g(it, "it");
            if (it.getReplay().m32353g0().getTime() >= this.f34904e) {
                return Boolean.FALSE;
            }
            BufferCaptureStrategy bufferCaptureStrategy = this.f34905i;
            bufferCaptureStrategy.mo31237l(bufferCaptureStrategy.mo31238m() - 1);
            this.f34905i.m31273Q(it.getReplay().m32354h0());
            this.f34906j.f36704e = true;
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ BufferCaptureStrategy(SentryOptions sentryOptions, IHub iHub, ICurrentDateProvider iCurrentDateProvider, Random random, ScheduledExecutorService scheduledExecutorService, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sentryOptions, iHub, iCurrentDateProvider, random, (i10 & 16) != 0 ? null : scheduledExecutorService, (i10 & 32) != 0 ? null : function2);
    }

    /* JADX INFO: renamed from: N */
    public static final void m31267N(BufferCaptureStrategy this$0, IScope it) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(it, "it");
        it.mo30389d(this$0.mo31235i());
    }

    /* JADX INFO: renamed from: P */
    public static final void m31268P(BufferCaptureStrategy this$0, long j10, Date currentSegmentTimestamp, SentryId replayId, int i10, int i11, int i12, Function1 onSegmentCreated) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(currentSegmentTimestamp, "$currentSegmentTimestamp");
        Intrinsics3.m34267g(replayId, "$replayId");
        Intrinsics3.m34267g(onSegmentCreated, "$onSegmentCreated");
        onSegmentCreated.invoke(BaseCaptureStrategy.m31224p(this$0, j10, currentSegmentTimestamp, replayId, i10, i11, i12, null, null, 0, null, null, null, 4032, null));
    }

    /* JADX INFO: renamed from: R */
    public static final void m31269R(BufferCaptureStrategy this$0, Function2 store, long j10) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(store, "$store");
        ReplayCache3 cache = this$0.getCache();
        if (cache != null) {
            store.mo40893invoke(cache, Long.valueOf(j10));
        }
        long jMo30862a = this$0.dateProvider.mo30862a() - this$0.options.getExperimental().m32916a().m32516c();
        ReplayCache3 cache2 = this$0.getCache();
        this$0.m31228D(cache2 != null ? cache2.m31331x0(jMo30862a) : null);
        this$0.m31274S(this$0.bufferedSegments, jMo30862a);
    }

    /* JADX INFO: renamed from: T */
    public static final void m31270T(File file) {
        FileUtils.m32714a(file);
    }

    /* JADX INFO: renamed from: M */
    public final void m31271M(List<CaptureStrategy.c.Created> list) throws InterruptedException {
        CaptureStrategy.c.Created created = (CaptureStrategy.c.Created) MutableCollections.m28648K(list);
        while (created != null) {
            CaptureStrategy.c.Created.m31291b(created, this.hub, null, 2, null);
            created = (CaptureStrategy.c.Created) MutableCollections.m28648K(list);
            Thread.sleep(100L);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m31272O(String taskName, final Function1<? super CaptureStrategy.c, Unit> onSegmentCreated) {
        Date dateM31812d;
        List<ReplayFrame> listM31326f0;
        long jM32516c = this.options.getExperimental().m32916a().m32516c();
        long jMo30862a = this.dateProvider.mo30862a();
        ReplayCache3 cache = getCache();
        if (cache == null || (listM31326f0 = cache.m31326f0()) == null || !(!listM31326f0.isEmpty())) {
            dateM31812d = DateUtils2.m31812d(jMo30862a - jM32516c);
        } else {
            ReplayCache3 cache2 = getCache();
            Intrinsics3.m34264d(cache2);
            dateM31812d = DateUtils2.m31812d(((ReplayFrame) _Collections.m28214l0(cache2.m31326f0())).getTimestamp());
        }
        final Date date = dateM31812d;
        Intrinsics3.m34266f(date, "if (cache?.frames?.isNot…ReplayDuration)\n        }");
        final int iMo31238m = mo31238m();
        final long time = jMo30862a - date.getTime();
        final SentryId sentryIdMo31235i = mo31235i();
        final int recordingHeight = m31242t().getRecordingHeight();
        final int recordingWidth = m31242t().getRecordingWidth();
        Executors5.m31424h(m31243u(), this.options, "BufferCaptureStrategy." + taskName, new Runnable() { // from class: io.sentry.android.replay.capture.b
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.m31268P(this.f34881e, time, date, sentryIdMo31235i, iMo31238m, recordingHeight, recordingWidth, onSegmentCreated);
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    public final void m31273Q(File file) {
        if (file == null) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.options.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.options.getLogger().mo30035a(SentryLevel.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m31274S(List<CaptureStrategy.c.Created> list, long j10) {
        Ref ref = new Ref();
        MutableCollections.m28646I(list, new e(j10, this, ref));
        if (ref.f36704e) {
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                ((CaptureStrategy.c.Created) obj).m31294d(i10);
                i10 = i11;
            }
        }
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: a */
    public void mo31229a() {
        m31272O("pause", new d());
        super.mo31229a();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: f */
    public void mo31232f(MotionEvent event) {
        Intrinsics3.m34267g(event, "event");
        super.mo31232f(event);
        CaptureStrategy.Companion.m31284g(CaptureStrategy.INSTANCE, m31240r(), this.dateProvider.mo30862a() - this.options.getExperimental().m32916a().m32516c(), null, 4, null);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: g */
    public void mo31233g(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        m31272O("configuration_changed", new c());
        super.mo31233g(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: j */
    public CaptureStrategy mo31275j() {
        if (getIsTerminating().get()) {
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        SessionCaptureStrategy sessionCaptureStrategy = new SessionCaptureStrategy(this.options, this.hub, this.dateProvider, m31243u(), null, 16, null);
        sessionCaptureStrategy.mo31234h(m31242t(), mo31238m(), mo31235i(), SentryReplayEvent.b.BUFFER);
        return sessionCaptureStrategy;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: n */
    public void mo31276n(boolean isTerminating, Function1<? super Date, Unit> onSegmentSent) {
        Intrinsics3.m34267g(onSegmentSent, "onSegmentSent");
        if (!Sampling.m31443a(this.random, this.options.getExperimental().m32916a().m32520g())) {
            this.options.getLogger().mo30037c(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
            return;
        }
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.d
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    BufferCaptureStrategy.m31267N(this.f34890a, iScope);
                }
            });
        }
        if (!isTerminating) {
            m31272O("capture_replay", new b(onSegmentSent));
        } else {
            getIsTerminating().set(true);
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: o */
    public void mo31277o(Bitmap bitmap, final Function2<? super ReplayCache3, ? super Long, Unit> store) {
        Intrinsics3.m34267g(store, "store");
        final long jMo30862a = this.dateProvider.mo30862a();
        Executors5.m31424h(m31243u(), this.options, "BufferCaptureStrategy.add_frame", new Runnable() { // from class: io.sentry.android.replay.capture.e
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.m31269R(this.f34891e, store, jMo30862a);
            }
        });
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache3 cache = getCache();
        final File fileM31329p0 = cache != null ? cache.m31329p0() : null;
        Executors5.m31424h(m31243u(), this.options, "BufferCaptureStrategy.stop", new Runnable() { // from class: io.sentry.android.replay.capture.c
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.m31270T(fileM31329p0);
            }
        });
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferCaptureStrategy(SentryOptions options, IHub iHub, ICurrentDateProvider dateProvider, Random random, ScheduledExecutorService scheduledExecutorService, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        super(options, iHub, dateProvider, scheduledExecutorService, function2);
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(dateProvider, "dateProvider");
        Intrinsics3.m34267g(random, "random");
        this.options = options;
        this.hub = iHub;
        this.dateProvider = dateProvider;
        this.random = random;
        this.bufferedSegments = new ArrayList();
    }
}
