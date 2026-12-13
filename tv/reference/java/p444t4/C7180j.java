package p444t4;

import android.os.Build;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.j */
/* JADX INFO: compiled from: DeviceInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"Lt4/j;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "brand", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C7180j {

    /* JADX INFO: renamed from: a */
    public static final C7180j f20771a = new C7180j();

    /* JADX INFO: renamed from: a */
    public final String m24714a() {
        String BRAND = Build.BRAND;
        Intrinsics.m19858e(BRAND, "BRAND");
        return BRAND;
    }
}
