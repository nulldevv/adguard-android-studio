package p172R1;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import p152P1.BackButtonTelemetryTrackingFragment;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R1.e, reason: use source file name */
/* JADX INFO: compiled from: HttpsInstallTaskFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LR1/e;", "LP1/j;", "<init>", "()V", "Le7/E;", "onResume", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "", "m", "Z", "getCaInstallTaskExecuted", "()Z", "B", "(Z)V", "caInstallTaskExecuted", "", "n", "Ljava/lang/String;", "caInstallTaskExecutedKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class HttpsInstallTaskFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean caInstallTaskExecuted;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final String caInstallTaskExecutedKey = "ca_install_task_executed";

    /* JADX INFO: renamed from: B */
    public final void m10277B(boolean z9) {
        this.caInstallTaskExecuted = z9;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        FragmentActivity activity;
        super.onResume();
        if (AndroidVersion.f36465a.m33750g() || !this.caInstallTaskExecuted || (activity = getActivity()) == null) {
            return;
        }
        activity.setResult(-1);
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics3.m34267g(outState, "outState");
        outState.putBoolean(this.caInstallTaskExecutedKey, this.caInstallTaskExecuted);
        super.onSaveInstanceState(outState);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState != null) {
            this.caInstallTaskExecuted = savedInstanceState.getBoolean(this.caInstallTaskExecutedKey, false);
        }
    }
}
