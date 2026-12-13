package io.sentry.android.replay;

import android.annotation.TargetApi;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.Executors5;
import io.sentry.android.replay.util.MainLooperHandler2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.MutableCollections;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.w, reason: use source file name */
/* JADX INFO: compiled from: WindowRecorder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0002\u0018:B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R0\u0010*\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0&0%j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R#\u00108\u001a\n 4*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b,\u00107¨\u0006;"}, m19802d2 = {"Lio/sentry/android/replay/w;", "Lio/sentry/android/replay/f;", "Lio/sentry/android/replay/d;", "Lio/sentry/q2;", "options", "Lio/sentry/android/replay/r;", "screenshotRecorderCallback", "Lio/sentry/android/replay/util/i;", "mainLooperHandler", "<init>", "(Lio/sentry/q2;Lio/sentry/android/replay/r;Lio/sentry/android/replay/util/i;)V", "Landroid/view/View;", "root", "", "added", "Lm6/E;", "f", "(Landroid/view/View;Z)V", "Lio/sentry/android/replay/s;", "recorderConfig", "m0", "(Lio/sentry/android/replay/s;)V", "c", "()V", "a", "stop", "close", "e", "Lio/sentry/q2;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/replay/r;", "j", "Lio/sentry/android/replay/util/i;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "k", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isRecording", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "rootViews", "Lio/sentry/android/replay/q;", "m", "Lio/sentry/android/replay/q;", "recorder", "Ljava/util/concurrent/ScheduledFuture;", "n", "Ljava/util/concurrent/ScheduledFuture;", "capturingTask", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "o", "Lm6/g;", "()Ljava/util/concurrent/ScheduledExecutorService;", "capturer", "p", "b", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
@TargetApi(26)
public final class WindowRecorder implements Recorder, Windows {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ScreenshotRecorder2 screenshotRecorderCallback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MainLooperHandler2 mainLooperHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AtomicBoolean isRecording;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ArrayList<WeakReference<View>> rootViews;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ScreenshotRecorder recorder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ScheduledFuture<?> capturingTask;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 capturer;

    /* JADX INFO: renamed from: io.sentry.android.replay.w$b */
    /* JADX INFO: compiled from: WindowRecorder.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lio/sentry/android/replay/w$b;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r9) {
            Intrinsics.m19859f(r9, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryWindowRecorder-");
            int i9 = this.cnt;
            this.cnt = i9 + 1;
            sb.append(i9);
            Thread thread = new Thread(r9, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.w$c */
    /* JADX INFO: compiled from: WindowRecorder.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC0107a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public static final c f15254e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor(new b());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.w$d */
    /* JADX INFO: compiled from: WindowRecorder.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "it", "", "a", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<WeakReference<View>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f15255e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(1);
            this.f15255e = view;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference<View> it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(Intrinsics.m19854a(it.get(), this.f15255e));
        }
    }

    public WindowRecorder(SentryOptions options, ScreenshotRecorder2 screenshotRecorder2, MainLooperHandler2 mainLooperHandler) {
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(mainLooperHandler, "mainLooperHandler");
        this.options = options;
        this.screenshotRecorderCallback = screenshotRecorder2;
        this.mainLooperHandler = mainLooperHandler;
        this.isRecording = new AtomicBoolean(false);
        this.rootViews = new ArrayList<>();
        this.capturer = LazyJVM.m21605a(c.f15254e);
    }

    /* JADX INFO: renamed from: o */
    public static final void m17317o(WindowRecorder this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        ScreenshotRecorder screenshotRecorder = this$0.recorder;
        if (screenshotRecorder != null) {
            screenshotRecorder.m17193h();
        }
    }

    @Override // io.sentry.android.replay.Recorder
    /* JADX INFO: renamed from: a */
    public void mo17129a() {
        ScreenshotRecorder screenshotRecorder = this.recorder;
        if (screenshotRecorder != null) {
            screenshotRecorder.m17202t();
        }
    }

    @Override // io.sentry.android.replay.Recorder
    /* JADX INFO: renamed from: c */
    public void mo17130c() {
        ScreenshotRecorder screenshotRecorder = this.recorder;
        if (screenshotRecorder != null) {
            screenshotRecorder.m17203u();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        stop();
        ScheduledExecutorService capturer = m17318m();
        Intrinsics.m19858e(capturer, "capturer");
        Executors5.m17240d(capturer, this.options);
    }

    @Override // io.sentry.android.replay.Windows
    /* JADX INFO: renamed from: f */
    public void mo17128f(View root, boolean added) {
        ScreenshotRecorder screenshotRecorder;
        Intrinsics.m19859f(root, "root");
        if (added) {
            this.rootViews.add(new WeakReference<>(root));
            ScreenshotRecorder screenshotRecorder2 = this.recorder;
            if (screenshotRecorder2 != null) {
                screenshotRecorder2.m17192g(root);
                return;
            }
            return;
        }
        ScreenshotRecorder screenshotRecorder3 = this.recorder;
        if (screenshotRecorder3 != null) {
            screenshotRecorder3.m17204v(root);
        }
        MutableCollections.m22347I(this.rootViews, new d(root));
        WeakReference weakReference = (WeakReference) _Collections.m21936z0(this.rootViews);
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || Intrinsics.m19854a(root, view) || (screenshotRecorder = this.recorder) == null) {
            return;
        }
        screenshotRecorder.m17192g(view);
    }

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService m17318m() {
        return (ScheduledExecutorService) this.capturer.getValue();
    }

    @Override // io.sentry.android.replay.Recorder
    /* JADX INFO: renamed from: m0 */
    public void mo17131m0(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        if (this.isRecording.getAndSet(true)) {
            return;
        }
        this.recorder = new ScreenshotRecorder(recorderConfig, this.options, this.mainLooperHandler, this.screenshotRecorderCallback);
        ScheduledExecutorService capturer = m17318m();
        Intrinsics.m19858e(capturer, "capturer");
        this.capturingTask = Executors5.m17241e(capturer, this.options, "WindowRecorder.capture", 100L, 1000 / ((long) recorderConfig.getFrameRate()), TimeUnit.MILLISECONDS, new Runnable() { // from class: io.sentry.android.replay.v
            @Override // java.lang.Runnable
            public final void run() {
                WindowRecorder.m17317o(this.f15200e);
            }
        });
    }

    @Override // io.sentry.android.replay.Recorder
    public void stop() {
        Iterator<T> it = this.rootViews.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            ScreenshotRecorder screenshotRecorder = this.recorder;
            if (screenshotRecorder != null) {
                screenshotRecorder.m17204v((View) weakReference.get());
            }
        }
        ScreenshotRecorder screenshotRecorder2 = this.recorder;
        if (screenshotRecorder2 != null) {
            screenshotRecorder2.m17194l();
        }
        this.rootViews.clear();
        this.recorder = null;
        ScheduledFuture<?> scheduledFuture = this.capturingTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.capturingTask = null;
        this.isRecording.set(false);
    }
}
