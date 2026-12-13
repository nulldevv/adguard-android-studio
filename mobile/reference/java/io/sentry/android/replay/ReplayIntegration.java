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
import io.sentry.util.Random;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: compiled from: ReplayIntegration.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u00018B_\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010\u0012\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u001f\u0010)\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b+\u0010\u001dJ\u000f\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\u001dJ\u0019\u0010.\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001bH\u0016¢\u0006\u0004\b8\u0010\u001dJ\u000f\u00109\u001a\u00020\u001bH\u0016¢\u0006\u0004\b9\u0010\u001dJ\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001bH\u0016¢\u0006\u0004\b>\u0010\u001dJ\u0017\u0010A\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u001bH\u0016¢\u0006\u0004\bK\u0010\u001dJ\u0017\u0010N\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010RR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR(\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010`R\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010d\u001a\u0004\bj\u0010kR\u001a\u0010r\u001a\u00020m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0014\u0010t\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010oR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010yR$\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020u\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010VR\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR \u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010TR\u0019\u0010\u0085\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, m34209d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/f0;", "Ljava/io/Closeable;", "Lio/sentry/android/replay/r;", "Lio/sentry/android/replay/gestures/c;", "Lio/sentry/Z0;", "Landroid/content/ComponentCallbacks;", "Lio/sentry/L$b;", "Lio/sentry/transport/z$b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/sentry/transport/p;", "dateProvider", "Lkotlin/Function0;", "Lio/sentry/android/replay/f;", "recorderProvider", "Lkotlin/Function1;", "", "Lio/sentry/android/replay/s;", "recorderConfigProvider", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Landroid/content/Context;Lio/sentry/transport/p;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "(Landroid/content/Context;Lio/sentry/transport/p;)V", "Le7/E;", "l0", "()V", "S0", "U0", "", "unfinishedReplayId", "p0", "(Ljava/lang/String;)V", "x0", "Lio/sentry/O;", "hub", "Lio/sentry/q2;", "options", "v", "(Lio/sentry/O;Lio/sentry/q2;)V", "start", "c", "isTerminating", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "P0", "()Lio/sentry/protocol/r;", "Lio/sentry/Y0;", "converter", "T0", "(Lio/sentry/Y0;)V", "K", "()Lio/sentry/Y0;", "a", "stop", "Landroid/graphics/Bitmap;", "bitmap", "D", "(Landroid/graphics/Bitmap;)V", "close", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lio/sentry/L$a;", NotificationCompat.CATEGORY_STATUS, "n", "(Lio/sentry/L$a;)V", "Lio/sentry/transport/z;", "rateLimiter", "p", "(Lio/sentry/transport/z;)V", "onLowMemory", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "e", "Landroid/content/Context;", "Lio/sentry/transport/p;", "j", "Lt7/a;", "k", "Lkotlin/jvm/functions/Function1;", "l", "Lkotlin/jvm/functions/Function2;", "m", "Lio/sentry/q2;", "Lio/sentry/O;", "o", "Lio/sentry/android/replay/f;", "recorder", "Lio/sentry/android/replay/gestures/a;", "Lio/sentry/android/replay/gestures/a;", "gestureRecorder", "Lio/sentry/util/s;", "q", "Le7/g;", "I0", "()Lio/sentry/util/s;", "random", "Lio/sentry/android/replay/m;", "r", "Q0", "()Lio/sentry/android/replay/m;", "rootViewsSpy", "Ljava/util/concurrent/atomic/AtomicBoolean;", "s", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled$sentry_android_replay_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled", "t", "isRecording", "Lio/sentry/android/replay/capture/h;", "u", "Lio/sentry/android/replay/capture/h;", "captureStrategy", "Lio/sentry/Y0;", "replayBreadcrumbConverter", "w", "replayCaptureStrategyProvider", "Lio/sentry/android/replay/util/i;", "x", "Lio/sentry/android/replay/util/i;", "mainLooperHandler", "y", "gestureRecorderProvider", "z", "Lio/sentry/android/replay/s;", "recorderConfig", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ReplayIntegration implements Integration, Closeable, ScreenshotRecorder2, GestureRecorder2, ReplayController, ComponentCallbacks, IConnectionStatusProvider.b, RateLimiter.b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC10177a<Recorder> recorderProvider;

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
    public InterfaceC10177a<GestureRecorder> gestureRecorderProvider;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ScreenshotRecorderConfig recorderConfig;

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$a */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lio/sentry/android/replay/ReplayIntegration$a;", "Lio/sentry/hints/c;", "<init>", "()V", "", "a", "()Z", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class C8799a implements Backfillable {
        @Override // io.sentry.hints.Backfillable
        /* JADX INFO: renamed from: a */
        public boolean mo30681a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$b */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "newTimestamp", "Le7/E;", "a", "(Ljava/util/Date;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C8800b extends Lambda implements Function1<Date, Unit> {
        public C8800b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31199a(Date newTimestamp) {
            Intrinsics3.m34267g(newTimestamp, "newTimestamp");
            CaptureStrategy captureStrategy = ReplayIntegration.this.captureStrategy;
            if (captureStrategy != null) {
                CaptureStrategy captureStrategy2 = ReplayIntegration.this.captureStrategy;
                Integer numValueOf = captureStrategy2 != null ? Integer.valueOf(captureStrategy2.mo31238m()) : null;
                Intrinsics3.m34264d(numValueOf);
                captureStrategy.mo31237l(numValueOf.intValue() + 1);
            }
            CaptureStrategy captureStrategy3 = ReplayIntegration.this.captureStrategy;
            if (captureStrategy3 == null) {
                return;
            }
            captureStrategy3.mo31236k(newTimestamp);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Date date) {
            m31199a(date);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$c */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lio/sentry/android/replay/h;", "", "frameTimeStamp", "Le7/E;", "a", "(Lio/sentry/android/replay/h;J)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C8801c extends Lambda implements Function2<ReplayCache3, Long, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bitmap f34772e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref4<String> f34773i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ReplayIntegration f34774j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8801c(Bitmap bitmap, Ref4<String> ref4, ReplayIntegration replayIntegration) {
            super(2);
            this.f34772e = bitmap;
            this.f34773i = ref4;
            this.f34774j = replayIntegration;
        }

        /* JADX INFO: renamed from: a */
        public final void m31200a(ReplayCache3 onScreenshotRecorded, long j10) throws IOException {
            Intrinsics3.m34267g(onScreenshotRecorded, "$this$onScreenshotRecorded");
            onScreenshotRecorded.m31322D(this.f34772e, j10, this.f34773i.f36707e);
            this.f34774j.m31195l0();
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ReplayCache3 replayCache3, Long l10) throws IOException {
            m31200a(replayCache3, l10.longValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$d */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lio/sentry/util/s;", "a", "()Lio/sentry/util/s;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C8802d extends Lambda implements InterfaceC10177a<Random> {

        /* JADX INFO: renamed from: e */
        public static final C8802d f34775e = new C8802d();

        public C8802d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Random invoke() {
            return new Random();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$e */
    /* JADX INFO: compiled from: ReplayIntegration.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lio/sentry/android/replay/m;", "a", "()Lio/sentry/android/replay/m;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C8803e extends Lambda implements InterfaceC10177a<Windows2> {

        /* JADX INFO: renamed from: e */
        public static final C8803e f34776e = new C8803e();

        public C8803e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Windows2 invoke() {
            return Windows2.f34975a.m31347d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider, InterfaceC10177a<? extends Recorder> interfaceC10177a, Function1<? super Boolean, ScreenshotRecorderConfig> function1, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(dateProvider, "dateProvider");
        this.context = context;
        this.dateProvider = dateProvider;
        this.recorderProvider = interfaceC10177a;
        this.recorderConfigProvider = function1;
        this.replayCacheProvider = function2;
        this.random = LazyJVM.m27662b(C8802d.f34775e);
        this.rootViewsSpy = LazyJVM.m27661a(Lazy7.NONE, C8803e.f34776e);
        this.isEnabled = new AtomicBoolean(false);
        this.isRecording = new AtomicBoolean(false);
        NoOpReplayBreadcrumbConverter noOpReplayBreadcrumbConverterM30042b = NoOpReplayBreadcrumbConverter.m30042b();
        Intrinsics3.m34266f(noOpReplayBreadcrumbConverterM30042b, "getInstance()");
        this.replayBreadcrumbConverter = noOpReplayBreadcrumbConverterM30042b;
        this.mainLooperHandler = new MainLooperHandler2(null, 1, null);
    }

    /* JADX INFO: renamed from: E0 */
    public static final void m31180E0(ReplayIntegration this$0) throws IOException {
        Intrinsics3.m34267g(this$0, "this$0");
        SentryOptions sentryOptions = this$0.options;
        if (sentryOptions == null) {
            Intrinsics3.m34284x("options");
            sentryOptions = null;
        }
        String str = (String) PersistingScopeObserver.m31593B(sentryOptions, "replay.json", String.class);
        if (str == null) {
            m31186s0(this$0, null, 1, null);
            return;
        }
        SentryId sentryId = new SentryId(str);
        if (Intrinsics3.m34262b(sentryId, SentryId.f35597i)) {
            m31186s0(this$0, null, 1, null);
            return;
        }
        ReplayCache3.Companion companion = ReplayCache3.INSTANCE;
        SentryOptions sentryOptions2 = this$0.options;
        if (sentryOptions2 == null) {
            Intrinsics3.m34284x("options");
            sentryOptions2 = null;
        }
        LastSegmentData lastSegmentDataM31334c = companion.m31334c(sentryOptions2, sentryId, this$0.replayCacheProvider);
        if (lastSegmentDataM31334c == null) {
            m31186s0(this$0, null, 1, null);
            return;
        }
        SentryOptions sentryOptions3 = this$0.options;
        if (sentryOptions3 == null) {
            Intrinsics3.m34284x("options");
            sentryOptions3 = null;
        }
        Object objM31594C = PersistingScopeObserver.m31594C(sentryOptions3, "breadcrumbs.json", List.class, new Breadcrumb.a());
        List<Breadcrumb> list = objM31594C instanceof List ? (List) objM31594C : null;
        CaptureStrategy.Companion companion2 = CaptureStrategy.INSTANCE;
        IHub iHub = this$0.hub;
        SentryOptions sentryOptions4 = this$0.options;
        if (sentryOptions4 == null) {
            Intrinsics3.m34284x("options");
            sentryOptions4 = null;
        }
        CaptureStrategy.c cVarM31286c = companion2.m31286c(iHub, sentryOptions4, lastSegmentDataM31334c.getDuration(), lastSegmentDataM31334c.getTimestamp(), sentryId, lastSegmentDataM31334c.getId(), lastSegmentDataM31334c.getRecorderConfig().getRecordingHeight(), lastSegmentDataM31334c.getRecorderConfig().getRecordingWidth(), lastSegmentDataM31334c.getReplayType(), lastSegmentDataM31334c.getCache(), lastSegmentDataM31334c.getRecorderConfig().getFrameRate(), lastSegmentDataM31334c.getScreenAtStart(), list, new LinkedList<>(lastSegmentDataM31334c.m31216c()));
        if (cVarM31286c instanceof CaptureStrategy.c.Created) {
            Hint hint = HintUtils.m32721e(new C8799a());
            IHub iHub2 = this$0.hub;
            Intrinsics3.m34266f(hint, "hint");
            ((CaptureStrategy.c.Created) cVarM31286c).m31292a(iHub2, hint);
        }
        this$0.m31197p0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R0 */
    public static final void m31183R0(Ref4 screen, IScope it) {
        Intrinsics3.m34267g(screen, "$screen");
        Intrinsics3.m34267g(it, "it");
        String strMo30407v = it.mo30407v();
        screen.f36707e = strMo30407v != null ? Strings2.m9027T0(strMo30407v, CoreConstants.DOT, null, 2, null) : 0;
    }

    /* JADX INFO: renamed from: s0 */
    public static /* synthetic */ void m31186s0(ReplayIntegration replayIntegration, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        replayIntegration.m31197p0(str);
    }

    @Override // io.sentry.android.replay.ScreenshotRecorder2
    /* JADX INFO: renamed from: D */
    public void mo31187D(Bitmap bitmap) {
        Intrinsics3.m34267g(bitmap, "bitmap");
        final Ref4 ref4 = new Ref4();
        IHub iHub = this.hub;
        if (iHub != null) {
            iHub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.replay.k
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    ReplayIntegration.m31183R0(ref4, iScope);
                }
            });
        }
        CaptureStrategy captureStrategy = this.captureStrategy;
        if (captureStrategy != null) {
            captureStrategy.mo31277o(bitmap, new C8801c(bitmap, ref4, this));
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final Random m31188I0() {
        return (Random) this.random.getValue();
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: K, reason: from getter */
    public ReplayBreadcrumbConverter getReplayBreadcrumbConverter() {
        return this.replayBreadcrumbConverter;
    }

    /* JADX INFO: renamed from: P0 */
    public SentryId m31189P0() {
        SentryId sentryIdMo31235i;
        CaptureStrategy captureStrategy = this.captureStrategy;
        if (captureStrategy != null && (sentryIdMo31235i = captureStrategy.mo31235i()) != null) {
            return sentryIdMo31235i;
        }
        SentryId EMPTY_ID = SentryId.f35597i;
        Intrinsics3.m34266f(EMPTY_ID, "EMPTY_ID");
        return EMPTY_ID;
    }

    /* JADX INFO: renamed from: Q0 */
    public final Windows2 m31190Q0() {
        return (Windows2) this.rootViewsSpy.getValue();
    }

    /* JADX INFO: renamed from: S0 */
    public final void m31191S0() {
        if (this.recorder instanceof Windows) {
            CopyOnWriteArrayList<Windows> copyOnWriteArrayListM31346c = m31190Q0().m31346c();
            Recorder recorder = this.recorder;
            Intrinsics3.m34265e(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListM31346c.add((Windows) recorder);
        }
        m31190Q0().m31346c().add(this.gestureRecorder);
    }

    /* JADX INFO: renamed from: T0 */
    public void m31192T0(ReplayBreadcrumbConverter converter) {
        Intrinsics3.m34267g(converter, "converter");
        this.replayBreadcrumbConverter = converter;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m31193U0() {
        if (this.recorder instanceof Windows) {
            CopyOnWriteArrayList<Windows> copyOnWriteArrayListM31346c = m31190Q0().m31346c();
            Recorder recorder = this.recorder;
            Intrinsics3.m34265e(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListM31346c.remove((Windows) recorder);
        }
        m31190Q0().m31346c().remove(this.gestureRecorder);
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: a */
    public void mo30065a() {
        if (this.isEnabled.get() && this.isRecording.get()) {
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.mo31309a();
            }
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                captureStrategy.mo31229a();
            }
        }
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: c */
    public void mo30066c() {
        if (this.isEnabled.get() && this.isRecording.get()) {
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                captureStrategy.mo31230c();
            }
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.mo31310c();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RateLimiter rateLimiterMo30201d;
        if (this.isEnabled.get()) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics3.m34284x("options");
                sentryOptions = null;
            }
            sentryOptions.getConnectionStatusProvider().mo30252d(this);
            IHub iHub = this.hub;
            if (iHub != null && (rateLimiterMo30201d = iHub.mo30201d()) != null) {
                rateLimiterMo30201d.m32632E0(this);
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
    public void mo31194f(MotionEvent event) {
        Intrinsics3.m34267g(event, "event");
        CaptureStrategy captureStrategy = this.captureStrategy;
        if (captureStrategy != null) {
            captureStrategy.mo31232f(event);
        }
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: i */
    public void mo30067i(Boolean isTerminating) {
        if (this.isEnabled.get() && this.isRecording.get()) {
            SentryId sentryId = SentryId.f35597i;
            CaptureStrategy captureStrategy = this.captureStrategy;
            SentryOptions sentryOptions = null;
            if (sentryId.equals(captureStrategy != null ? captureStrategy.mo31235i() : null)) {
                SentryOptions sentryOptions2 = this.options;
                if (sentryOptions2 == null) {
                    Intrinsics3.m34284x("options");
                } else {
                    sentryOptions = sentryOptions2;
                }
                sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                return;
            }
            CaptureStrategy captureStrategy2 = this.captureStrategy;
            if (captureStrategy2 != null) {
                captureStrategy2.mo31276n(Intrinsics3.m34262b(isTerminating, Boolean.TRUE), new C8800b());
            }
            CaptureStrategy captureStrategy3 = this.captureStrategy;
            this.captureStrategy = captureStrategy3 != null ? captureStrategy3.mo31275j() : null;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m31195l0() {
        IHub iHub;
        IHub iHub2;
        RateLimiter rateLimiterMo30201d;
        RateLimiter rateLimiterMo30201d2;
        if (this.captureStrategy instanceof SessionCaptureStrategy) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics3.m34284x("options");
                sentryOptions = null;
            }
            if (sentryOptions.getConnectionStatusProvider().mo30250b() == IConnectionStatusProvider.a.DISCONNECTED || !(((iHub = this.hub) == null || (rateLimiterMo30201d2 = iHub.mo30201d()) == null || !rateLimiterMo30201d2.m32635N(DataCategory.All)) && ((iHub2 = this.hub) == null || (rateLimiterMo30201d = iHub2.mo30201d()) == null || !rateLimiterMo30201d.m32635N(DataCategory.Replay)))) {
                mo30065a();
            }
        }
    }

    @Override // io.sentry.IConnectionStatusProvider.b
    /* JADX INFO: renamed from: n */
    public void mo30253n(IConnectionStatusProvider.a status) {
        Intrinsics3.m34267g(status, "status");
        if (this.captureStrategy instanceof SessionCaptureStrategy) {
            if (status == IConnectionStatusProvider.a.DISCONNECTED) {
                mo30065a();
            } else {
                mo30066c();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        ScreenshotRecorderConfig screenshotRecorderConfigM31398b;
        Intrinsics3.m34267g(newConfig, "newConfig");
        if (this.isEnabled.get() && this.isRecording.get()) {
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.stop();
            }
            Function1<Boolean, ScreenshotRecorderConfig> function1 = this.recorderConfigProvider;
            ScreenshotRecorderConfig screenshotRecorderConfig = null;
            if (function1 == null || (screenshotRecorderConfigM31398b = function1.invoke(Boolean.TRUE)) == null) {
                ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.INSTANCE;
                Context context = this.context;
                SentryOptions sentryOptions = this.options;
                if (sentryOptions == null) {
                    Intrinsics3.m34284x("options");
                    sentryOptions = null;
                }
                SentryReplayOptions sentryReplayOptionsM32916a = sentryOptions.getExperimental().m32916a();
                Intrinsics3.m34266f(sentryReplayOptionsM32916a, "options.experimental.sessionReplay");
                screenshotRecorderConfigM31398b = companion.m31398b(context, sentryReplayOptionsM32916a);
            }
            this.recorderConfig = screenshotRecorderConfigM31398b;
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy != null) {
                if (screenshotRecorderConfigM31398b == null) {
                    Intrinsics3.m34284x("recorderConfig");
                    screenshotRecorderConfigM31398b = null;
                }
                captureStrategy.mo31233g(screenshotRecorderConfigM31398b);
            }
            Recorder recorder2 = this.recorder;
            if (recorder2 != null) {
                ScreenshotRecorderConfig screenshotRecorderConfig2 = this.recorderConfig;
                if (screenshotRecorderConfig2 == null) {
                    Intrinsics3.m34284x("recorderConfig");
                } else {
                    screenshotRecorderConfig = screenshotRecorderConfig2;
                }
                recorder2.mo31311n0(screenshotRecorderConfig);
            }
        }
    }

    @Override // io.sentry.transport.RateLimiter.b
    /* JADX INFO: renamed from: p */
    public void mo31196p(RateLimiter rateLimiter) {
        Intrinsics3.m34267g(rateLimiter, "rateLimiter");
        if (this.captureStrategy instanceof SessionCaptureStrategy) {
            if (rateLimiter.m32635N(DataCategory.All) || rateLimiter.m32635N(DataCategory.Replay)) {
                mo30065a();
            } else {
                mo30066c();
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m31197p0(String unfinishedReplayId) {
        File[] fileArrListFiles;
        SentryOptions sentryOptions = this.options;
        if (sentryOptions == null) {
            Intrinsics3.m34284x("options");
            sentryOptions = null;
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null || (fileArrListFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        Intrinsics3.m34266f(fileArrListFiles, "listFiles()");
        for (File file : fileArrListFiles) {
            String name = file.getName();
            Intrinsics3.m34266f(name, "name");
            if (StringsJVM.m8988K(name, "replay_", false, 2, null)) {
                String string = m31189P0().toString();
                Intrinsics3.m34266f(string, "replayId.toString()");
                if (!Strings2.m9018P(name, string, false, 2, null) && (!(!StringsJVM.m8997y(unfinishedReplayId)) || !Strings2.m9018P(name, unfinishedReplayId, false, 2, null))) {
                    FileUtils.m32714a(file);
                }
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
        ScreenshotRecorderConfig screenshotRecorderConfigM31398b;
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
                    Intrinsics3.m34284x("options");
                } else {
                    sentryOptions3 = sentryOptions5;
                }
                sentryOptions3.getLogger().mo30037c(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                return;
            }
            Random randomM31188I0 = m31188I0();
            SentryOptions sentryOptions6 = this.options;
            if (sentryOptions6 == null) {
                Intrinsics3.m34284x("options");
                sentryOptions6 = null;
            }
            boolean zM31443a = Sampling.m31443a(randomM31188I0, sentryOptions6.getExperimental().m32916a().m32523j());
            if (!zM31443a) {
                SentryOptions sentryOptions7 = this.options;
                if (sentryOptions7 == null) {
                    Intrinsics3.m34284x("options");
                    sentryOptions7 = null;
                }
                if (!sentryOptions7.getExperimental().m32916a().m32528o()) {
                    SentryOptions sentryOptions8 = this.options;
                    if (sentryOptions8 == null) {
                        Intrinsics3.m34284x("options");
                    } else {
                        sentryOptions4 = sentryOptions8;
                    }
                    sentryOptions4.getLogger().mo30037c(SentryLevel.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", new Object[0]);
                    return;
                }
            }
            Function1<Boolean, ScreenshotRecorderConfig> function1 = this.recorderConfigProvider;
            if (function1 == null || (screenshotRecorderConfigM31398b = function1.invoke(Boolean.FALSE)) == null) {
                ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.INSTANCE;
                Context context = this.context;
                SentryOptions sentryOptions9 = this.options;
                if (sentryOptions9 == null) {
                    Intrinsics3.m34284x("options");
                    sentryOptions9 = null;
                }
                SentryReplayOptions sentryReplayOptionsM32916a = sentryOptions9.getExperimental().m32916a();
                Intrinsics3.m34266f(sentryReplayOptionsM32916a, "options.experimental.sessionReplay");
                screenshotRecorderConfigM31398b = companion.m31398b(context, sentryReplayOptionsM32916a);
            }
            this.recorderConfig = screenshotRecorderConfigM31398b;
            Function1<? super Boolean, ? extends CaptureStrategy> function2 = this.replayCaptureStrategyProvider;
            if (function2 == null || (captureStrategyInvoke = function2.invoke(Boolean.valueOf(zM31443a))) == null) {
                if (zM31443a) {
                    SentryOptions sentryOptions10 = this.options;
                    if (sentryOptions10 == null) {
                        Intrinsics3.m34284x("options");
                        sentryOptions2 = null;
                    } else {
                        sentryOptions2 = sentryOptions10;
                    }
                    bufferCaptureStrategy = new SessionCaptureStrategy(sentryOptions2, this.hub, this.dateProvider, null, this.replayCacheProvider, 8, null);
                } else {
                    SentryOptions sentryOptions11 = this.options;
                    if (sentryOptions11 == null) {
                        Intrinsics3.m34284x("options");
                        sentryOptions = null;
                    } else {
                        sentryOptions = sentryOptions11;
                    }
                    bufferCaptureStrategy = new BufferCaptureStrategy(sentryOptions, this.hub, this.dateProvider, m31188I0(), null, this.replayCacheProvider, 16, null);
                }
                captureStrategyInvoke = bufferCaptureStrategy;
            }
            CaptureStrategy captureStrategy = captureStrategyInvoke;
            this.captureStrategy = captureStrategy;
            ScreenshotRecorderConfig screenshotRecorderConfig3 = this.recorderConfig;
            if (screenshotRecorderConfig3 == null) {
                Intrinsics3.m34284x("recorderConfig");
                screenshotRecorderConfig = null;
            } else {
                screenshotRecorderConfig = screenshotRecorderConfig3;
            }
            CaptureStrategy.b.m31290a(captureStrategy, screenshotRecorderConfig, 0, null, null, 14, null);
            Recorder recorder = this.recorder;
            if (recorder != null) {
                ScreenshotRecorderConfig screenshotRecorderConfig4 = this.recorderConfig;
                if (screenshotRecorderConfig4 == null) {
                    Intrinsics3.m34284x("recorderConfig");
                } else {
                    screenshotRecorderConfig2 = screenshotRecorderConfig4;
                }
                recorder.mo31311n0(screenshotRecorderConfig2);
            }
            m31191S0();
        }
    }

    @Override // io.sentry.ReplayController
    public void stop() {
        if (this.isEnabled.get() && this.isRecording.get()) {
            m31193U0();
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.stop();
            }
            GestureRecorder gestureRecorder = this.gestureRecorder;
            if (gestureRecorder != null) {
                gestureRecorder.m31313b();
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
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub hub, SentryOptions options) {
        Recorder windowRecorder;
        GestureRecorder gestureRecorder;
        Intrinsics3.m34267g(hub, "hub");
        Intrinsics3.m34267g(options, "options");
        this.options = options;
        if (!options.getExperimental().m32916a().m32527n() && !options.getExperimental().m32916a().m32528o()) {
            options.getLogger().mo30037c(SentryLevel.INFO, "Session replay is disabled, no sample rate specified", new Object[0]);
            return;
        }
        this.hub = hub;
        InterfaceC10177a<Recorder> interfaceC10177a = this.recorderProvider;
        if (interfaceC10177a == null || (windowRecorder = interfaceC10177a.invoke()) == null) {
            windowRecorder = new WindowRecorder(options, this, this.mainLooperHandler);
        }
        this.recorder = windowRecorder;
        InterfaceC10177a<GestureRecorder> interfaceC10177a2 = this.gestureRecorderProvider;
        if (interfaceC10177a2 == null || (gestureRecorder = interfaceC10177a2.invoke()) == null) {
            gestureRecorder = new GestureRecorder(options, this);
        }
        this.gestureRecorder = gestureRecorder;
        this.isEnabled.set(true);
        options.getConnectionStatusProvider().mo30251c(this);
        RateLimiter rateLimiterMo30201d = hub.mo30201d();
        if (rateLimiterMo30201d != null) {
            rateLimiterMo30201d.m32638p(this);
        }
        try {
            this.context.registerComponentCallbacks(this);
        } catch (Throwable th) {
            options.getLogger().mo30036b(SentryLevel.INFO, "ComponentCallbacks is not available, orientation changes won't be handled by Session replay", th);
        }
        IntegrationUtils.m32738a("Replay");
        SentryIntegrationPackageStorage.m31731c().m31733b("maven:io.sentry:sentry-android-replay", "7.18.0");
        m31198x0();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m31198x0() {
        SentryOptions sentryOptions = this.options;
        SentryOptions sentryOptions2 = null;
        if (sentryOptions == null) {
            Intrinsics3.m34284x("options");
            sentryOptions = null;
        }
        ISentryExecutorService executorService = sentryOptions.getExecutorService();
        Intrinsics3.m34266f(executorService, "options.executorService");
        SentryOptions sentryOptions3 = this.options;
        if (sentryOptions3 == null) {
            Intrinsics3.m34284x("options");
        } else {
            sentryOptions2 = sentryOptions3;
        }
        Executors5.m31423g(executorService, sentryOptions2, "ReplayIntegration.finalize_previous_replay", new Runnable() { // from class: io.sentry.android.replay.j
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ReplayIntegration.m31180E0(this.f34973e);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider) {
        this(Context4.m31416a(context), dateProvider, null, null, null);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(dateProvider, "dateProvider");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
