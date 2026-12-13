package p175T3;

import android.content.res.ColorStateList;
import android.widget.TextView;
import androidx.annotation.FontRes;
import androidx.annotation.Px;
import androidx.core.content.res.ResourcesCompat;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T3.c, reason: use source file name */
/* JADX INFO: compiled from: FontStyleExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Landroid/widget/TextView;", "", "textFontResId", "Landroid/content/res/ColorStateList;", "textColor", "", "textSize", "", "textAllCaps", "Lm6/E;", "a", "(Landroid/widget/TextView;ILandroid/content/res/ColorStateList;FZ)V", "c", "(Landroid/widget/TextView;FZ)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class FontStyleExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m6310a(TextView textView, @FontRes int i9, ColorStateList colorStateList, @Px float f9, boolean z9) {
        Intrinsics.m19859f(textView, "<this>");
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        if (i9 != 0) {
            textView.setTypeface(ResourcesCompat.getFont(textView.getContext(), i9));
        }
        m6312c(textView, f9, z9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6311b(TextView textView, int i9, ColorStateList colorStateList, float f9, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = 0;
        }
        if ((i10 & 2) != 0) {
            colorStateList = null;
        }
        if ((i10 & 4) != 0) {
            f9 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        m6310a(textView, i9, colorStateList, f9, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final void m6312c(TextView textView, float f9, boolean z9) {
        if (f9 != 0.0f) {
            textView.setTextSize(0, f9);
        }
        textView.setAllCaps(z9);
    }
}
