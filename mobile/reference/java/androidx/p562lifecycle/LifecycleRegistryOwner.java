package androidx.p562lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface LifecycleRegistryOwner extends LifecycleOwner {
    @Override // androidx.p562lifecycle.LifecycleOwner
    @NonNull
    LifecycleRegistry getLifecycle();
}
