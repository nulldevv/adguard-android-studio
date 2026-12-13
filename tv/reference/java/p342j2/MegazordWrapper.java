package p342j2;

import android.os.Bundle;
import com.adguard.kit.integration.Megazord;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j2.g, reason: use source file name */
/* JADX INFO: compiled from: MegazordWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lj2/g;", "", "Lcom/adguard/kit/integration/Megazord;", "megazord", "<init>", "(Lcom/adguard/kit/integration/Megazord;)V", "", "query", "Landroid/os/Bundle;", "a", "(B)Landroid/os/Bundle;", "Lcom/adguard/kit/integration/Megazord;", "b", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class MegazordWrapper {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f16176c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(MegazordWrapper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Megazord megazord;

    public MegazordWrapper(Megazord megazord) {
        Intrinsics.m19859f(megazord, "megazord");
        this.megazord = megazord;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m18775a(byte query) {
        Bundle bundle = new Bundle();
        Logger2 logger2 = f16176c;
        try {
            Bundle bundleMo11764J = this.megazord.mo11764J(query);
            Intrinsics.m19858e(bundleMo11764J, "provideSynchronizedBundlesCrosswise(...)");
            return bundleMo11764J;
        } catch (Throwable th) {
            logger2.error("The error occurred while providing the synchronized bundle synchronously, query: " + ((int) query) + " (" + Utils3.m18776a(Byte.valueOf(query)) + ")", th);
            return bundle;
        }
    }
}
