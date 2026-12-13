package p305f5;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import p212X4.KeyStatus;
import p212X4.PrimitiveSet;
import p335i5.MonitoringClient;
import p335i5.MonitoringKeysetInfo;
import p355k5.KeyStatusType;

/* JADX INFO: renamed from: f5.f, reason: use source file name */
/* JADX INFO: compiled from: MonitoringUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MonitoringUtil {

    /* JADX INFO: renamed from: a */
    public static final MonitoringClient.a f13182a = new b(null);

    /* JADX INFO: renamed from: f5.f$a */
    /* JADX INFO: compiled from: MonitoringUtil.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13183a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f13183a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13183a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13183a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: f5.f$b */
    /* JADX INFO: compiled from: MonitoringUtil.java */
    public static class b implements MonitoringClient.a {
        public b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // p335i5.MonitoringClient.a
        /* JADX INFO: renamed from: a */
        public void mo14856a() {
        }

        @Override // p335i5.MonitoringClient.a
        /* JADX INFO: renamed from: b */
        public void mo14857b(int i9, long j9) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static <P> MonitoringKeysetInfo m14853a(PrimitiveSet<P> primitiveSet) {
        MonitoringKeysetInfo.b bVarM15623a = MonitoringKeysetInfo.m15623a();
        bVarM15623a.m15627d(primitiveSet.m7626d());
        Iterator<List<PrimitiveSet.c<P>>> it = primitiveSet.m7625c().iterator();
        while (it.hasNext()) {
            for (PrimitiveSet.c<P> cVar : it.next()) {
                bVarM15623a.m15624a(m14855c(cVar.m7644h()), cVar.m7640d(), m14854b(cVar.m7641e()), cVar.m7642f().name());
            }
        }
        if (primitiveSet.m7627e() != null) {
            bVarM15623a.m15628e(primitiveSet.m7627e().m7640d());
        }
        try {
            return bVarM15623a.m15625b();
        } catch (GeneralSecurityException e9) {
            throw new IllegalStateException(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m14854b(String str) {
        return !str.startsWith("type.googleapis.com/google.crypto.") ? str : str.substring(34);
    }

    /* JADX INFO: renamed from: c */
    public static KeyStatus m14855c(KeyStatusType keyStatusType) {
        int i9 = a.f13183a[keyStatusType.ordinal()];
        if (i9 == 1) {
            return KeyStatus.f6298b;
        }
        if (i9 == 2) {
            return KeyStatus.f6299c;
        }
        if (i9 == 3) {
            return KeyStatus.f6300d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}
