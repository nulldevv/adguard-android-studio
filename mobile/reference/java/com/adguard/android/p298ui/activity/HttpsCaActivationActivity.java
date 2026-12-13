package com.adguard.android.p298ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import com.adguard.android.p298ui.fragment.HomeFragment;
import p090J.SecurityCertificateType;
import p255Z4.DefaultNavigationFragmentActivity;
import p315e.C7990f;
import p315e.C7993i;
import p385k3.AndroidVersion;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: HttpsCaActivationActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/activity/HttpsCaActivationActivity;", "LZ4/e;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "L", "", "v", "Z", "curtailed", "w", "startFromMain", "x", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsCaActivationActivity extends DefaultNavigationFragmentActivity {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public boolean curtailed;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean startFromMain;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.HttpsCaActivationActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpsCaActivationActivity.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "curtailed", "LJ/q;", "certificateType", "Le7/E;", "b", "(Landroidx/fragment/app/Fragment;ZLJ/q;)V", "Landroid/app/Activity;", "activity", "a", "(Landroid/app/Activity;ZLJ/q;)V", "", "CERT_FILE_NAME", "Ljava/lang/String;", "CERT_TYPE", "KEY_CURTAILED", "KEY_STARTED_FROM_MAIN", "", "REQUEST_CODE", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m17218c(Companion companion, Activity activity, boolean z9, SecurityCertificateType securityCertificateType, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            if ((i10 & 4) != 0) {
                securityCertificateType = null;
            }
            companion.m17220a(activity, z9, securityCertificateType);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m17219d(Companion companion, Fragment fragment, boolean z9, SecurityCertificateType securityCertificateType, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            if ((i10 & 4) != 0) {
                securityCertificateType = null;
            }
            companion.m17221b(fragment, z9, securityCertificateType);
        }

        /* JADX INFO: renamed from: a */
        public final void m17220a(Activity activity, boolean curtailed, SecurityCertificateType certificateType) {
            Intrinsics3.m34267g(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) HttpsCaActivationActivity.class);
            intent.putExtra("curtailed", curtailed);
            intent.putExtra("cert_type", certificateType);
            activity.startActivityForResult(intent, 123);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final void m17221b(Fragment fragment, boolean curtailed, SecurityCertificateType certificateType) {
            Intrinsics3.m34267g(fragment, "fragment");
            Intent intent = new Intent(fragment.getActivity(), (Class<?>) HttpsCaActivationActivity.class);
            intent.putExtra("curtailed", curtailed);
            intent.putExtra("started_from_main", Intrinsics3.m34262b(fragment.getClass(), HomeFragment.class));
            intent.putExtra("cert_type", certificateType);
            fragment.startActivityForResult(intent, 123);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HttpsCaActivationActivity() {
        super(C7993i.f28502b);
    }

    @Override // p255Z4.NavigationFragmentActivity
    /* JADX INFO: renamed from: L */
    public void mo14055L() {
        setResult(0);
        super.mo14055L();
    }

    @Override // androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics3.m34267g(outState, "outState");
        outState.putBoolean("curtailed", this.curtailed);
        outState.putBoolean("started_from_main", this.startFromMain);
        super.onSaveInstanceState(outState);
    }

    @Override // p255Z4.DefaultNavigationFragmentActivity, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        boolean booleanExtra;
        super.mo11517r(savedInstanceState);
        Intent intent = getIntent();
        boolean booleanExtra2 = false;
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("curtailed", false);
        } else {
            booleanExtra = savedInstanceState != null ? savedInstanceState.getBoolean("curtailed", false) : false;
        }
        this.curtailed = booleanExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            booleanExtra2 = intent2.getBooleanExtra("started_from_main", false);
        } else if (savedInstanceState != null) {
            booleanExtra2 = savedInstanceState.getBoolean("started_from_main", false);
        }
        Bundle bundle = null;
        Bundle bundle2 = booleanExtra2 ? null : new Bundle();
        if (bundle2 != null) {
            this.startFromMain = true;
            bundle2.putSerializable("cert_type", getIntent().getSerializableExtra("cert_type"));
            bundle = bundle2;
        }
        if (savedInstanceState == null) {
            NavController navControllerFindNavController = androidx.navigation.Activity.findNavController(this, C7990f.f27732P6);
            NavGraph navGraphInflate = navControllerFindNavController.getNavInflater().inflate(C7993i.f28502b);
            navGraphInflate.setStartDestination((this.curtailed || !(this.startFromMain || AndroidVersion.f36465a.m33750g())) ? C7990f.f27775T5 : C7990f.f27764S5);
            navControllerFindNavController.setGraph(navGraphInflate, bundle);
        }
    }
}
