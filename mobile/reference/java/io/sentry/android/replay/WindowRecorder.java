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
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.w, reason: use source file name */
/* JADX INFO: compiled from: WindowRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0002\u0018:B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R0\u0010*\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0&0%j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R#\u00108\u001a\n 4*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b0\u00107¨\u0006;"}, m34209d2 = {"Lio/sentry/android/replay/w;", "Lio/sentry/android/replay/f;", "Lio/sentry/android/replay/d;", "Lio/sentry/q2;", "options", "Lio/sentry/android/replay/r;", "screenshotRecorderCallback", "Lio/sentry/android/replay/util/i;", "mainLooperHandler", "<init>", "(Lio/sentry/q2;Lio/sentry/android/replay/r;Lio/sentry/android/replay/util/i;)V", "Landroid/view/View;", "root", "", "added", "Le7/E;", "f", "(Landroid/view/View;Z)V", "Lio/sentry/android/replay/s;", "recorderConfig", "n0", "(Lio/sentry/android/replay/s;)V", "c", "()V", "a", "stop", "close", "e", "Lio/sentry/q2;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/replay/r;", "j", "Lio/sentry/android/replay/util/i;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "k", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isRecording", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "rootViews", "Lio/sentry/android/replay/q;", "m", "Lio/sentry/android/replay/q;", "recorder", "Ljava/util/concurrent/ScheduledFuture;", "n", "Ljava/util/concurrent/ScheduledFuture;", "capturingTask", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "o", "Le7/g;", "()Ljava/util/concurrent/ScheduledExecutorService;", "capturer", "p", "b", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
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
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lio/sentry/android/replay/w$b;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            Intrinsics3.m34267g(r10, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryWindowRecorder-");
            int i10 = this.cnt;
            this.cnt = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(r10, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.w$c */
    /* JADX INFO: compiled from: WindowRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC10177a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public static final c f35106e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor(new b());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.w$d */
    /* JADX INFO: compiled from: WindowRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "it", "", "a", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<WeakReference<View>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f35107e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(1);
            this.f35107e = view;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference<View> it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(Intrinsics3.m34262b(it.get(), this.f35107e));
        }
    }

    public WindowRecorder(SentryOptions options, ScreenshotRecorder2 screenshotRecorder2, MainLooperHandler2 mainLooperHandler) {
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(mainLooperHandler, "mainLooperHandler");
        this.options = options;
        this.screenshotRecorderCallback = screenshotRecorder2;
        this.mainLooperHandler = mainLooperHandler;
        this.isRecording = new AtomicBoolean(false);
        this.rootViews = new ArrayList<>();
        this.capturer = LazyJVM.m27662b(c.f35106e);
    }

    /* JADX INFO: renamed from: p */
    public static final void m31497p(WindowRecorder this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        ScreenshotRecorder screenshotRecorder = this$0.recorder;
        if (screenshotRecorder != null) {
            screenshotRecorder.m31373h();
        }
    }

    @Override // io.sentry.android.replay.Recorder
    /* JADX INFO: renamed from: a */
    public void mo31309a() {
        ScreenshotRecorder screenshotRecorder = this.recorder;
        if (screenshotRecorder != null) {
            screenshotRecorder.m31382t();
        }
    }

    @Override // io.sentry.android.replay.Recorder
    /* JADX INFO: renamed from: c */
    public void mo31310c() {
        ScreenshotRecorder screenshotRecorder = this.recorder;
        if (screenshotRecorder != null) {
            screenshotRecorder.m31383u();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        stop();
        ScheduledExecutorService capturer = m31498n();
        Intrinsics3.m34266f(capturer, "capturer");
        Executors5.m31420d(capturer, this.options);
    }

    @Override // io.sentry.android.replay.Windows
    /* JADX INFO: renamed from: f */
    public void mo31308f(View root, boolean added) {
        ScreenshotRecorder screenshotRecorder;
        Intrinsics3.m34267g(root, "root");
        if (added) {
            this.rootViews.add(new WeakReference<>(root));
            ScreenshotRecorder screenshotRecorder2 = this.recorder;
            if (screenshotRecorder2 != null) {
                screenshotRecorder2.m31372g(root);
                return;
            }
            return;
        }
        ScreenshotRecorder screenshotRecorder3 = this.recorder;
        if (screenshotRecorder3 != null) {
            screenshotRecorder3.m31384v(root);
        }
        MutableCollections.m28646I(this.rootViews, new d(root));
        WeakReference weakReference = (WeakReference) _Collections.m28227y0(this.rootViews);
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || Intrinsics3.m34262b(root, view) || (screenshotRecorder = this.recorder) == null) {
            return;
        }
        screenshotRecorder.m31372g(view);
    }

    /* JADX INFO: renamed from: n */
    public final ScheduledExecutorService m31498n() {
        return (ScheduledExecutorService) this.capturer.getValue();
    }

    @Override // io.sentry.android.replay.Recorder
    /* JADX INFO: renamed from: n0 */
    public void mo31311n0(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        if (this.isRecording.getAndSet(true)) {
            return;
        }
        this.recorder = new ScreenshotRecorder(recorderConfig, this.options, this.mainLooperHandler, this.screenshotRecorderCallback);
        ScheduledExecutorService capturer = m31498n();
        Intrinsics3.m34266f(capturer, "capturer");
        this.capturingTask = Executors5.m31421e(capturer, this.options, "WindowRecorder.capture", 100L, 1000 / ((long) recorderConfig.getFrameRate()), TimeUnit.MILLISECONDS, new Runnable() { // from class: io.sentry.android.replay.v
            @Override // java.lang.Runnable
            public final void run() {
                WindowRecorder.m31497p(this.f35052e);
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
                screenshotRecorder.m31384v((View) weakReference.get());
            }
        }
        ScreenshotRecorder screenshotRecorder2 = this.recorder;
        if (screenshotRecorder2 != null) {
            screenshotRecorder2.m31374l();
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
