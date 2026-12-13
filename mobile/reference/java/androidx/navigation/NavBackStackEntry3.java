package androidx.navigation;

import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavBackStackEntry$savedStateHandle$2, reason: use source file name */
/* JADX INFO: compiled from: NavBackStackEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/SavedStateHandle;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class NavBackStackEntry3 extends Lambda implements InterfaceC10177a<SavedStateHandle> {
    final /* synthetic */ NavBackStackEntry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry3(NavBackStackEntry navBackStackEntry) {
        super(0);
        this.this$0 = navBackStackEntry;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p488t7.InterfaceC10177a
    public final SavedStateHandle invoke() {
        if (!this.this$0.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.this$0.getLifecycle().getState() != Lifecycle.State.DESTROYED) {
            return ((NavBackStackEntry.SavedStateViewModel) new ViewModelProvider(this.this$0, new NavBackStackEntry.NavResultSavedStateFactory(this.this$0)).get(NavBackStackEntry.SavedStateViewModel.class)).getHandle();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
    }
}
