package p212X4;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import p355k5.KeyData;
import p355k5.KeyStatusType;
import p355k5.Keyset;
import p355k5.KeysetInfo;
import p355k5.OutputPrefixType;

/* JADX INFO: renamed from: X4.A, reason: use source file name */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Util2 {

    /* JADX INFO: renamed from: a */
    public static final Charset f6288a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static KeysetInfo.c m7545a(Keyset.c cVar) {
        return KeysetInfo.c.m19404b0().m19411B(cVar.m19377a0().m19326b0()).m19410A(cVar.m19380d0()).m19413z(cVar.m19379c0()).m19412y(cVar.m19378b0()).build();
    }

    /* JADX INFO: renamed from: b */
    public static KeysetInfo m7546b(Keyset keyset) {
        KeysetInfo.b bVarM19398z = KeysetInfo.m19392b0().m19398z(keyset.m19363d0());
        Iterator<Keyset.c> it = keyset.m19362c0().iterator();
        while (it.hasNext()) {
            bVarM19398z.m19397y(m7545a(it.next()));
        }
        return bVarM19398z.build();
    }

    /* JADX INFO: renamed from: c */
    public static void m7547c(Keyset.c cVar) throws GeneralSecurityException {
        if (!cVar.m19381e0()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.m19378b0())));
        }
        if (cVar.m19379c0() == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.m19378b0())));
        }
        if (cVar.m19380d0() == KeyStatusType.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.m19378b0())));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m7548d(Keyset keyset) throws GeneralSecurityException {
        int iM19363d0 = keyset.m19363d0();
        int i9 = 0;
        boolean z9 = false;
        boolean z10 = true;
        for (Keyset.c cVar : keyset.m19362c0()) {
            if (cVar.m19380d0() == KeyStatusType.ENABLED) {
                m7547c(cVar);
                if (cVar.m19378b0() == iM19363d0) {
                    if (z9) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z9 = true;
                }
                if (cVar.m19377a0().m19325a0() != KeyData.c.ASYMMETRIC_PUBLIC) {
                    z10 = false;
                }
                i9++;
            }
        }
        if (i9 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z9 && !z10) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
