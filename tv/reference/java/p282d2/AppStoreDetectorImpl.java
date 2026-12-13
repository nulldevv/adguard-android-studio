package p282d2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import ch.qos.logback.core.CoreConstants;
import p201W2.PackageManagerWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d2.d, reason: use source file name */
/* JADX INFO: compiled from: AppStoreDetectorImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\f"}, m19802d2 = {"Ld2/d;", "Ld2/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "a", "()Z", "c", "b", "Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AppStoreDetectorImpl implements AppStoreDetector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public AppStoreDetectorImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p282d2.AppStoreDetector
    /* JADX INFO: renamed from: a */
    public boolean mo14319a() {
        return m14321c() && m14320b();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14320b() {
        ResolveInfo resolveInfoResolveActivity;
        ActivityInfo activityInfo;
        PackageManager packageManager = this.context.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.android.vending");
        return (launchIntentForPackage == null || (resolveInfoResolveActivity = packageManager.resolveActivity(launchIntentForPackage, 0)) == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || !activityInfo.enabled) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14321c() {
        return PackageManagerWrapper.f6089a.m7317j(this.context, "com.android.vending");
    }
}
