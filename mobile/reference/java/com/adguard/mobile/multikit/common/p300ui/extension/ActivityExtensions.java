package com.adguard.mobile.multikit.common.p300ui.extension;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import p323e7.Unit;
import p539y4.RequestResult3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.a, reason: use source file name */
/* JADX INFO: compiled from: ActivityExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Landroid/app/Activity;", "", "manifestPermission", "", "grantResults", "Lkotlin/Function1;", "Ly4/o;", "Le7/E;", "processPermissionRequestResult", "b", "(Landroid/app/Activity;Ljava/lang/String;[ILkotlin/jvm/functions/Function1;)V", "", "a", "(Landroid/app/Activity;)Z", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ActivityExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m23973a(Activity activity) {
        Intrinsics3.m34267g(activity, "<this>");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        if (ContextExtensions2.m23983c(applicationContext)) {
            return true;
        }
        Object systemService = activity.getApplicationContext().getSystemService("uimode");
        UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        if (uiModeManager == null) {
            return false;
        }
        if (uiModeManager.getCurrentModeType() == 0) {
            int i10 = activity.getResources().getConfiguration().orientation;
            if (i10 != 0) {
                if (i10 == 2) {
                    return true;
                }
            } else if (activity.getWindow().getDecorView().getWidth() > activity.getWindow().getDecorView().getHeight()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final void m23974b(Activity activity, String manifestPermission, int[] grantResults, Function1<? super RequestResult3, Unit> processPermissionRequestResult) {
        RequestResult3 requestResult3;
        Intrinsics3.m34267g(activity, "<this>");
        Intrinsics3.m34267g(manifestPermission, "manifestPermission");
        Intrinsics3.m34267g(grantResults, "grantResults");
        Intrinsics3.m34267g(processPermissionRequestResult, "processPermissionRequestResult");
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            requestResult3 = RequestResult3.Granted;
        } else {
            requestResult3 = ActivityCompat.shouldShowRequestPermissionRationale(activity, manifestPermission) ? RequestResult3.Denied : RequestResult3.DeniedForever;
        }
        processPermissionRequestResult.invoke(requestResult3);
    }
}
