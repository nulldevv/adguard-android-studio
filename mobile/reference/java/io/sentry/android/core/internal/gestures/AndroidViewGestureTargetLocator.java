package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.ScrollingView;
import io.sentry.android.core.internal.util.ClassUtil2;
import io.sentry.internal.gestures.GestureTargetLocator;
import io.sentry.internal.gestures.UiElement;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidViewGestureTargetLocator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidViewGestureTargetLocator implements GestureTargetLocator {

    /* JADX INFO: renamed from: a */
    public final boolean f34510a;

    /* JADX INFO: renamed from: b */
    public final int[] f34511b = new int[2];

    public AndroidViewGestureTargetLocator(boolean z9) {
        this.f34510a = z9;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m30930c(View view, boolean z9) {
        if (z9) {
            return ScrollingView.class.isAssignableFrom(view.getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m30931d(View view, boolean z9) {
        return (m30930c(view, z9) || AbsListView.class.isAssignableFrom(view.getClass()) || ScrollView.class.isAssignableFrom(view.getClass())) && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m30932e(View view) {
        return view.isClickable() && view.getVisibility() == 0;
    }

    @Override // io.sentry.internal.gestures.GestureTargetLocator
    /* JADX INFO: renamed from: a */
    public UiElement mo30933a(Object obj, float f10, float f11, UiElement.a aVar) {
        if (!(obj instanceof View)) {
            return null;
        }
        View view = (View) obj;
        if (m30935f(view, f10, f11)) {
            if (aVar == UiElement.a.CLICKABLE && m30932e(view)) {
                return m30934b(view);
            }
            if (aVar == UiElement.a.SCROLLABLE && m30931d(view, this.f34510a)) {
                return m30934b(view);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final UiElement m30934b(View view) {
        try {
            return new UiElement(view, ClassUtil2.m30996a(view), ViewUtils2.m30969b(view), null, "old_view_system");
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m30935f(View view, float f10, float f11) {
        view.getLocationOnScreen(this.f34511b);
        int[] iArr = this.f34511b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        return f10 >= ((float) i10) && f10 <= ((float) (i10 + view.getWidth())) && f11 >= ((float) i11) && f11 <= ((float) (i11 + view.getHeight()));
    }
}
