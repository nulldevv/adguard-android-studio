package io.sentry.android.core;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import io.sentry.Attachment;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.gestures.ViewUtils2;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.android.core.internal.util.ClassUtil2;
import io.sentry.android.core.internal.util.Debouncer;
import io.sentry.internal.viewhierarchy.ViewHierarchyExporter;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.ViewHierarchy;
import io.sentry.protocol.ViewHierarchyNode2;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import io.sentry.util.thread.IMainThreadChecker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewHierarchyEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final SentryAndroidOptions f14584e;

    /* JADX INFO: renamed from: i */
    public final Debouncer f14585i = new Debouncer(AndroidCurrentDateProvider.m16810b(), 2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f14584e = (SentryAndroidOptions) Objects.m18574c(sentryAndroidOptions, "SentryAndroidOptions is required");
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            IntegrationUtils.m18558a("ViewHierarchy");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m16639b(View view, ViewHierarchyNode2 viewHierarchyNode2, List<ViewHierarchyExporter> list) {
        if (view instanceof ViewGroup) {
            Iterator<ViewHierarchyExporter> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().m17628a(viewHierarchyNode2, view)) {
                    return;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = viewGroup.getChildAt(i9);
                if (childAt != null) {
                    ViewHierarchyNode2 viewHierarchyNode2M16643g = m16643g(childAt);
                    arrayList.add(viewHierarchyNode2M16643g);
                    m16639b(childAt, viewHierarchyNode2M16643g, list);
                }
            }
            viewHierarchyNode2.m17763m(arrayList);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m16640c(AtomicReference atomicReference, View view, List list, CountDownLatch countDownLatch, ILogger iLogger) {
        try {
            atomicReference.set(m16642e(view, list));
            countDownLatch.countDown();
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ViewHierarchy m16641d(Activity activity, final List<ViewHierarchyExporter> list, IMainThreadChecker iMainThreadChecker, final ILogger iLogger) {
        if (activity == null) {
            iLogger.mo15857c(SentryLevel.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            iLogger.mo15857c(SentryLevel.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        final View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            iLogger.mo15857c(SentryLevel.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        try {
            if (iMainThreadChecker.mo16812a()) {
                return m16642e(viewPeekDecorView, list);
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final AtomicReference atomicReference = new AtomicReference(null);
            activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.D0
                @Override // java.lang.Runnable
                public final void run() {
                    ViewHierarchyEventProcessor.m16640c(atomicReference, viewPeekDecorView, list, countDownLatch, iLogger);
                }
            });
            if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                return (ViewHierarchy) atomicReference.get();
            }
            return null;
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static ViewHierarchy m16642e(View view, List<ViewHierarchyExporter> list) {
        ArrayList arrayList = new ArrayList(1);
        ViewHierarchy viewHierarchy = new ViewHierarchy("android_view_system", arrayList);
        ViewHierarchyNode2 viewHierarchyNode2M16643g = m16643g(view);
        arrayList.add(viewHierarchyNode2M16643g);
        m16639b(view, viewHierarchyNode2M16643g, list);
        return viewHierarchy;
    }

    /* JADX INFO: renamed from: g */
    public static ViewHierarchyNode2 m16643g(View view) {
        ViewHierarchyNode2 viewHierarchyNode2 = new ViewHierarchyNode2();
        viewHierarchyNode2.m17766p(ClassUtil2.m16816a(view));
        try {
            viewHierarchyNode2.m17765o(ViewUtils2.m16789b(view));
        } catch (Throwable unused) {
        }
        viewHierarchyNode2.m17770t(Double.valueOf(view.getX()));
        viewHierarchyNode2.m17771u(Double.valueOf(view.getY()));
        viewHierarchyNode2.m17769s(Double.valueOf(view.getWidth()));
        viewHierarchyNode2.m17764n(Double.valueOf(view.getHeight()));
        viewHierarchyNode2.m17762l(Double.valueOf(view.getAlpha()));
        int visibility = view.getVisibility();
        if (visibility == 0) {
            viewHierarchyNode2.m17768r("visible");
        } else if (visibility == 4) {
            viewHierarchyNode2.m17768r("invisible");
        } else if (visibility == 8) {
            viewHierarchyNode2.m17768r("gone");
        }
        return viewHierarchyNode2;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        ViewHierarchy viewHierarchyM16641d;
        if (!sentryEvent.m16425y0()) {
            return sentryEvent;
        }
        if (!this.f14584e.isAttachViewHierarchy()) {
            this.f14584e.getLogger().mo15857c(SentryLevel.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
            return sentryEvent;
        }
        if (HintUtils.m18545i(hint)) {
            return sentryEvent;
        }
        boolean zM16821a = this.f14585i.m16821a();
        this.f14584e.getBeforeViewHierarchyCaptureCallback();
        if (!zM16821a && (viewHierarchyM16641d = m16641d(CurrentActivityHolder.m16663c().m16665b(), this.f14584e.getViewHierarchyExporters(), this.f14584e.getMainThreadChecker(), this.f14584e.getLogger())) != null) {
            hint.m15882o(Attachment.m17350c(viewHierarchyM16641d));
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
