package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.core.os.EnvironmentCompat;
import androidx.work.WorkRequest;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope2;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.UiElement;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.TracingUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g, reason: use source file name */
/* JADX INFO: compiled from: SentryGestureListener.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryGestureListener implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Activity> f34520a;

    /* JADX INFO: renamed from: b */
    public final IHub f34521b;

    /* JADX INFO: renamed from: c */
    public final SentryAndroidOptions f34522c;

    /* JADX INFO: renamed from: d */
    public UiElement f34523d = null;

    /* JADX INFO: renamed from: e */
    public ITransaction f34524e = null;

    /* JADX INFO: renamed from: f */
    public b f34525f = b.Unknown;

    /* JADX INFO: renamed from: g */
    public final c f34526g = new c(null);

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$a */
    /* JADX INFO: compiled from: SentryGestureListener.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34527a;

        static {
            int[] iArr = new int[b.values().length];
            f34527a = iArr;
            try {
                iArr[b.Click.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34527a[b.Scroll.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34527a[b.Swipe.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34527a[b.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$b */
    /* JADX INFO: compiled from: SentryGestureListener.java */
    public enum b {
        Click,
        Scroll,
        Swipe,
        Unknown
    }

    public SentryGestureListener(Activity activity, IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
        this.f34520a = new WeakReference<>(activity);
        this.f34521b = iHub;
        this.f34522c = sentryAndroidOptions;
    }

    /* JADX INFO: renamed from: j */
    public static String m30940j(b bVar) {
        int i10 = a.f34527a[bVar.ordinal()];
        if (i10 == 1) {
            return "click";
        }
        if (i10 != 2) {
            return i10 != 3 ? EnvironmentCompat.MEDIA_UNKNOWN : "swipe";
        }
        return "scroll";
    }

    /* JADX INFO: renamed from: e */
    public final void m30941e(UiElement uiElement, b bVar, Map<String, Object> map, MotionEvent motionEvent) {
        if (this.f34522c.isEnableUserInteractionBreadcrumbs()) {
            String strM30940j = m30940j(bVar);
            Hint hint = new Hint();
            hint.m30058k("android:motionEvent", motionEvent);
            hint.m30058k("android:view", uiElement.m31799f());
            this.f34521b.mo30204h(Breadcrumb.m31694s(strM30940j, uiElement.m31797d(), uiElement.m31794a(), uiElement.m31798e(), map), hint);
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m30948m(final IScope iScope, final ITransaction iTransaction) {
        iScope.mo30408w(new Scope2.c() { // from class: io.sentry.android.core.internal.gestures.e
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo30075a(ITransaction iTransaction2) {
                this.f34515a.m30946k(iScope, iTransaction, iTransaction2);
            }
        });
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void m30949n(final IScope iScope) {
        iScope.mo30408w(new Scope2.c() { // from class: io.sentry.android.core.internal.gestures.f
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo30075a(ITransaction iTransaction) {
                this.f34518a.m30947l(iScope, iTransaction);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final View m30944h(String str) {
        Activity activity = this.f34520a.get();
        if (activity == null) {
            this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Activity is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Window is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            return decorView;
        }
        this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "DecorView is null in " + str + ". No breadcrumb captured.", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final String m30945i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m30946k(IScope iScope, ITransaction iTransaction, ITransaction iTransaction2) {
        if (iTransaction2 == null) {
            iScope.mo30409x(iTransaction);
        } else {
            this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction.getName());
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m30947l(IScope iScope, ITransaction iTransaction) {
        if (iTransaction == this.f34524e) {
            iScope.mo30390e();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m30950o(MotionEvent motionEvent) {
        View viewM30944h = m30944h("onUp");
        UiElement uiElement = this.f34526g.f34529b;
        if (viewM30944h == null || uiElement == null) {
            return;
        }
        if (this.f34526g.f34528a == b.Unknown) {
            this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
            return;
        }
        m30941e(uiElement, this.f34526g.f34528a, Collections.singletonMap("direction", this.f34526g.m30961i(motionEvent)), motionEvent);
        m30951p(uiElement, this.f34526g.f34528a);
        this.f34526g.m30962j();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        this.f34526g.m30962j();
        this.f34526g.f34530c = motionEvent.getX();
        this.f34526g.f34531d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f34526g.f34528a = b.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        View viewM30944h = m30944h("onScroll");
        if (viewM30944h != null && motionEvent != null && this.f34526g.f34528a == b.Unknown) {
            UiElement uiElementM30968a = ViewUtils2.m30968a(this.f34522c, viewM30944h, motionEvent.getX(), motionEvent.getY(), UiElement.a.SCROLLABLE);
            if (uiElementM30968a == null) {
                this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Scroll target found: " + uiElementM30968a.m31795b(), new Object[0]);
            this.f34526g.m30963k(uiElementM30968a);
            this.f34526g.f34528a = b.Scroll;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        View viewM30944h = m30944h("onSingleTapUp");
        if (viewM30944h != null && motionEvent != null) {
            UiElement uiElementM30968a = ViewUtils2.m30968a(this.f34522c, viewM30944h, motionEvent.getX(), motionEvent.getY(), UiElement.a.CLICKABLE);
            if (uiElementM30968a == null) {
                this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            b bVar = b.Click;
            m30941e(uiElementM30968a, bVar, Collections.emptyMap(), motionEvent);
            m30951p(uiElementM30968a, bVar);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m30951p(UiElement uiElement, b bVar) {
        boolean z9 = bVar == b.Click || !(bVar == this.f34525f && uiElement.equals(this.f34523d));
        if (!this.f34522c.isTracingEnabled() || !this.f34522c.isEnableUserInteractionTracing()) {
            if (z9) {
                TracingUtils.m32791h(this.f34521b);
                this.f34523d = uiElement;
                this.f34525f = bVar;
                return;
            }
            return;
        }
        Activity activity = this.f34520a.get();
        if (activity == null) {
            this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String strM31795b = uiElement.m31795b();
        ITransaction iTransaction = this.f34524e;
        if (iTransaction != null) {
            if (!z9 && !iTransaction.mo30110d()) {
                this.f34522c.getLogger().mo30037c(SentryLevel.DEBUG, "The view with id: " + strM31795b + " already has an ongoing transaction assigned. Rescheduling finish", new Object[0]);
                if (this.f34522c.getIdleTimeout() != null) {
                    this.f34524e.mo30129p();
                    return;
                }
                return;
            }
            m30952q(SpanStatus.OK);
        }
        String str = m30945i(activity) + "." + strM31795b;
        String str2 = "ui.action." + m30940j(bVar);
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.m30621r(true);
        transactionOptions.m30617n(Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
        transactionOptions.m30618o(this.f34522c.getIdleTimeout());
        transactionOptions.m30324d(true);
        final ITransaction iTransactionMo30212q = this.f34521b.mo30212q(new TransactionContext(str, TransactionNameSource.COMPONENT, str2), transactionOptions);
        iTransactionMo30212q.mo30130q().m30268m("auto.ui.gesture_listener." + uiElement.m31796c());
        this.f34521b.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.internal.gestures.d
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                this.f34513a.m30948m(iTransactionMo30212q, iScope);
            }
        });
        this.f34524e = iTransactionMo30212q;
        this.f34523d = uiElement;
        this.f34525f = bVar;
    }

    /* JADX INFO: renamed from: q */
    public void m30952q(SpanStatus spanStatus) {
        ITransaction iTransaction = this.f34524e;
        if (iTransaction != null) {
            if (iTransaction.mo30131r() == null) {
                this.f34524e.mo30118h(spanStatus);
            } else {
                this.f34524e.mo30122j();
            }
        }
        this.f34521b.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.internal.gestures.c
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                this.f34512a.m30949n(iScope);
            }
        });
        this.f34524e = null;
        if (this.f34523d != null) {
            this.f34523d = null;
        }
        this.f34525f = b.Unknown;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$c */
    /* JADX INFO: compiled from: SentryGestureListener.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public b f34528a;

        /* JADX INFO: renamed from: b */
        public UiElement f34529b;

        /* JADX INFO: renamed from: c */
        public float f34530c;

        /* JADX INFO: renamed from: d */
        public float f34531d;

        public c() {
            this.f34528a = b.Unknown;
            this.f34530c = 0.0f;
            this.f34531d = 0.0f;
        }

        /* JADX INFO: renamed from: i */
        public final String m30961i(MotionEvent motionEvent) {
            float x9 = motionEvent.getX() - this.f34530c;
            float y9 = motionEvent.getY() - this.f34531d;
            if (Math.abs(x9) > Math.abs(y9)) {
                return x9 > 0.0f ? "right" : "left";
            }
            return y9 > 0.0f ? "down" : "up";
        }

        /* JADX INFO: renamed from: j */
        public final void m30962j() {
            this.f34529b = null;
            this.f34528a = b.Unknown;
            this.f34530c = 0.0f;
            this.f34531d = 0.0f;
        }

        /* JADX INFO: renamed from: k */
        public final void m30963k(UiElement uiElement) {
            this.f34529b = uiElement;
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
