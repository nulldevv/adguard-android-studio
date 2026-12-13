package com.adguard.mobile.multikit.common.p300ui.extension;

import androidx.p562lifecycle.LifecycleOwner;
import p014B3.LifecycleOwner2;
import p014B3.ViewLifecycleState;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.j, reason: use source file name */
/* JADX INFO: compiled from: LifecycleOwnerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Landroidx/lifecycle/LifecycleOwner;", "LB3/b;", "LB3/d;", "Lcom/adguard/mobile/multikit/common/lifecycle/ViewLifecycleOwner;", "a", "(Landroidx/lifecycle/LifecycleOwner;)LB3/b;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LifecycleOwnerExtensions2 {
    /* JADX INFO: renamed from: a */
    public static final LifecycleOwner2<ViewLifecycleState> m24001a(LifecycleOwner lifecycleOwner) {
        Intrinsics3.m34267g(lifecycleOwner, "<this>");
        LifecycleOwnerExtensions lifecycleOwnerExtensions = new LifecycleOwnerExtensions();
        lifecycleOwner.getLifecycle().addObserver(lifecycleOwnerExtensions);
        return lifecycleOwnerExtensions;
    }
}
