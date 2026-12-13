package p506v3;

import androidx.p562lifecycle.ViewModel;
import androidx.p562lifecycle.ViewModelProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v3.t, reason: use source file name */
/* JADX INFO: compiled from: ViewModelFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lv3/t;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "", "scopeName", "", "getCachedFactory", "<init>", "(Ljava/lang/String;Z)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "a", "Ljava/lang/String;", "b", "Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ViewModelFactory implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String scopeName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean getCachedFactory;

    public ViewModelFactory(String str, boolean z9) {
        this.scopeName = str;
        this.getCachedFactory = z9;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics3.m34267g(modelClass, "modelClass");
        if (this.getCachedFactory) {
            Object objM39272b = DI.f41138a.m39272b(modelClass, this.scopeName);
            Intrinsics3.m34265e(objM39272b, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.ViewModelFactory.create");
            return (T) objM39272b;
        }
        Object objM39273c = DI.f41138a.m39273c(modelClass, this.scopeName);
        Intrinsics3.m34265e(objM39273c, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.ViewModelFactory.create");
        return (T) objM39273c;
    }
}
