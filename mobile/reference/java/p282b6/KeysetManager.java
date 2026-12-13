package p282b6;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import javax.annotation.concurrent.GuardedBy;
import p377j6.Util4;
import p432o6.KeyData;
import p432o6.KeyStatusType;
import p432o6.KeyTemplate2;
import p432o6.Keyset;
import p432o6.OutputPrefixType;

/* JADX INFO: renamed from: b6.o, reason: use source file name */
/* JADX INFO: compiled from: KeysetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeysetManager {

    /* JADX INFO: renamed from: a */
    @GuardedBy("this")
    public final Keyset.b f14286a;

    public KeysetManager(Keyset.b bVar) {
        this.f14286a = bVar;
    }

    /* JADX INFO: renamed from: i */
    public static KeysetManager m15613i() {
        return new KeysetManager(Keyset.m36389e0());
    }

    /* JADX INFO: renamed from: j */
    public static KeysetManager m15614j(KeysetHandle keysetHandle) {
        return new KeysetManager(keysetHandle.m15605h().mo25058b());
    }

    /* JADX INFO: renamed from: a */
    public synchronized KeysetManager m15615a(KeyTemplate keyTemplate) {
        m15616b(keyTemplate.m15591b(), false);
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public synchronized int m15616b(KeyTemplate2 keyTemplate2, boolean z9) {
        Keyset.c cVarM15620f;
        try {
            cVarM15620f = m15620f(keyTemplate2);
            this.f14286a.m36402y(cVarM15620f);
            if (z9) {
                this.f14286a.m36401C(cVarM15620f.m36412b0());
            }
        } catch (Throwable th) {
            throw th;
        }
        return cVarM15620f.m36412b0();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Keyset.c m15617c(KeyData keyData, OutputPrefixType outputPrefixType) {
        int iM15621g;
        iM15621g = m15621g();
        if (outputPrefixType == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        return Keyset.c.m36409g0().m36421y(keyData).m36422z(iM15621g).m36420B(KeyStatusType.ENABLED).m36419A(outputPrefixType).build();
    }

    /* JADX INFO: renamed from: d */
    public synchronized KeysetHandle m15618d() {
        return KeysetHandle.m15597e(this.f14286a.build());
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m15619e(int i10) {
        Iterator<Keyset.c> it = this.f14286a.m36400B().iterator();
        while (it.hasNext()) {
            if (it.next().m36412b0() == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized Keyset.c m15620f(KeyTemplate2 keyTemplate2) {
        return m15617c(Registry2.m15667k(keyTemplate2), keyTemplate2.m36378a0());
    }

    /* JADX INFO: renamed from: g */
    public final synchronized int m15621g() {
        int iM33151c;
        iM33151c = Util4.m33151c();
        while (m15619e(iM33151c)) {
            iM33151c = Util4.m33151c();
        }
        return iM33151c;
    }

    /* JADX INFO: renamed from: h */
    public synchronized KeysetManager m15622h(int i10) {
        for (int i11 = 0; i11 < this.f14286a.m36399A(); i11++) {
            Keyset.c cVarM36403z = this.f14286a.m36403z(i11);
            if (cVarM36403z.m36412b0() == i10) {
                if (!cVarM36403z.m36414d0().equals(KeyStatusType.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i10);
                }
                this.f14286a.m36401C(i10);
            }
        }
        throw new GeneralSecurityException("key not found: " + i10);
        return this;
    }
}
