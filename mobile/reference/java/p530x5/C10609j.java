package p530x5;

import android.os.Build;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.j */
/* JADX INFO: compiled from: DeviceInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"Lx5/j;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "brand", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C10609j {

    /* JADX INFO: renamed from: a */
    public static final C10609j f41765a = new C10609j();

    /* JADX INFO: renamed from: a */
    public final String m39890a() {
        String BRAND = Build.BRAND;
        Intrinsics3.m34266f(BRAND, "BRAND");
        return BRAND;
    }
}
