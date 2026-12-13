package p278b2;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.android.p298ui.activity.HttpsCaInstallationActivity;
import p266a5.Snack;
import p315e.C7996l;
import p343g5.Navigation2;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b2.q, reason: use source file name */
/* JADX INFO: compiled from: HttpsCertificateActivation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Landroidx/fragment/app/Fragment;", "Le7/E;", "a", "(Landroidx/fragment/app/Fragment;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HttpsCertificateActivation {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m15313a(Fragment fragment) {
        Intrinsics3.m34267g(fragment, "<this>");
        if (AndroidVersion.f36465a.m33750g()) {
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, fragment, false, null, 6, null);
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        try {
            Navigation2.m29032x(Navigation2.f32346a, activity, HttpsCaInstallationActivity.class, null, null, null, 0, 60, null);
        } catch (Throwable unused) {
            View view = fragment.getView();
            if (view != null) {
                ((Snack) new Snack(view).m14362r(C7996l.f30734zk)).m14369y();
            }
        }
    }
}
