package com.adguard.mobile.multikit.common.navigation;

import androidx.p516lifecycle.DefaultLifecycleObserver;
import androidx.p516lifecycle.LifecycleOwner;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3, reason: use source file name */
/* JADX INFO: compiled from: FragmentTechnology.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"com/adguard/mobile/multikit/common/navigation/FragmentTechnology$coveredStackOf$3", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lm6/E;", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "onDestroy", "", "bringBack", "a", "(Landroidx/lifecycle/LifecycleOwner;Z)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FragmentTechnology implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ FragmentTechnology2 f10750e;

    /* JADX INFO: renamed from: a */
    public final void m11815a(LifecycleOwner owner, boolean bringBack) {
        owner.getLifecycle().removeObserver(this);
        FragmentTechnology2.m11816a(this.f10750e);
        this.f10750e.getClass();
        if (bringBack) {
            throw null;
        }
    }

    @Override // androidx.p516lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.m19859f(owner, "owner");
        m11815a(owner, false);
    }

    @Override // androidx.p516lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner owner) {
        Intrinsics.m19859f(owner, "owner");
        m11815a(owner, true);
    }
}
