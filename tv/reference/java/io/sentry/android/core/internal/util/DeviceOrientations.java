package io.sentry.android.core.internal.util;

import io.sentry.protocol.Device;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.h, reason: use source file name */
/* JADX INFO: compiled from: DeviceOrientations.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceOrientations {
    /* JADX INFO: renamed from: a */
    public static Device.b m16822a(int i9) {
        if (i9 == 1) {
            return Device.b.PORTRAIT;
        }
        if (i9 != 2) {
            return null;
        }
        return Device.b.LANDSCAPE;
    }
}
