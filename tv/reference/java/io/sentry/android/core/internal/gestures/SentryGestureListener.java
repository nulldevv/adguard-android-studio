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
/* JADX INFO: loaded from: classes2.dex */
public final class SentryGestureListener implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Activity> f14668a;

    /* JADX INFO: renamed from: b */
    public final IHub f14669b;

    /* JADX INFO: renamed from: c */
    public final SentryAndroidOptions f14670c;

    /* JADX INFO: renamed from: d */
    public UiElement f14671d = null;

    /* JADX INFO: renamed from: e */
    public ITransaction f14672e = null;

    /* JADX INFO: renamed from: f */
    public b f14673f = b.Unknown;

    /* JADX INFO: renamed from: g */
    public final c f14674g = new c(null);

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$a */
    /* JADX INFO: compiled from: SentryGestureListener.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14675a;

        static {
            int[] iArr = new int[b.values().length];
            f14675a = iArr;
            try {
                iArr[b.Click.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14675a[b.Scroll.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14675a[b.Swipe.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14675a[b.Unknown.ordinal()] = 4;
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
        this.f14668a = new WeakReference<>(activity);
        this.f14669b = iHub;
        this.f14670c = sentryAndroidOptions;
    }

    /* JADX INFO: renamed from: j */
    public static String m16760j(b bVar) {
        int i9 = a.f14675a[bVar.ordinal()];
        if (i9 == 1) {
            return "click";
        }
        if (i9 != 2) {
            return i9 != 3 ? EnvironmentCompat.MEDIA_UNKNOWN : "swipe";
        }
        return "scroll";
    }

    /* JADX INFO: renamed from: e */
    public final void m16761e(UiElement uiElement, b bVar, Map<String, Object> map, MotionEvent motionEvent) {
        if (this.f14670c.isEnableUserInteractionBreadcrumbs()) {
            String strM16760j = m16760j(bVar);
            Hint hint = new Hint();
            hint.m15878k("android:motionEvent", motionEvent);
            hint.m15878k("android:view", uiElement.m17619f());
            this.f14669b.mo16024h(Breadcrumb.m17514s(strM16760j, uiElement.m17617d(), uiElement.m17614a(), uiElement.m17618e(), map), hint);
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m16768m(final IScope iScope, final ITransaction iTransaction) {
        iScope.mo16228w(new Scope2.c() { // from class: io.sentry.android.core.internal.gestures.e
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo15895a(ITransaction iTransaction2) {
                this.f14663a.m16766k(iScope, iTransaction, iTransaction2);
            }
        });
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void m16769n(final IScope iScope) {
        iScope.mo16228w(new Scope2.c() { // from class: io.sentry.android.core.internal.gestures.f
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo15895a(ITransaction iTransaction) {
                this.f14666a.m16767l(iScope, iTransaction);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final View m16764h(String str) {
        Activity activity = this.f14668a.get();
        if (activity == null) {
            this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Activity is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Window is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            return decorView;
        }
        this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "DecorView is null in " + str + ". No breadcrumb captured.", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final String m16765i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m16766k(IScope iScope, ITransaction iTransaction, ITransaction iTransaction2) {
        if (iTransaction2 == null) {
            iScope.mo16229x(iTransaction);
        } else {
            this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction.getName());
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m16767l(IScope iScope, ITransaction iTransaction) {
        if (iTransaction == this.f14672e) {
            iScope.mo16210e();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m16770o(MotionEvent motionEvent) {
        View viewM16764h = m16764h("onUp");
        UiElement uiElement = this.f14674g.f14677b;
        if (viewM16764h == null || uiElement == null) {
            return;
        }
        if (this.f14674g.f14676a == b.Unknown) {
            this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
            return;
        }
        m16761e(uiElement, this.f14674g.f14676a, Collections.singletonMap("direction", this.f14674g.m16781i(motionEvent)), motionEvent);
        m16771p(uiElement, this.f14674g.f14676a);
        this.f14674g.m16782j();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        this.f14674g.m16782j();
        this.f14674g.f14678c = motionEvent.getX();
        this.f14674g.f14679d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        this.f14674g.f14676a = b.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        View viewM16764h = m16764h("onScroll");
        if (viewM16764h != null && motionEvent != null && this.f14674g.f14676a == b.Unknown) {
            UiElement uiElementM16788a = ViewUtils2.m16788a(this.f14670c, viewM16764h, motionEvent.getX(), motionEvent.getY(), UiElement.a.SCROLLABLE);
            if (uiElementM16788a == null) {
                this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Scroll target found: " + uiElementM16788a.m17615b(), new Object[0]);
            this.f14674g.m16783k(uiElementM16788a);
            this.f14674g.f14676a = b.Scroll;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        View viewM16764h = m16764h("onSingleTapUp");
        if (viewM16764h != null && motionEvent != null) {
            UiElement uiElementM16788a = ViewUtils2.m16788a(this.f14670c, viewM16764h, motionEvent.getX(), motionEvent.getY(), UiElement.a.CLICKABLE);
            if (uiElementM16788a == null) {
                this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            b bVar = b.Click;
            m16761e(uiElementM16788a, bVar, Collections.emptyMap(), motionEvent);
            m16771p(uiElementM16788a, bVar);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m16771p(UiElement uiElement, b bVar) {
        boolean z9 = bVar == b.Click || !(bVar == this.f14673f && uiElement.equals(this.f14671d));
        if (!this.f14670c.isTracingEnabled() || !this.f14670c.isEnableUserInteractionTracing()) {
            if (z9) {
                TracingUtils.m18611h(this.f14669b);
                this.f14671d = uiElement;
                this.f14673f = bVar;
                return;
            }
            return;
        }
        Activity activity = this.f14668a.get();
        if (activity == null) {
            this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String strM17615b = uiElement.m17615b();
        ITransaction iTransaction = this.f14672e;
        if (iTransaction != null) {
            if (!z9 && !iTransaction.mo15930d()) {
                this.f14670c.getLogger().mo15857c(SentryLevel.DEBUG, "The view with id: " + strM17615b + " already has an ongoing transaction assigned. Rescheduling finish", new Object[0]);
                if (this.f14670c.getIdleTimeout() != null) {
                    this.f14672e.mo15949p();
                    return;
                }
                return;
            }
            m16772q(SpanStatus.OK);
        }
        String str = m16765i(activity) + "." + strM17615b;
        String str2 = "ui.action." + m16760j(bVar);
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.m16441r(true);
        transactionOptions.m16437n(Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
        transactionOptions.m16438o(this.f14670c.getIdleTimeout());
        transactionOptions.m16144d(true);
        final ITransaction iTransactionMo16032q = this.f14669b.mo16032q(new TransactionContext(str, TransactionNameSource.COMPONENT, str2), transactionOptions);
        iTransactionMo16032q.mo15950q().m16088m("auto.ui.gesture_listener." + uiElement.m17616c());
        this.f14669b.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.internal.gestures.d
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                this.f14661a.m16768m(iTransactionMo16032q, iScope);
            }
        });
        this.f14672e = iTransactionMo16032q;
        this.f14671d = uiElement;
        this.f14673f = bVar;
    }

    /* JADX INFO: renamed from: q */
    public void m16772q(SpanStatus spanStatus) {
        ITransaction iTransaction = this.f14672e;
        if (iTransaction != null) {
            if (iTransaction.mo15951r() == null) {
                this.f14672e.mo15938h(spanStatus);
            } else {
                this.f14672e.mo15942j();
            }
        }
        this.f14669b.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.internal.gestures.c
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                this.f14660a.m16769n(iScope);
            }
        });
        this.f14672e = null;
        if (this.f14671d != null) {
            this.f14671d = null;
        }
        this.f14673f = b.Unknown;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$c */
    /* JADX INFO: compiled from: SentryGestureListener.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public b f14676a;

        /* JADX INFO: renamed from: b */
        public UiElement f14677b;

        /* JADX INFO: renamed from: c */
        public float f14678c;

        /* JADX INFO: renamed from: d */
        public float f14679d;

        public c() {
            this.f14676a = b.Unknown;
            this.f14678c = 0.0f;
            this.f14679d = 0.0f;
        }

        /* JADX INFO: renamed from: i */
        public final String m16781i(MotionEvent motionEvent) {
            float x9 = motionEvent.getX() - this.f14678c;
            float y9 = motionEvent.getY() - this.f14679d;
            if (Math.abs(x9) > Math.abs(y9)) {
                return x9 > 0.0f ? "right" : "left";
            }
            return y9 > 0.0f ? "down" : "up";
        }

        /* JADX INFO: renamed from: j */
        public final void m16782j() {
            this.f14677b = null;
            this.f14676a = b.Unknown;
            this.f14678c = 0.0f;
            this.f14679d = 0.0f;
        }

        /* JADX INFO: renamed from: k */
        public final void m16783k(UiElement uiElement) {
            this.f14677b = uiElement;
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
