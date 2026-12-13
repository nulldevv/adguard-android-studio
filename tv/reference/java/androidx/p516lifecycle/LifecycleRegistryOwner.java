package androidx.p516lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface LifecycleRegistryOwner extends LifecycleOwner {
    @Override // androidx.p516lifecycle.LifecycleOwner
    @NonNull
    LifecycleRegistry getLifecycle();
}
