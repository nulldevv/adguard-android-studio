package io.sentry.android.replay.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.SentryOptions;
import io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.List;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.p, reason: use source file name */
/* JADX INFO: compiled from: Views.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u00020\t*\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015*\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0012*\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001d\u001a\u00020\u0012*\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"Landroid/view/View;", "Lio/sentry/android/replay/viewhierarchy/b;", "parentNode", "Lio/sentry/q2;", "options", "Le7/E;", "f", "(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)V", "Le7/n;", "", "Landroid/graphics/Rect;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;)Le7/n;", "Landroid/graphics/drawable/Drawable;", "c", "(Landroid/graphics/drawable/Drawable;)Z", "Lio/sentry/android/replay/util/o;", "globalRect", "", "paddingLeft", "paddingTop", "", "b", "(Lio/sentry/android/replay/util/o;Landroid/graphics/Rect;II)Ljava/util/List;", "e", "(I)I", "Landroid/widget/TextView;", "a", "(Landroid/widget/TextView;)I", "totalPaddingTopSafe", "sentry-android-replay_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Views2 {
    /* JADX INFO: renamed from: a */
    public static final int m31446a(TextView textView) {
        Intrinsics3.m34267g(textView, "<this>");
        try {
            return textView.getTotalPaddingTop();
        } catch (NullPointerException unused) {
            return textView.getExtendedPaddingTop();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List<Rect> m31447b(TextLayout textLayout, Rect globalRect, int i10, int i11) {
        Intrinsics3.m34267g(globalRect, "globalRect");
        if (textLayout == null) {
            return CollectionsJVM.m28616e(globalRect);
        }
        ArrayList arrayList = new ArrayList();
        int iMo31412e = textLayout.mo31412e();
        for (int i12 = 0; i12 < iMo31412e; i12++) {
            int iMo31409b = (int) textLayout.mo31409b(i12, textLayout.mo31411d(i12));
            int iMo31415h = textLayout.mo31415h(i12);
            int iMo31414g = textLayout.mo31414g(i12);
            int iMo31409b2 = (int) textLayout.mo31409b(i12, (iMo31414g - iMo31415h) + (iMo31415h > 0 ? 1 : 0));
            if (iMo31409b2 == 0 && iMo31414g > 0) {
                iMo31409b2 = ((int) textLayout.mo31409b(i12, iMo31414g - 1)) + 1;
            }
            int iMo31408a = textLayout.mo31408a(i12);
            int iMo31410c = textLayout.mo31410c(i12);
            Rect rect = new Rect();
            int i13 = globalRect.left + i10 + iMo31409b;
            rect.left = i13;
            rect.right = i13 + (iMo31409b2 - iMo31409b);
            int i14 = globalRect.top + i11 + iMo31408a;
            rect.top = i14;
            rect.bottom = i14 + (iMo31410c - iMo31408a);
            arrayList.add(rect);
        }
        return arrayList;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    @TargetApi(21)
    /* JADX INFO: renamed from: c */
    public static final boolean m31448c(Drawable drawable) {
        if ((drawable instanceof InsetDrawable) || (drawable instanceof ColorDrawable) || (drawable instanceof VectorDrawable) || (drawable instanceof GradientDrawable)) {
            return false;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return true;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        return bitmap != null && !bitmap.isRecycled() && bitmap.getHeight() > 10 && bitmap.getWidth() > 10;
    }

    /* JADX INFO: renamed from: d */
    public static final Tuples<Boolean, Rect> m31449d(View view) {
        Intrinsics3.m34267g(view, "<this>");
        if (!view.isAttachedToWindow()) {
            return Tuples3.m27680a(Boolean.FALSE, null);
        }
        if (view.getWindowVisibility() != 0) {
            return Tuples3.m27680a(Boolean.FALSE, null);
        }
        Object parent = view;
        while (parent instanceof View) {
            float transitionAlpha = Build.VERSION.SDK_INT >= 29 ? ((View) parent).getTransitionAlpha() : 1.0f;
            View view2 = (View) parent;
            if (view2.getAlpha() <= 0.0f || transitionAlpha <= 0.0f || view2.getVisibility() != 0) {
                return Tuples3.m27680a(Boolean.FALSE, null);
            }
            parent = view2.getParent();
        }
        Rect rect = new Rect();
        return Tuples3.m27680a(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
    }

    /* JADX INFO: renamed from: e */
    public static final int m31450e(int i10) {
        return i10 | ViewCompat.MEASURED_STATE_MASK;
    }

    /* JADX INFO: renamed from: f */
    public static final void m31451f(View view, ViewHierarchyNode parentNode, SentryOptions options) {
        Intrinsics3.m34267g(view, "<this>");
        Intrinsics3.m34267g(parentNode, "parentNode");
        Intrinsics3.m34267g(options, "options");
        if ((view instanceof ViewGroup) && !ComposeViewHierarchyNode.f35076a.m31475b(view, parentNode, options)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    ViewHierarchyNode viewHierarchyNodeM31487a = ViewHierarchyNode.INSTANCE.m31487a(childAt, parentNode, viewGroup.indexOfChild(childAt), options);
                    arrayList.add(viewHierarchyNodeM31487a);
                    m31451f(childAt, viewHierarchyNodeM31487a, options);
                }
            }
            parentNode.m31484f(arrayList);
        }
    }
}
