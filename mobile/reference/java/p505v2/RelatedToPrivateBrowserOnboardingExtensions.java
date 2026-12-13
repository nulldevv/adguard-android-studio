package p505v2;

import android.app.Activity;
import android.os.Bundle;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import p343g5.Navigation2;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p554I2.PrivateBrowserOnboardingViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.y, reason: use source file name */
/* JADX INFO: compiled from: RelatedToPrivateBrowserOnboardingExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lv2/x;", "Landroid/app/Activity;", "activity", "LI2/Q;", "vm", "Lz/e;", "currentPage", "Le7/E;", "a", "(Lv2/x;Landroid/app/Activity;LI2/Q;Lz/e;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToPrivateBrowserOnboardingExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m39269a(RelatedToPrivateBrowserOnboarding relatedToPrivateBrowserOnboarding, Activity activity, PrivateBrowserOnboardingViewModel vm, EventRefererPage currentPage) {
        Intrinsics3.m34267g(relatedToPrivateBrowserOnboarding, "<this>");
        Intrinsics3.m34267g(vm, "vm");
        Intrinsics3.m34267g(currentPage, "currentPage");
        if (activity == null) {
            return;
        }
        vm.m5180d();
        Navigation2.m29032x(Navigation2.f32346a, activity, PrivateBrowserActivity.class, BundleExtensions.m39803i(new Bundle(), currentPage), null, null, 524288, 24, null);
        activity.finish();
    }
}
