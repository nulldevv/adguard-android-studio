package p225W4;

import android.content.res.ColorStateList;
import android.widget.TextView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.p, reason: use source file name */
/* JADX INFO: compiled from: ViewExtensionsForState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Landroid/widget/TextView;", "Landroid/content/res/ColorStateList;", "colorState", "", "intArray", "Le7/E;", "a", "(Landroid/widget/TextView;Landroid/content/res/ColorStateList;[I)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ViewExtensionsForState {
    /* JADX INFO: renamed from: a */
    public static final void m13031a(TextView textView, ColorStateList colorStateList, int[] intArray) {
        Intrinsics3.m34267g(textView, "<this>");
        Intrinsics3.m34267g(intArray, "intArray");
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(intArray, 0)) : null;
        Integer num = (numValueOf == null || numValueOf.intValue() != 0) ? numValueOf : null;
        if (num != null) {
            textView.setTextColor(num.intValue());
        }
    }
}
