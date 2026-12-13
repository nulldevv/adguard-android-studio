package androidx.core.location;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.location.LocationKt, reason: use source file name */
/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\n\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0086\n¨\u0006\u0004"}, m34209d2 = {"component1", "", "Landroid/location/Location;", "component2", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class Location {
    public static final double component1(android.location.Location location) {
        return location.getLatitude();
    }

    public static final double component2(android.location.Location location) {
        return location.getLongitude();
    }
}
