package p492y2;

import androidx.p515activity.ComponentActivity;
import androidx.p516lifecycle.ViewModelStore;
import ch.qos.logback.core.net.SyslogConstants;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y2.a, reason: use source file name */
/* JADX INFO: compiled from: ActivityViewModelLazy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$3"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
public final class ActivityViewModelLazy4 extends Lambda implements InterfaceC0107a<ViewModelStore> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ComponentActivity f21780e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityViewModelLazy4(ComponentActivity componentActivity) {
        super(0);
        this.f21780e = componentActivity;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p016B6.InterfaceC0107a
    public final ViewModelStore invoke() {
        return this.f21780e.getViewModelStore();
    }
}
