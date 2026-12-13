package androidx.navigation;

import androidx.p516lifecycle.ViewModelStore;
import ch.qos.logback.core.net.SyslogConstants;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3, reason: use source file name */
/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
public final class NavGraphViewModelLazy8 extends Lambda implements InterfaceC0107a<ViewModelStore> {
    final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazy8(Lazy5<NavBackStackEntry> lazy5) {
        super(0);
        this.$backStackEntry$delegate = lazy5;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p016B6.InterfaceC0107a
    public final ViewModelStore invoke() {
        return NavGraphViewModelLazy.m26440navGraphViewModels$lambda2(this.$backStackEntry$delegate).getViewModelStore();
    }
}
