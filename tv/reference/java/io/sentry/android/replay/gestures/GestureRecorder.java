package io.sentry.android.replay.gestures;

import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.Windows;
import io.sentry.android.replay.Windows5;
import io.sentry.android.replay.util.FixedWindowCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p386n6.MutableCollections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.gestures.a, reason: use source file name */
/* JADX INFO: compiled from: GestureRecorder.kt */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred(parameters = 0)
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R0\u0010\u001d\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00190\u0018j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0019`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"Lio/sentry/android/replay/gestures/a;", "Lio/sentry/android/replay/d;", "Lio/sentry/q2;", "options", "Lio/sentry/android/replay/gestures/c;", "touchRecorderCallback", "<init>", "(Lio/sentry/q2;Lio/sentry/android/replay/gestures/c;)V", "Landroid/view/View;", "root", "", "added", "Lm6/E;", "f", "(Landroid/view/View;Z)V", "b", "()V", "a", "(Landroid/view/View;)V", "c", "e", "Lio/sentry/q2;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/replay/gestures/c;", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "rootViews", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class GestureRecorder implements Windows {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final GestureRecorder2 touchRecorderCallback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ArrayList<WeakReference<View>> rootViews;

    /* JADX INFO: renamed from: io.sentry.android.replay.gestures.a$a */
    /* JADX INFO: compiled from: GestureRecorder.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lio/sentry/android/replay/gestures/a$a;", "Lio/sentry/android/replay/util/h;", "Lio/sentry/q2;", "options", "Lio/sentry/android/replay/gestures/c;", "touchRecorderCallback", "Landroid/view/Window$Callback;", "delegate", "<init>", "(Lio/sentry/q2;Lio/sentry/android/replay/gestures/c;Landroid/view/Window$Callback;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/q2;", "j", "Lio/sentry/android/replay/gestures/c;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class a extends FixedWindowCallback {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final SentryOptions options;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final GestureRecorder2 touchRecorderCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SentryOptions options, GestureRecorder2 gestureRecorder2, Window.Callback callback) {
            super(callback);
            Intrinsics.m19859f(options, "options");
            this.options = options;
            this.touchRecorderCallback = gestureRecorder2;
        }

        @Override // io.sentry.android.replay.util.FixedWindowCallback, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent event) {
            if (event != null) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(event);
                Intrinsics.m19858e(motionEventObtainNoHistory, "obtainNoHistory(event)");
                try {
                    GestureRecorder2 gestureRecorder2 = this.touchRecorderCallback;
                    if (gestureRecorder2 != null) {
                        gestureRecorder2.mo17015f(motionEventObtainNoHistory);
                    }
                } catch (Throwable th) {
                    try {
                        this.options.getLogger().mo15856b(SentryLevel.ERROR, "Error dispatching touch event", th);
                    } finally {
                        motionEventObtainNoHistory.recycle();
                    }
                }
            }
            return super.dispatchTouchEvent(event);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.gestures.a$b */
    /* JADX INFO: compiled from: GestureRecorder.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "it", "", "a", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<WeakReference<View>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f15093e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(1);
            this.f15093e = view;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference<View> it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(Intrinsics.m19854a(it.get(), this.f15093e));
        }
    }

    public GestureRecorder(SentryOptions options, GestureRecorder2 touchRecorderCallback) {
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(touchRecorderCallback, "touchRecorderCallback");
        this.options = options;
        this.touchRecorderCallback = touchRecorderCallback;
        this.rootViews = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m17132a(View view) {
        Window windowM17327a = Windows5.m17327a(view);
        if (windowM17327a == null) {
            this.options.getLogger().mo15857c(SentryLevel.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        Window.Callback callback = windowM17327a.getCallback();
        if (callback instanceof a) {
            return;
        }
        windowM17327a.setCallback(new a(this.options, this.touchRecorderCallback, callback));
    }

    /* JADX INFO: renamed from: b */
    public final void m17133b() {
        Iterator<T> it = this.rootViews.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null) {
                Intrinsics.m19858e(view, "get()");
                m17134c(view);
            }
        }
        this.rootViews.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m17134c(View view) {
        Window windowM17327a = Windows5.m17327a(view);
        if (windowM17327a == null) {
            this.options.getLogger().mo15857c(SentryLevel.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
        } else if (windowM17327a.getCallback() instanceof a) {
            Window.Callback callback = windowM17327a.getCallback();
            Intrinsics.m19857d(callback, "null cannot be cast to non-null type io.sentry.android.replay.gestures.GestureRecorder.SentryReplayGestureRecorder");
            windowM17327a.setCallback(((a) callback).f15189e);
        }
    }

    @Override // io.sentry.android.replay.Windows
    /* JADX INFO: renamed from: f */
    public void mo17128f(View root, boolean added) {
        Intrinsics.m19859f(root, "root");
        if (added) {
            this.rootViews.add(new WeakReference<>(root));
            m17132a(root);
        } else {
            m17134c(root);
            MutableCollections.m22347I(this.rootViews, new b(root));
        }
    }
}
