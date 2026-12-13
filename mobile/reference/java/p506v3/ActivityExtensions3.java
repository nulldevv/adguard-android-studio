package p506v3;

import androidx.p562lifecycle.ViewModelProvider;
import ch.qos.logback.core.net.SyslogConstants;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v3.c, reason: use source file name */
/* JADX INFO: compiled from: ActivityExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "T", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
public final class ActivityExtensions3 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f41137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityExtensions3(String str) {
        super(0);
        this.f41137e = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p488t7.InterfaceC10177a
    public final ViewModelProvider.Factory invoke() {
        return new ViewModelFactory(this.f41137e, false);
    }
}
