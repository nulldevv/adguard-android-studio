package com.adguard.mobile.multikit.common.p274ui.extension;

import android.app.Notification;
import android.app.Service;
import p382n2.AndroidVersion;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.h, reason: use source file name */
/* JADX INFO: compiled from: ServiceExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Landroid/app/Service;", "", "id", "Landroid/app/Notification;", "notification", "foregroundServiceType", "Lm6/E;", "a", "(Landroid/app/Service;ILandroid/app/Notification;I)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ServiceExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m12057a(Service service, int i9, Notification notification, int i10) {
        Intrinsics.m19859f(service, "<this>");
        Intrinsics.m19859f(notification, "notification");
        if (AndroidVersion.f18740a.m21832e()) {
            service.startForeground(i9, notification, i10);
        } else {
            service.startForeground(i9, notification);
        }
    }
}
