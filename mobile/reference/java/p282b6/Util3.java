package p282b6;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import p432o6.KeyData;
import p432o6.KeyStatusType;
import p432o6.Keyset;
import p432o6.KeysetInfo;
import p432o6.OutputPrefixType;

/* JADX INFO: renamed from: b6.A, reason: use source file name */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Util3 {

    /* JADX INFO: renamed from: a */
    public static final Charset f14261a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static KeysetInfo.c m15553a(Keyset.c cVar) {
        return KeysetInfo.c.m36438b0().m36445B(cVar.m36411a0().m36360b0()).m36444A(cVar.m36414d0()).m36447z(cVar.m36413c0()).m36446y(cVar.m36412b0()).build();
    }

    /* JADX INFO: renamed from: b */
    public static KeysetInfo m15554b(Keyset keyset) {
        KeysetInfo.b bVarM36432z = KeysetInfo.m36426b0().m36432z(keyset.m36397d0());
        Iterator<Keyset.c> it = keyset.m36396c0().iterator();
        while (it.hasNext()) {
            bVarM36432z.m36431y(m15553a(it.next()));
        }
        return bVarM36432z.build();
    }

    /* JADX INFO: renamed from: c */
    public static void m15555c(Keyset.c cVar) throws GeneralSecurityException {
        if (!cVar.m36415e0()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.m36412b0())));
        }
        if (cVar.m36413c0() == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.m36412b0())));
        }
        if (cVar.m36414d0() == KeyStatusType.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.m36412b0())));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m15556d(Keyset keyset) throws GeneralSecurityException {
        int iM36397d0 = keyset.m36397d0();
        int i10 = 0;
        boolean z9 = false;
        boolean z10 = true;
        for (Keyset.c cVar : keyset.m36396c0()) {
            if (cVar.m36414d0() == KeyStatusType.ENABLED) {
                m15555c(cVar);
                if (cVar.m36412b0() == iM36397d0) {
                    if (z9) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z9 = true;
                }
                if (cVar.m36411a0().m36359a0() != KeyData.c.ASYMMETRIC_PUBLIC) {
                    z10 = false;
                }
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z9 && !z10) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
