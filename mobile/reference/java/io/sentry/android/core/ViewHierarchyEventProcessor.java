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

/* JADX INFO: loaded from: classes3.dex */
public final class ViewHierarchyEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final SentryAndroidOptions f34436e;

    /* JADX INFO: renamed from: i */
    public final Debouncer f34437i = new Debouncer(AndroidCurrentDateProvider.m30990b(), 2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f34436e = (SentryAndroidOptions) Objects.m32754c(sentryAndroidOptions, "SentryAndroidOptions is required");
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            IntegrationUtils.m32738a("ViewHierarchy");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m30819b(View view, ViewHierarchyNode2 viewHierarchyNode2, List<ViewHierarchyExporter> list) {
        if (view instanceof ViewGroup) {
            Iterator<ViewHierarchyExporter> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().m31808a(viewHierarchyNode2, view)) {
                    return;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    ViewHierarchyNode2 viewHierarchyNode2M30823g = m30823g(childAt);
                    arrayList.add(viewHierarchyNode2M30823g);
                    m30819b(childAt, viewHierarchyNode2M30823g, list);
                }
            }
            viewHierarchyNode2.m31943m(arrayList);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m30820c(AtomicReference atomicReference, View view, List list, CountDownLatch countDownLatch, ILogger iLogger) {
        try {
            atomicReference.set(m30822e(view, list));
            countDownLatch.countDown();
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ViewHierarchy m30821d(Activity activity, final List<ViewHierarchyExporter> list, IMainThreadChecker iMainThreadChecker, final ILogger iLogger) {
        if (activity == null) {
            iLogger.mo30037c(SentryLevel.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            iLogger.mo30037c(SentryLevel.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        final View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            iLogger.mo30037c(SentryLevel.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        try {
            if (iMainThreadChecker.mo30992a()) {
                return m30822e(viewPeekDecorView, list);
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final AtomicReference atomicReference = new AtomicReference(null);
            activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.D0
                @Override // java.lang.Runnable
                public final void run() {
                    ViewHierarchyEventProcessor.m30820c(atomicReference, viewPeekDecorView, list, countDownLatch, iLogger);
                }
            });
            if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                return (ViewHierarchy) atomicReference.get();
            }
            return null;
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static ViewHierarchy m30822e(View view, List<ViewHierarchyExporter> list) {
        ArrayList arrayList = new ArrayList(1);
        ViewHierarchy viewHierarchy = new ViewHierarchy("android_view_system", arrayList);
        ViewHierarchyNode2 viewHierarchyNode2M30823g = m30823g(view);
        arrayList.add(viewHierarchyNode2M30823g);
        m30819b(view, viewHierarchyNode2M30823g, list);
        return viewHierarchy;
    }

    /* JADX INFO: renamed from: g */
    public static ViewHierarchyNode2 m30823g(View view) {
        ViewHierarchyNode2 viewHierarchyNode2 = new ViewHierarchyNode2();
        viewHierarchyNode2.m31946p(ClassUtil2.m30996a(view));
        try {
            viewHierarchyNode2.m31945o(ViewUtils2.m30969b(view));
        } catch (Throwable unused) {
        }
        viewHierarchyNode2.m31950t(Double.valueOf(view.getX()));
        viewHierarchyNode2.m31951u(Double.valueOf(view.getY()));
        viewHierarchyNode2.m31949s(Double.valueOf(view.getWidth()));
        viewHierarchyNode2.m31944n(Double.valueOf(view.getHeight()));
        viewHierarchyNode2.m31942l(Double.valueOf(view.getAlpha()));
        int visibility = view.getVisibility();
        if (visibility == 0) {
            viewHierarchyNode2.m31948r("visible");
        } else if (visibility == 4) {
            viewHierarchyNode2.m31948r("invisible");
        } else if (visibility == 8) {
            viewHierarchyNode2.m31948r("gone");
        }
        return viewHierarchyNode2;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        ViewHierarchy viewHierarchyM30821d;
        if (!sentryEvent.m30605y0()) {
            return sentryEvent;
        }
        if (!this.f34436e.isAttachViewHierarchy()) {
            this.f34436e.getLogger().mo30037c(SentryLevel.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
            return sentryEvent;
        }
        if (HintUtils.m32725i(hint)) {
            return sentryEvent;
        }
        boolean zM31001a = this.f34437i.m31001a();
        this.f34436e.getBeforeViewHierarchyCaptureCallback();
        if (!zM31001a && (viewHierarchyM30821d = m30821d(CurrentActivityHolder.m30843c().m30845b(), this.f34436e.getViewHierarchyExporters(), this.f34436e.getMainThreadChecker(), this.f34436e.getLogger())) != null) {
            hint.m30062o(Attachment.m31530c(viewHierarchyM30821d));
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
