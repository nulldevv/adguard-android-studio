package p554I2;

import androidx.p562lifecycle.ViewModel;
import p372j1.UiSettingsManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I2.e0, reason: use source file name */
/* JADX INFO: compiled from: XiaomiBackgroundPermissionViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\u0006\u0010\f¨\u0006\u000e"}, m34209d2 = {"LI2/e0;", "Landroidx/lifecycle/ViewModel;", "Lj1/c;", "uiSettingsManager", "<init>", "(Lj1/c;)V", "a", "Lj1/c;", "", "value", "getBackgroundActivityCardShouldBeShown", "()Z", "(Z)V", "backgroundActivityCardShouldBeShown", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class XiaomiBackgroundPermissionViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    public XiaomiBackgroundPermissionViewModel(UiSettingsManager uiSettingsManager) {
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        this.uiSettingsManager = uiSettingsManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m5642a(boolean z9) {
        this.uiSettingsManager.mo32970K6(z9);
    }
}
