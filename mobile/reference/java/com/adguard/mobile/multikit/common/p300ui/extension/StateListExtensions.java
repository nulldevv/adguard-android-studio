package com.adguard.mobile.multikit.common.p300ui.extension;

import android.R;
import android.content.res.ColorStateList;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.n, reason: use source file name */
/* JADX INFO: compiled from: StateListExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Landroid/content/res/ColorStateList;", "", "intArrayChecked", "intArrayUnchecked", "a", "(Landroid/content/res/ColorStateList;[I[I)Landroid/content/res/ColorStateList;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StateListExtensions {
    /* JADX INFO: renamed from: a */
    public static final ColorStateList m24007a(ColorStateList colorStateList, int[] intArrayChecked, int[] intArrayUnchecked) {
        Intrinsics3.m34267g(colorStateList, "<this>");
        Intrinsics3.m34267g(intArrayChecked, "intArrayChecked");
        Intrinsics3.m34267g(intArrayUnchecked, "intArrayUnchecked");
        if (!AndroidVersion.f36465a.m33748e()) {
            return colorStateList;
        }
        int colorForState = colorStateList.getColorForState(intArrayChecked, 0);
        int colorForState2 = colorStateList.getColorForState(intArrayUnchecked, 0);
        return (colorForState == 0 || colorForState2 == 0) ? colorStateList : new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{colorForState, colorForState2});
    }
}
