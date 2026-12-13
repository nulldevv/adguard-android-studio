package p225W4;

import android.content.res.ColorStateList;
import android.widget.TextView;
import androidx.annotation.FontRes;
import androidx.annotation.Px;
import androidx.core.content.res.ResourcesCompat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.d, reason: use source file name */
/* JADX INFO: compiled from: FontStyleExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Landroid/widget/TextView;", "", "textFontResId", "Landroid/content/res/ColorStateList;", "textColor", "", "textSize", "", "textAllCaps", "Le7/E;", "a", "(Landroid/widget/TextView;ILandroid/content/res/ColorStateList;FZ)V", "c", "(Landroid/widget/TextView;FZ)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FontStyleExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m12996a(TextView textView, @FontRes int i10, ColorStateList colorStateList, @Px float f10, boolean z9) {
        Intrinsics3.m34267g(textView, "<this>");
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        if (i10 != 0) {
            textView.setTypeface(ResourcesCompat.getFont(textView.getContext(), i10));
        }
        m12998c(textView, f10, z9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m12997b(TextView textView, int i10, ColorStateList colorStateList, float f10, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            colorStateList = null;
        }
        if ((i11 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        m12996a(textView, i10, colorStateList, f10, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final void m12998c(TextView textView, float f10, boolean z9) {
        if (f10 != 0.0f) {
            textView.setTextSize(0, f10);
        }
        textView.setAllCaps(z9);
    }
}
