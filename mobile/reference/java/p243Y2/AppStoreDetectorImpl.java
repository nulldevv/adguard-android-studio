package p243Y2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import ch.qos.logback.core.CoreConstants;
import p194T3.PackageManagerWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Y2.d, reason: use source file name */
/* JADX INFO: compiled from: AppStoreDetectorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\f"}, m34209d2 = {"LY2/d;", "LY2/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "a", "()Z", "c", "b", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppStoreDetectorImpl implements AppStoreDetector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public AppStoreDetectorImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p243Y2.AppStoreDetector
    /* JADX INFO: renamed from: a */
    public boolean mo13790a() {
        return m13792c() && m13791b();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13791b() {
        ResolveInfo resolveInfoResolveActivity;
        ActivityInfo activityInfo;
        PackageManager packageManager = this.context.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.android.vending");
        return (launchIntentForPackage == null || (resolveInfoResolveActivity = packageManager.resolveActivity(launchIntentForPackage, 0)) == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || !activityInfo.enabled) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13792c() {
        return PackageManagerWrapper.f9981a.m11488j(this.context, "com.android.vending");
    }
}
