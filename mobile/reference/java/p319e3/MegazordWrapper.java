package p319e3;

import android.os.Bundle;
import com.adguard.kit.integration.Megazord;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e3.g, reason: use source file name */
/* JADX INFO: compiled from: MegazordWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m34209d2 = {"Le3/g;", "", "Lcom/adguard/kit/integration/Megazord;", "megazord", "<init>", "(Lcom/adguard/kit/integration/Megazord;)V", "", "query", "Landroid/os/Bundle;", "a", "(B)Landroid/os/Bundle;", "Lcom/adguard/kit/integration/Megazord;", "b", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MegazordWrapper {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f31200c = LoggerFactory.f756a.m1215b(Reflection.m34216b(MegazordWrapper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Megazord megazord;

    public MegazordWrapper(Megazord megazord) {
        Intrinsics3.m34267g(megazord, "megazord");
        this.megazord = megazord;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m27606a(byte query) {
        Bundle bundle = new Bundle();
        Logger2 logger2 = f31200c;
        try {
            Bundle bundleMo23687L = this.megazord.mo23687L(query);
            Intrinsics3.m34266f(bundleMo23687L, "provideSynchronizedBundlesCrosswise(...)");
            return bundleMo23687L;
        } catch (Throwable th) {
            logger2.error("The error occurred while providing the synchronized bundle synchronously, query: " + ((int) query) + " (" + Utils3.m27607a(Byte.valueOf(query)) + ")", th);
            return bundle;
        }
    }
}
