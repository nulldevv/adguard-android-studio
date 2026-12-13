package com.adguard.mobile.multikit.common.p300ui.extension;

import android.widget.CompoundButton;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.d, reason: use source file name */
/* JADX INFO: compiled from: CompoundButtonExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Landroid/widget/CompoundButton;", "", "checked", "withoutAnimation", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "Le7/E;", "b", "(Landroid/widget/CompoundButton;ZZLandroid/widget/CompoundButton$OnCheckedChangeListener;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CompoundButtonExtensions {
    /* JADX INFO: renamed from: b */
    public static final void m23978b(final CompoundButton compoundButton, final boolean z9, final boolean z10, final CompoundButton.OnCheckedChangeListener listener) {
        Intrinsics3.m34267g(compoundButton, "<this>");
        Intrinsics3.m34267g(listener, "listener");
        compoundButton.setOnCheckedChangeListener(null);
        compoundButton.post(new Runnable() { // from class: com.adguard.mobile.multikit.common.ui.extension.c
            @Override // java.lang.Runnable
            public final void run() {
                CompoundButtonExtensions.m23980d(compoundButton, z9, z10, listener);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m23979c(CompoundButton compoundButton, boolean z9, boolean z10, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        m23978b(compoundButton, z9, z10, onCheckedChangeListener);
    }

    /* JADX INFO: renamed from: d */
    public static final void m23980d(CompoundButton this_setCheckedQuietly, boolean z9, boolean z10, CompoundButton.OnCheckedChangeListener listener) {
        Intrinsics3.m34267g(this_setCheckedQuietly, "$this_setCheckedQuietly");
        Intrinsics3.m34267g(listener, "$listener");
        this_setCheckedQuietly.setChecked(z9);
        if (z10) {
            this_setCheckedQuietly.jumpDrawablesToCurrentState();
        }
        this_setCheckedQuietly.setOnCheckedChangeListener(listener);
    }
}
