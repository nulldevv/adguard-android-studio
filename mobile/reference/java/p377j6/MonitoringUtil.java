package p377j6;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import p282b6.KeyStatus;
import p282b6.PrimitiveSet;
import p410m6.MonitoringClient;
import p410m6.MonitoringKeysetInfo;
import p432o6.KeyStatusType;

/* JADX INFO: renamed from: j6.f, reason: use source file name */
/* JADX INFO: compiled from: MonitoringUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MonitoringUtil {

    /* JADX INFO: renamed from: a */
    public static final MonitoringClient.a f36054a = new b(null);

    /* JADX INFO: renamed from: j6.f$a */
    /* JADX INFO: compiled from: MonitoringUtil.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36055a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f36055a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36055a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36055a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: j6.f$b */
    /* JADX INFO: compiled from: MonitoringUtil.java */
    public static class b implements MonitoringClient.a {
        public b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // p410m6.MonitoringClient.a
        /* JADX INFO: renamed from: a */
        public void mo33086a() {
        }

        @Override // p410m6.MonitoringClient.a
        /* JADX INFO: renamed from: b */
        public void mo33087b(int i10, long j10) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static <P> MonitoringKeysetInfo m33083a(PrimitiveSet<P> primitiveSet) {
        MonitoringKeysetInfo.b bVarM35118a = MonitoringKeysetInfo.m35118a();
        bVarM35118a.m35122d(primitiveSet.m15634d());
        Iterator<List<PrimitiveSet.c<P>>> it = primitiveSet.m15633c().iterator();
        while (it.hasNext()) {
            for (PrimitiveSet.c<P> cVar : it.next()) {
                bVarM35118a.m35119a(m33085c(cVar.m15652h()), cVar.m15648d(), m33084b(cVar.m15649e()), cVar.m15650f().name());
            }
        }
        if (primitiveSet.m15635e() != null) {
            bVarM35118a.m35123e(primitiveSet.m15635e().m15648d());
        }
        try {
            return bVarM35118a.m35120b();
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m33084b(String str) {
        return !str.startsWith("type.googleapis.com/google.crypto.") ? str : str.substring(34);
    }

    /* JADX INFO: renamed from: c */
    public static KeyStatus m33085c(KeyStatusType keyStatusType) {
        int i10 = a.f36055a[keyStatusType.ordinal()];
        if (i10 == 1) {
            return KeyStatus.f14271b;
        }
        if (i10 == 2) {
            return KeyStatus.f14272c;
        }
        if (i10 == 3) {
            return KeyStatus.f14273d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}
