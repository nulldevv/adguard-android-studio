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
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.p, reason: use source file name */
/* JADX INFO: compiled from: Views.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u00020\t*\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015*\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0012*\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001d\u001a\u00020\u0012*\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"Landroid/view/View;", "Lio/sentry/android/replay/viewhierarchy/b;", "parentNode", "Lio/sentry/q2;", "options", "Lm6/E;", "f", "(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)V", "Lm6/n;", "", "Landroid/graphics/Rect;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;)Lm6/n;", "Landroid/graphics/drawable/Drawable;", "c", "(Landroid/graphics/drawable/Drawable;)Z", "Lio/sentry/android/replay/util/o;", "globalRect", "", "paddingLeft", "paddingTop", "", "b", "(Lio/sentry/android/replay/util/o;Landroid/graphics/Rect;II)Ljava/util/List;", "e", "(I)I", "Landroid/widget/TextView;", "a", "(Landroid/widget/TextView;)I", "totalPaddingTopSafe", "sentry-android-replay_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Views2 {
    /* JADX INFO: renamed from: a */
    public static final int m17266a(TextView textView) {
        Intrinsics.m19859f(textView, "<this>");
        try {
            return textView.getTotalPaddingTop();
        } catch (NullPointerException unused) {
            return textView.getExtendedPaddingTop();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List<Rect> m17267b(TextLayout textLayout, Rect globalRect, int i9, int i10) {
        Intrinsics.m19859f(globalRect, "globalRect");
        if (textLayout == null) {
            return CollectionsJVM.m22317e(globalRect);
        }
        ArrayList arrayList = new ArrayList();
        int iMo17232e = textLayout.mo17232e();
        for (int i11 = 0; i11 < iMo17232e; i11++) {
            int iMo17229b = (int) textLayout.mo17229b(i11, textLayout.mo17231d(i11));
            int iMo17235h = textLayout.mo17235h(i11);
            int iMo17234g = textLayout.mo17234g(i11);
            int iMo17229b2 = (int) textLayout.mo17229b(i11, (iMo17234g - iMo17235h) + (iMo17235h > 0 ? 1 : 0));
            if (iMo17229b2 == 0 && iMo17234g > 0) {
                iMo17229b2 = ((int) textLayout.mo17229b(i11, iMo17234g - 1)) + 1;
            }
            int iMo17228a = textLayout.mo17228a(i11);
            int iMo17230c = textLayout.mo17230c(i11);
            Rect rect = new Rect();
            int i12 = globalRect.left + i9 + iMo17229b;
            rect.left = i12;
            rect.right = i12 + (iMo17229b2 - iMo17229b);
            int i13 = globalRect.top + i10 + iMo17228a;
            rect.top = i13;
            rect.bottom = i13 + (iMo17230c - iMo17228a);
            arrayList.add(rect);
        }
        return arrayList;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    @TargetApi(21)
    /* JADX INFO: renamed from: c */
    public static final boolean m17268c(Drawable drawable) {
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
    public static final Tuples<Boolean, Rect> m17269d(View view) {
        Intrinsics.m19859f(view, "<this>");
        if (!view.isAttachedToWindow()) {
            return Tuples3.m21624a(Boolean.FALSE, null);
        }
        if (view.getWindowVisibility() != 0) {
            return Tuples3.m21624a(Boolean.FALSE, null);
        }
        Object parent = view;
        while (parent instanceof View) {
            float transitionAlpha = Build.VERSION.SDK_INT >= 29 ? ((View) parent).getTransitionAlpha() : 1.0f;
            View view2 = (View) parent;
            if (view2.getAlpha() <= 0.0f || transitionAlpha <= 0.0f || view2.getVisibility() != 0) {
                return Tuples3.m21624a(Boolean.FALSE, null);
            }
            parent = view2.getParent();
        }
        Rect rect = new Rect();
        return Tuples3.m21624a(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
    }

    /* JADX INFO: renamed from: e */
    public static final int m17270e(int i9) {
        return i9 | ViewCompat.MEASURED_STATE_MASK;
    }

    /* JADX INFO: renamed from: f */
    public static final void m17271f(View view, ViewHierarchyNode parentNode, SentryOptions options) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(parentNode, "parentNode");
        Intrinsics.m19859f(options, "options");
        if ((view instanceof ViewGroup) && !ComposeViewHierarchyNode.f15224a.m17295b(view, parentNode, options)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = viewGroup.getChildAt(i9);
                if (childAt != null) {
                    ViewHierarchyNode viewHierarchyNodeM17307a = ViewHierarchyNode.INSTANCE.m17307a(childAt, parentNode, viewGroup.indexOfChild(childAt), options);
                    arrayList.add(viewHierarchyNodeM17307a);
                    m17271f(childAt, viewHierarchyNodeM17307a, options);
                }
            }
            parentNode.m17304f(arrayList);
        }
    }
}
