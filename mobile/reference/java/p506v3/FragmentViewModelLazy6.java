package p506v3;

import androidx.p562lifecycle.ViewModelStoreOwner;
import ch.qos.logback.core.net.SyslogConstants;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v3.o, reason: use source file name */
/* JADX INFO: compiled from: FragmentViewModelLazy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStoreOwner;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
public final class FragmentViewModelLazy6 extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC10177a f41174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazy6(InterfaceC10177a interfaceC10177a) {
        super(0);
        this.f41174e = interfaceC10177a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p488t7.InterfaceC10177a
    public final ViewModelStoreOwner invoke() {
        return (ViewModelStoreOwner) this.f41174e.invoke();
    }
}
