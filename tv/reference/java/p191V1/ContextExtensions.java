package p191V1;

import android.content.Context;
import com.adguard.android.AdguardApplication;
import p228Z2.RespawnConfigurator;
import p371m1.PlatformRespawnConfigurator;
import p402p2.Threading;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V1.a, reason: use source file name */
/* JADX INFO: compiled from: ContextExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Landroid/content/Context;", "LZ2/e;", "a", "(Landroid/content/Context;)LZ2/e;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ContextExtensions {
    /* JADX INFO: renamed from: a */
    public static final RespawnConfigurator m6944a(Context context) {
        Intrinsics.m19859f(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        AdguardApplication adguardApplication = applicationContext instanceof AdguardApplication ? (AdguardApplication) applicationContext : null;
        if (adguardApplication != null) {
            return adguardApplication.getRespawnConfigurator();
        }
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.m19858e(applicationContext2, "getApplicationContext(...)");
        return new PlatformRespawnConfigurator(applicationContext2, (Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null), null, 4, null);
    }
}
