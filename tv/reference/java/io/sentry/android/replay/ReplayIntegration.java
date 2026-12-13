package io.sentry.android.replay;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.Breadcrumb;
import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.NoOpReplayBreadcrumbConverter;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.ReplayController;
import io.sentry.ScopeCallback;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.android.replay.gestures.GestureRecorder;
import io.sentry.android.replay.gestures.GestureRecorder2;
import io.sentry.android.replay.util.Context4;
import io.sentry.android.replay.util.Executors5;
import io.sentry.android.replay.util.MainLooperHandler2;
import io.sentry.android.replay.util.Sampling;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.hints.Backfillable;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.transport.RateLimiter;
import io.sentry.util.FileUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Random3;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: compiled from: ReplayIntegration.kt */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred(parameters = 0)
@Metadata(m19801d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u00018B_\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010\u0012\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u001f\u0010)\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b+\u0010\u001dJ\u000f\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\u001dJ\u0019\u0010.\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001bH\u0016¢\u0006\u0004\b8\u0010\u001dJ\u000f\u00109\u001a\u00020\u001bH\u0016¢\u0006\u0004\b9\u0010\u001dJ\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001bH\u0016¢\u0006\u0004\b>\u0010\u001dJ\u0017\u0010A\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u001bH\u0016¢\u0006\u0004\bK\u0010\u001dJ\u0017\u0010N\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010RR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR(\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010YR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010d\u001a\u0004\bj\u0010kR\u001a\u0010r\u001a\u00020m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0014\u0010t\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010oR\u0018\u0010w\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010vR\u0016\u0010z\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR$\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020u\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010VR\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR \u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010TR\u0019\u0010\u0085\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, m19802d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/f0;", "Ljava/io/Closeable;", "Lio/sentry/android/replay/r;", "Lio/sentry/android/replay/gestures/c;", "Lio/sentry/Z0;", "Landroid/content/ComponentCallbacks;", "Lio/sentry/L$b;", "Lio/sentry/transport/z$b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/sentry/transport/p;", "dateProvider", "Lkotlin/Function0;", "Lio/sentry/android/replay/f;", "recorderProvider", "Lkotlin/Function1;", "", "Lio/sentry/android/replay/s;", "recorderConfigProvider", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Landroid/content/Context;Lio/sentry/transport/p;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "(Landroid/content/Context;Lio/sentry/transport/p;)V", "Lm6/E;", "g0", "()V", "N0", "P0", "", "unfinishedReplayId", "o0", "(Ljava/lang/String;)V", "v0", "Lio/sentry/O;", "hub", "Lio/sentry/q2;", "options", "u", "(Lio/sentry/O;Lio/sentry/q2;)V", "start", "c", "isTerminating", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "H0", "()Lio/sentry/protocol/r;", "Lio/sentry/Y0;", "converter", "O0", "(Lio/sentry/Y0;)V", "J", "()Lio/sentry/Y0;", "a", "stop", "Landroid/graphics/Bitmap;", "bitmap", "B", "(Landroid/graphics/Bitmap;)V", "close", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lio/sentry/L$a;", NotificationCompat.CATEGORY_STATUS, "m", "(Lio/sentry/L$a;)V", "Lio/sentry/transport/z;", "rateLimiter", "o", "(Lio/sentry/transport/z;)V", "onLowMemory", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "e", "Landroid/content/Context;", "Lio/sentry/transport/p;", "j", "LB6/a;", "k", "Lkotlin/jvm/functions/Function1;", "l", "Lkotlin/jvm/functions/Function2;", "Lio/sentry/q2;", "n", "Lio/sentry/O;", "Lio/sentry/android/replay/f;", "recorder", "Lio/sentry/android/replay/gestures/a;", "p", "Lio/sentry/android/replay/gestures/a;", "gestureRecorder", "Lio/sentry/util/s;", "q", "Lm6/g;", "D0", "()Lio/sentry/util/s;", "random", "Lio/sentry/android/replay/m;", "r", "L0", "()Lio/sentry/android/replay/m;", "rootViewsSpy", "Ljava/util/concurrent/atomic/AtomicBoolean;", "s", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled$sentry_android_replay_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled", "t", "isRecording", "Lio/sentry/android/replay/capture/h;", "Lio/sentry/android/replay/capture/h;", "captureStrategy", "v", "Lio/sentry/Y0;", "replayBreadcrumbConverter", "w", "replayCaptureStrategyProvider", "Lio/sentry/android/replay/util/i;", "x", "Lio/sentry/android/replay/util/i;", "mainLooperHandler", "y", "gestureRecorderProvider", "z", "Lio/sentry/android/replay/s;", "recorderConfig", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ReplayIntegration implements Integration, Closeable, ScreenshotRecorder2, GestureRecorder2, ReplayController, ComponentCallbacks, IConnectionStatusProvider.b, RateLimiter.b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC0107a<Recorder> recorderProvider;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Function1<Boolean, ScreenshotRecorderConfig> recorderConfigProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function2<SentryId, ScreenshotRecorderConfig, ReplayCache3> replayCacheProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public SentryOptions options;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public IHub hub;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Recorder recorder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public GestureRecorder gestureRecorder;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 random;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 rootViewsSpy;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final AtomicBoolean isEnabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final AtomicBoolean isRecording;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public CaptureStrategy captureStrategy;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ReplayBreadcrumbConverter replayBreadcrumbConverter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Function1<? super Boolean, ? extends CaptureStrategy> replayCaptureStrategyProvider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public MainLooperHandler2 mainLooperHandler;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public InterfaceC0107a<GestureRecorder> gestureRecorderProvider;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ScreenshotRecorderConfig recorderConfig;

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$a */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lio/sentry/android/replay/ReplayIntegration$a;", "Lio/sentry/hints/c;", "<init>", "()V", "", "a", "()Z", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class C5885a implements Backfillable {
        @Override // io.sentry.hints.Backfillable
        /* JADX INFO: renamed from: a */
        public boolean mo16501a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$b */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/util/Date;", "newTimestamp", "Lm6/E;", "a", "(Ljava/util/Date;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C5886b extends Lambda implements Function1<Date, Unit> {
        public C5886b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17020a(Date newTimestamp) {
            Intrinsics.m19859f(newTimestamp, "newTimestamp");
            CaptureStrategy captureStrategy = ReplayIntegration.this.captureStrategy;
            if (captureStrategy != null) {
                CaptureStrategy captureStrategy2 = ReplayIntegration.this.captureStrategy;
                Integer numValueOf = captureStrategy2 != null ? Integer.valueOf(captureStrategy2.mo17059m()) : null;
                Intrinsics.m19856c(numValueOf);
                captureStrategy.mo17058l(numValueOf.intValue() + 1);
            }
            CaptureStrategy captureStrategy3 = ReplayIntegration.this.captureStrategy;
            if (captureStrategy3 == null) {
                return;
            }
            captureStrategy3.mo17057k(newTimestamp);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Date date) {
            m17020a(date);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$c */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lio/sentry/android/replay/h;", "", "frameTimeStamp", "Lm6/E;", "a", "(Lio/sentry/android/replay/h;J)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C5887c extends Lambda implements Function2<ReplayCache3, Long, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bitmap f14920e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3<String> f14921i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ReplayIntegration f14922j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5887c(Bitmap bitmap, Ref3<String> ref3, ReplayIntegration replayIntegration) {
            super(2);
            this.f14920e = bitmap;
            this.f14921i = ref3;
            this.f14922j = replayIntegration;
        }

        /* JADX INFO: renamed from: a */
        public final void m17021a(ReplayCache3 onScreenshotRecorded, long j9) throws IOException {
            Intrinsics.m19859f(onScreenshotRecorded, "$this$onScreenshotRecorded");
            onScreenshotRecorded.m17142B(this.f14920e, j9, this.f14921i.f16745e);
            this.f14922j.m17016g0();
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ReplayCache3 replayCache3, Long l9) throws IOException {
            m17021a(replayCache3, l9.longValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$d */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lio/sentry/util/s;", "a", "()Lio/sentry/util/s;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C5888d extends Lambda implements InterfaceC0107a<Random3> {

        /* JADX INFO: renamed from: e */
        public static final C5888d f14923e = new C5888d();

        public C5888d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Random3 invoke() {
            return new Random3();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$e */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lio/sentry/android/replay/m;", "a", "()Lio/sentry/android/replay/m;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C5889e extends Lambda implements InterfaceC0107a<Windows2> {

        /* JADX INFO: renamed from: e */
        public static final C5889e f14924e = new C5889e();

        public C5889e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Windows2 invoke() {
            return Windows2.f15123a.m17167d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider, InterfaceC0107a<? extends Recorder> interfaceC0107a, Function1<? super Boolean, ScreenshotRecorderConfig> function1, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(dateProvider, "dateProvider");
        this.context = context;
        this.dateProvider = dateProvider;
        this.recorderProvider = interfaceC0107a;
        this.recorderConfigProvider = function1;
        this.replayCacheProvider = function2;
        this.random = LazyJVM.m21605a(C5888d.f14923e);
        this.rootViewsSpy = LazyJVM.m21606b(Lazy7.NONE, C5889e.f14924e);
        this.isEnabled = new AtomicBoolean(false);
        this.isRecording = new AtomicBoolean(false);
        NoOpReplayBreadcrumbConverter noOpReplayBreadcrumbConverterM15862b = NoOpReplayBreadcrumbConverter.m15862b();
        Intrinsics.m19858e(noOpReplayBreadcrumbConverterM15862b, "getInstance()");
        this.replayBreadcrumbConverter = noOpReplayBreadcrumbConverterM15862b;
        this.mainLooperHandler = new MainLooperHandler2(null, 1, null);
    }

    /* JADX INFO: renamed from: A0 */
    public static final void m17001A0(ReplayIntegration this$0) throws IOException {
        Intrinsics.m19859f(this$0, "this$0");
        SentryOptions sentryOptions = this$0.options;
        if (sentryOptions == null) {
            Intrinsics.m19876w("options");
            sentryOptions = null;
        }
        String str = (String) PersistingScopeObserver.m17413B(sentryOptions, "replay.json", String.class);
        if (str == null) {
            m17007s0(this$0, null, 1, null);
            return;
        }
        SentryId sentryId = new SentryId(str);
        if (Intrinsics.m19854a(sentryId, SentryId.f15745i)) {
            m17007s0(this$0, null, 1, null);
            return;
        }
        ReplayCache3.Companion companion = ReplayCache3.INSTANCE;
        SentryOptions sentryOptions2 = this$0.options;
        if (sentryOptions2 == null) {
            Intrinsics.m19876w("options");
            sentryOptions2 = null;
        }
        LastSegmentData lastSegmentDataM17154c = companion.m17154c(sentryOptions2, sentryId, this$0.replayCacheProvider);
        if (lastSegmentDataM17154c == null) {
            m17007s0(this$0, null, 1, null);
            return;
        }
        SentryOptions sentryOptions3 = this$0.options;
        if (sentryOptions3 == null) {
            Intrinsics.m19876w("options");
            sentryOptions3 = null;
        }
        Object objM17414C = PersistingScopeObserver.m17414C(sentryOptions3, "breadcrumbs.json", List.class, new Breadcrumb.a());
        List<Breadcrumb> list = objM17414C instanceof List ? (List) objM17414C : null;
        CaptureStrategy.Companion companion2 = CaptureStrategy.INSTANCE;
        IHub iHub = this$0.hub;
        SentryOptions sentryOptions4 = this$0.options;
        if (sentryOptions4 == null) {
            Intrinsics.m19876w("options");
            sentryOptions4 = null;
        }
        CaptureStrategy.c cVarM17106c = companion2.m17106c(iHub, sentryOptions4, lastSegmentDataM17154c.getDuration(), lastSegmentDataM17154c.getTimestamp(), sentryId, lastSegmentDataM17154c.getId(), lastSegmentDataM17154c.getRecorderConfig().getRecordingHeight(), lastSegmentDataM17154c.getRecorderConfig().getRecordingWidth(), lastSegmentDataM17154c.getReplayType(), lastSegmentDataM17154c.getCache(), lastSegmentDataM17154c.getRecorderConfig().getFrameRate(), lastSegmentDataM17154c.getScreenAtStart(), list, new LinkedList<>(lastSegmentDataM17154c.m17037c()));
        if (cVarM17106c instanceof CaptureStrategy.c.Created) {
            Hint hint = HintUtils.m18541e(new C5885a());
            IHub iHub2 = this$0.hub;
            Intrinsics.m19858e(hint, "hint");
            ((CaptureStrategy.c.Created) cVarM17106c).m17112a(iHub2, hint);
        }
        this$0.m17018o0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public static final void m17002M0(Ref3 screen, IScope it) {
        Intrinsics.m19859f(screen, "$screen");
        Intrinsics.m19859f(it, "it");
        String strMo16227v = it.mo16227v();
        screen.f16745e = strMo16227v != null ? Strings2.m7173T0(strMo16227v, CoreConstants.DOT, null, 2, null) : 0;
    }

    /* JADX INFO: renamed from: s0 */
    public static /* synthetic */ void m17007s0(ReplayIntegration replayIntegration, String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = "";
        }
        replayIntegration.m17018o0(str);
    }

    @Override // io.sentry.android.replay.ScreenshotRecorder2
    /* JADX INFO: renamed from: B */
    public void mo17008B(Bitmap bitmap) {
        Intrinsics.m19859f(bitmap, "bitmap");
        final Ref3 ref3 = new Ref3();
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.replay.k
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    ReplayIntegration.m17002M0(ref3, iScope);
                }
            });
        }
        CaptureStrategy captureStrategy = this.captureStrategy;
        if (captureStrategy != null) {
            captureStrategy.mo17097o(bitmap, new C5887c(bitmap, ref3, this));
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final Random3 m17009D0() {
        return (Random3) this.random.getValue();
    }

    /* JADX INFO: renamed from: H0 */
    public SentryId m17010H0() {
        SentryId sentryIdMo17056i;
        CaptureStrategy captureStrategy = this.captureStrategy;
        if (captureStrategy != null && (sentryIdMo17056i = captureStrategy.mo17056i()) != null) {
            return sentryIdMo17056i;
        }
        SentryId EMPTY_ID = SentryId.f15745i;
        Intrinsics.m19858e(EMPTY_ID, "EMPTY_ID");
        return EMPTY_ID;
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: J, reason: from getter */
    public ReplayBreadcrumbConverter getReplayBreadcrumbConverter() {
        return this.replayBreadcrumbConverter;
    }

    /* JADX INFO: renamed from: L0 */
    public final Windows2 m17011L0() {
        return (Windows2) this.rootViewsSpy.getValue();
    }

    /* JADX INFO: renamed from: N0 */
    public final void m17012N0() {
        if (this.recorder instanceof Windows) {
            CopyOnWriteArrayList<Windows> copyOnWriteArrayListM17166c = m17011L0().m17166c();
            Recorder recorder = this.recorder;
            Intrinsics.m19857d(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListM17166c.add((Windows) recorder);
        }
        m17011L0().m17166c().add(this.gestureRecorder);
    }

    /* JADX INFO: renamed from: O0 */
    public void m17013O0(ReplayBreadcrumbConverter converter) {
        Intrinsics.m19859f(converter, "converter");
        this.replayBreadcrumbConverter = converter;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m17014P0() {
        if (this.recorder instanceof Windows) {
            CopyOnWriteArrayList<Windows> copyOnWriteArrayListM17166c = m17011L0().m17166c();
            Recorder recorder = this.recorder;
            Intrinsics.m19857d(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListM17166c.remove((Windows) recorder);
        }
        m17011L0().m17166c().remove(this.gestureRecorder);
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: a */
    public void mo15885a() {
        if (this.isEnabled.get() && this.isRecording.get()) {
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.mo17129a();
            }
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                captureStrategy.mo17050a();
            }
        }
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: c */
    public void mo15886c() {
        if (this.isEnabled.get() && this.isRecording.get()) {
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                captureStrategy.mo17051c();
            }
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.mo17130c();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RateLimiter rateLimiterMo16021d;
        if (this.isEnabled.get()) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.m19876w("options");
                sentryOptions = null;
            }
            sentryOptions.getConnectionStatusProvider().mo16072d(this);
            IHub iHub = this.hub;
            if (iHub != null && (rateLimiterMo16021d = iHub.mo16021d()) != null) {
                rateLimiterMo16021d.m18451A0(this);
            }
            try {
                this.context.unregisterComponentCallbacks(this);
            } catch (Throwable unused) {
            }
            stop();
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.close();
            }
            this.recorder = null;
        }
    }

    @Override // io.sentry.android.replay.gestures.GestureRecorder2
    /* JADX INFO: renamed from: f */
    public void mo17015f(MotionEvent event) {
        Intrinsics.m19859f(event, "event");
        CaptureStrategy captureStrategy = this.captureStrategy;
        if (captureStrategy != null) {
            captureStrategy.mo17053f(event);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m17016g0() {
        IHub iHub;
        IHub iHub2;
        RateLimiter rateLimiterMo16021d;
        RateLimiter rateLimiterMo16021d2;
        if (this.captureStrategy instanceof SessionCaptureStrategy) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.m19876w("options");
                sentryOptions = null;
            }
            if (sentryOptions.getConnectionStatusProvider().mo16070b() == IConnectionStatusProvider.a.DISCONNECTED || !(((iHub = this.hub) == null || (rateLimiterMo16021d2 = iHub.mo16021d()) == null || !rateLimiterMo16021d2.m18455N(DataCategory.All)) && ((iHub2 = this.hub) == null || (rateLimiterMo16021d = iHub2.mo16021d()) == null || !rateLimiterMo16021d.m18455N(DataCategory.Replay)))) {
                mo15885a();
            }
        }
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: i */
    public void mo15887i(Boolean isTerminating) {
        if (this.isEnabled.get() && this.isRecording.get()) {
            SentryId sentryId = SentryId.f15745i;
            CaptureStrategy captureStrategy = this.captureStrategy;
            SentryOptions sentryOptions = null;
            if (sentryId.equals(captureStrategy != null ? captureStrategy.mo17056i() : null)) {
                SentryOptions sentryOptions2 = this.options;
                if (sentryOptions2 == null) {
                    Intrinsics.m19876w("options");
                } else {
                    sentryOptions = sentryOptions2;
                }
                sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                return;
            }
            CaptureStrategy captureStrategy2 = this.captureStrategy;
            if (captureStrategy2 != null) {
                captureStrategy2.mo17096n(Intrinsics.m19854a(isTerminating, Boolean.TRUE), new C5886b());
            }
            CaptureStrategy captureStrategy3 = this.captureStrategy;
            this.captureStrategy = captureStrategy3 != null ? captureStrategy3.mo17095j() : null;
        }
    }

    @Override // io.sentry.IConnectionStatusProvider.b
    /* JADX INFO: renamed from: m */
    public void mo16073m(IConnectionStatusProvider.a status) {
        Intrinsics.m19859f(status, "status");
        if (this.captureStrategy instanceof SessionCaptureStrategy) {
            if (status == IConnectionStatusProvider.a.DISCONNECTED) {
                mo15885a();
            } else {
                mo15886c();
            }
        }
    }

    @Override // io.sentry.transport.RateLimiter.b
    /* JADX INFO: renamed from: o */
    public void mo17017o(RateLimiter rateLimiter) {
        Intrinsics.m19859f(rateLimiter, "rateLimiter");
        if (this.captureStrategy instanceof SessionCaptureStrategy) {
            if (rateLimiter.m18455N(DataCategory.All) || rateLimiter.m18455N(DataCategory.Replay)) {
                mo15885a();
            } else {
                mo15886c();
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m17018o0(String unfinishedReplayId) {
        File[] fileArrListFiles;
        SentryOptions sentryOptions = this.options;
        if (sentryOptions == null) {
            Intrinsics.m19876w("options");
            sentryOptions = null;
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null || (fileArrListFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        Intrinsics.m19858e(fileArrListFiles, "listFiles()");
        for (File file : fileArrListFiles) {
            String name = file.getName();
            Intrinsics.m19858e(name, "name");
            if (StringsJVM.m7134K(name, "replay_", false, 2, null)) {
                String string = m17010H0().toString();
                Intrinsics.m19858e(string, "replayId.toString()");
                if (!Strings2.m7164P(name, string, false, 2, null) && (!(!StringsJVM.m7143y(unfinishedReplayId)) || !Strings2.m7164P(name, unfinishedReplayId, false, 2, null))) {
                    FileUtils.m18534a(file);
                }
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        ScreenshotRecorderConfig screenshotRecorderConfigM17218b;
        Intrinsics.m19859f(newConfig, "newConfig");
        if (this.isEnabled.get() && this.isRecording.get()) {
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.stop();
            }
            Function1<Boolean, ScreenshotRecorderConfig> function1 = this.recorderConfigProvider;
            ScreenshotRecorderConfig screenshotRecorderConfig = null;
            if (function1 == null || (screenshotRecorderConfigM17218b = function1.invoke(Boolean.TRUE)) == null) {
                ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.INSTANCE;
                Context context = this.context;
                SentryOptions sentryOptions = this.options;
                if (sentryOptions == null) {
                    Intrinsics.m19876w("options");
                    sentryOptions = null;
                }
                SentryReplayOptions sentryReplayOptionsM18736a = sentryOptions.getExperimental().m18736a();
                Intrinsics.m19858e(sentryReplayOptionsM18736a, "options.experimental.sessionReplay");
                screenshotRecorderConfigM17218b = companion.m17218b(context, sentryReplayOptionsM18736a);
            }
            this.recorderConfig = screenshotRecorderConfigM17218b;
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                if (screenshotRecorderConfigM17218b == null) {
                    Intrinsics.m19876w("recorderConfig");
                    screenshotRecorderConfigM17218b = null;
                }
                captureStrategy.mo17054g(screenshotRecorderConfigM17218b);
            }
            Recorder recorder2 = this.recorder;
            if (recorder2 != null) {
                ScreenshotRecorderConfig screenshotRecorderConfig2 = this.recorderConfig;
                if (screenshotRecorderConfig2 == null) {
                    Intrinsics.m19876w("recorderConfig");
                } else {
                    screenshotRecorderConfig = screenshotRecorderConfig2;
                }
                recorder2.mo17131m0(screenshotRecorderConfig);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.sentry.ReplayController
    public void start() {
        ScreenshotRecorderConfig screenshotRecorderConfigM17218b;
        CaptureStrategy bufferCaptureStrategy;
        SentryOptions sentryOptions;
        CaptureStrategy captureStrategyInvoke;
        SentryOptions sentryOptions2;
        ScreenshotRecorderConfig screenshotRecorderConfig;
        if (this.isEnabled.get()) {
            ScreenshotRecorderConfig screenshotRecorderConfig2 = null;
            SentryOptions sentryOptions3 = null;
            SentryOptions sentryOptions4 = null;
            if (this.isRecording.getAndSet(true)) {
                SentryOptions sentryOptions5 = this.options;
                if (sentryOptions5 == null) {
                    Intrinsics.m19876w("options");
                } else {
                    sentryOptions3 = sentryOptions5;
                }
                sentryOptions3.getLogger().mo15857c(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                return;
            }
            Random3 random3M17009D0 = m17009D0();
            SentryOptions sentryOptions6 = this.options;
            if (sentryOptions6 == null) {
                Intrinsics.m19876w("options");
                sentryOptions6 = null;
            }
            boolean zM17263a = Sampling.m17263a(random3M17009D0, sentryOptions6.getExperimental().m18736a().m18343j());
            if (!zM17263a) {
                SentryOptions sentryOptions7 = this.options;
                if (sentryOptions7 == null) {
                    Intrinsics.m19876w("options");
                    sentryOptions7 = null;
                }
                if (!sentryOptions7.getExperimental().m18736a().m18348o()) {
                    SentryOptions sentryOptions8 = this.options;
                    if (sentryOptions8 == null) {
                        Intrinsics.m19876w("options");
                    } else {
                        sentryOptions4 = sentryOptions8;
                    }
                    sentryOptions4.getLogger().mo15857c(SentryLevel.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", new Object[0]);
                    return;
                }
            }
            Function1<Boolean, ScreenshotRecorderConfig> function1 = this.recorderConfigProvider;
            if (function1 == null || (screenshotRecorderConfigM17218b = function1.invoke(Boolean.FALSE)) == null) {
                ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.INSTANCE;
                Context context = this.context;
                SentryOptions sentryOptions9 = this.options;
                if (sentryOptions9 == null) {
                    Intrinsics.m19876w("options");
                    sentryOptions9 = null;
                }
                SentryReplayOptions sentryReplayOptionsM18736a = sentryOptions9.getExperimental().m18736a();
                Intrinsics.m19858e(sentryReplayOptionsM18736a, "options.experimental.sessionReplay");
                screenshotRecorderConfigM17218b = companion.m17218b(context, sentryReplayOptionsM18736a);
            }
            this.recorderConfig = screenshotRecorderConfigM17218b;
            Function1<? super Boolean, ? extends CaptureStrategy> function2 = this.replayCaptureStrategyProvider;
            if (function2 == null || (captureStrategyInvoke = function2.invoke(Boolean.valueOf(zM17263a))) == null) {
                if (zM17263a) {
                    SentryOptions sentryOptions10 = this.options;
                    if (sentryOptions10 == null) {
                        Intrinsics.m19876w("options");
                        sentryOptions2 = null;
                    } else {
                        sentryOptions2 = sentryOptions10;
                    }
                    bufferCaptureStrategy = new SessionCaptureStrategy(sentryOptions2, this.hub, this.dateProvider, null, this.replayCacheProvider, 8, null);
                } else {
                    SentryOptions sentryOptions11 = this.options;
                    if (sentryOptions11 == null) {
                        Intrinsics.m19876w("options");
                        sentryOptions = null;
                    } else {
                        sentryOptions = sentryOptions11;
                    }
                    bufferCaptureStrategy = new BufferCaptureStrategy(sentryOptions, this.hub, this.dateProvider, m17009D0(), null, this.replayCacheProvider, 16, null);
                }
                captureStrategyInvoke = bufferCaptureStrategy;
            }
            CaptureStrategy captureStrategy = captureStrategyInvoke;
            this.captureStrategy = captureStrategy;
            ScreenshotRecorderConfig screenshotRecorderConfig3 = this.recorderConfig;
            if (screenshotRecorderConfig3 == null) {
                Intrinsics.m19876w("recorderConfig");
                screenshotRecorderConfig = null;
            } else {
                screenshotRecorderConfig = screenshotRecorderConfig3;
            }
            CaptureStrategy.b.m17110a(captureStrategy, screenshotRecorderConfig, 0, null, null, 14, null);
            Recorder recorder = this.recorder;
            if (recorder != null) {
                ScreenshotRecorderConfig screenshotRecorderConfig4 = this.recorderConfig;
                if (screenshotRecorderConfig4 == null) {
                    Intrinsics.m19876w("recorderConfig");
                } else {
                    screenshotRecorderConfig2 = screenshotRecorderConfig4;
                }
                recorder.mo17131m0(screenshotRecorderConfig2);
            }
            m17012N0();
        }
    }

    @Override // io.sentry.ReplayController
    public void stop() {
        if (this.isEnabled.get() && this.isRecording.get()) {
            m17014P0();
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.stop();
            }
            GestureRecorder gestureRecorder = this.gestureRecorder;
            if (gestureRecorder != null) {
                gestureRecorder.m17133b();
            }
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                captureStrategy.stop();
            }
            this.isRecording.set(false);
            CaptureStrategy captureStrategy2 = this.captureStrategy;
            if (captureStrategy2 != null) {
                captureStrategy2.close();
            }
            this.captureStrategy = null;
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub hub, SentryOptions options) {
        Recorder windowRecorder;
        GestureRecorder gestureRecorder;
        Intrinsics.m19859f(hub, "hub");
        Intrinsics.m19859f(options, "options");
        this.options = options;
        if (!options.getExperimental().m18736a().m18347n() && !options.getExperimental().m18736a().m18348o()) {
            options.getLogger().mo15857c(SentryLevel.INFO, "Session replay is disabled, no sample rate specified", new Object[0]);
            return;
        }
        this.hub = hub;
        InterfaceC0107a<Recorder> interfaceC0107a = this.recorderProvider;
        if (interfaceC0107a == null || (windowRecorder = interfaceC0107a.invoke()) == null) {
            windowRecorder = new WindowRecorder(options, this, this.mainLooperHandler);
        }
        this.recorder = windowRecorder;
        InterfaceC0107a<GestureRecorder> interfaceC0107a2 = this.gestureRecorderProvider;
        if (interfaceC0107a2 == null || (gestureRecorder = interfaceC0107a2.invoke()) == null) {
            gestureRecorder = new GestureRecorder(options, this);
        }
        this.gestureRecorder = gestureRecorder;
        this.isEnabled.set(true);
        options.getConnectionStatusProvider().mo16071c(this);
        RateLimiter rateLimiterMo16021d = hub.mo16021d();
        if (rateLimiterMo16021d != null) {
            rateLimiterMo16021d.m18458o(this);
        }
        try {
            this.context.registerComponentCallbacks(this);
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.INFO, "ComponentCallbacks is not available, orientation changes won't be handled by Session replay", th);
        }
        IntegrationUtils.m18558a("Replay");
        SentryIntegrationPackageStorage.m17551c().m17553b("maven:io.sentry:sentry-android-replay", "7.18.0");
        m17019v0();
    }

    /* JADX INFO: renamed from: v0 */
    public final void m17019v0() {
        SentryOptions sentryOptions = this.options;
        SentryOptions sentryOptions2 = null;
        if (sentryOptions == null) {
            Intrinsics.m19876w("options");
            sentryOptions = null;
        }
        ISentryExecutorService executorService = sentryOptions.getExecutorService();
        Intrinsics.m19858e(executorService, "options.executorService");
        SentryOptions sentryOptions3 = this.options;
        if (sentryOptions3 == null) {
            Intrinsics.m19876w("options");
        } else {
            sentryOptions2 = sentryOptions3;
        }
        Executors5.m17243g(executorService, sentryOptions2, "ReplayIntegration.finalize_previous_replay", new Runnable() { // from class: io.sentry.android.replay.j
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ReplayIntegration.m17001A0(this.f15121e);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider) {
        this(Context4.m17236a(context), dateProvider, null, null, null);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(dateProvider, "dateProvider");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
