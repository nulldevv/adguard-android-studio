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
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidViewGestureTargetLocator implements GestureTargetLocator {

    /* JADX INFO: renamed from: a */
    public final boolean f14658a;

    /* JADX INFO: renamed from: b */
    public final int[] f14659b = new int[2];

    public AndroidViewGestureTargetLocator(boolean z9) {
        this.f14658a = z9;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16750c(View view, boolean z9) {
        if (z9) {
            return ScrollingView.class.isAssignableFrom(view.getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m16751d(View view, boolean z9) {
        return (m16750c(view, z9) || AbsListView.class.isAssignableFrom(view.getClass()) || ScrollView.class.isAssignableFrom(view.getClass())) && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m16752e(View view) {
        return view.isClickable() && view.getVisibility() == 0;
    }

    @Override // io.sentry.internal.gestures.GestureTargetLocator
    /* JADX INFO: renamed from: a */
    public UiElement mo16753a(Object obj, float f9, float f10, UiElement.a aVar) {
        if (!(obj instanceof View)) {
            return null;
        }
        View view = (View) obj;
        if (m16755f(view, f9, f10)) {
            if (aVar == UiElement.a.CLICKABLE && m16752e(view)) {
                return m16754b(view);
            }
            if (aVar == UiElement.a.SCROLLABLE && m16751d(view, this.f14658a)) {
                return m16754b(view);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final UiElement m16754b(View view) {
        try {
            return new UiElement(view, ClassUtil2.m16816a(view), ViewUtils2.m16789b(view), null, "old_view_system");
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m16755f(View view, float f9, float f10) {
        view.getLocationOnScreen(this.f14659b);
        int[] iArr = this.f14659b;
        int i9 = iArr[0];
        int i10 = iArr[1];
        return f9 >= ((float) i9) && f9 <= ((float) (i9 + view.getWidth())) && f10 >= ((float) i10) && f10 <= ((float) (i10 + view.getHeight()));
    }
}
