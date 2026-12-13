package com.adguard.mobile.multikit.common.p300ui.extension;

import android.app.Notification;
import android.app.Service;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.m, reason: use source file name */
/* JADX INFO: compiled from: ServiceExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Landroid/app/Service;", "", "id", "Landroid/app/Notification;", "notification", "foregroundServiceType", "Le7/E;", "a", "(Landroid/app/Service;ILandroid/app/Notification;I)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ServiceExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m24006a(Service service, int i10, Notification notification, int i11) {
        Intrinsics3.m34267g(service, "<this>");
        Intrinsics3.m34267g(notification, "notification");
        if (AndroidVersion.f36465a.m33748e()) {
            service.startForeground(i10, notification, i11);
        } else {
            service.startForeground(i10, notification);
        }
    }
}
