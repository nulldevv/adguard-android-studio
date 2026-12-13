package p212X4;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import javax.annotation.concurrent.GuardedBy;
import p305f5.Util3;
import p355k5.KeyData;
import p355k5.KeyStatusType;
import p355k5.KeyTemplate2;
import p355k5.Keyset;
import p355k5.OutputPrefixType;

/* JADX INFO: renamed from: X4.o, reason: use source file name */
/* JADX INFO: compiled from: KeysetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KeysetManager {

    /* JADX INFO: renamed from: a */
    @GuardedBy("this")
    public final Keyset.b f6313a;

    public KeysetManager(Keyset.b bVar) {
        this.f6313a = bVar;
    }

    /* JADX INFO: renamed from: i */
    public static KeysetManager m7605i() {
        return new KeysetManager(Keyset.m19355e0());
    }

    /* JADX INFO: renamed from: j */
    public static KeysetManager m7606j(KeysetHandle keysetHandle) {
        return new KeysetManager(keysetHandle.m7597h().mo13079b());
    }

    /* JADX INFO: renamed from: a */
    public synchronized KeysetManager m7607a(KeyTemplate keyTemplate) {
        m7608b(keyTemplate.m7583b(), false);
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public synchronized int m7608b(KeyTemplate2 keyTemplate2, boolean z9) {
        Keyset.c cVarM7612f;
        try {
            cVarM7612f = m7612f(keyTemplate2);
            this.f6313a.m19368y(cVarM7612f);
            if (z9) {
                this.f6313a.m19367C(cVarM7612f.m19378b0());
            }
        } catch (Throwable th) {
            throw th;
        }
        return cVarM7612f.m19378b0();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Keyset.c m7609c(KeyData keyData, OutputPrefixType outputPrefixType) {
        int iM7613g;
        iM7613g = m7613g();
        if (outputPrefixType == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        return Keyset.c.m19375f0().m19387y(keyData).m19388z(iM7613g).m19386B(KeyStatusType.ENABLED).m19385A(outputPrefixType).build();
    }

    /* JADX INFO: renamed from: d */
    public synchronized KeysetHandle m7610d() {
        return KeysetHandle.m7589e(this.f6313a.build());
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m7611e(int i9) {
        Iterator<Keyset.c> it = this.f6313a.m19366B().iterator();
        while (it.hasNext()) {
            if (it.next().m19378b0() == i9) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized Keyset.c m7612f(KeyTemplate2 keyTemplate2) {
        return m7609c(Registry2.m7659k(keyTemplate2), keyTemplate2.m19344a0());
    }

    /* JADX INFO: renamed from: g */
    public final synchronized int m7613g() {
        int iM14921c;
        iM14921c = Util3.m14921c();
        while (m7611e(iM14921c)) {
            iM14921c = Util3.m14921c();
        }
        return iM14921c;
    }

    /* JADX INFO: renamed from: h */
    public synchronized KeysetManager m7614h(int i9) {
        for (int i10 = 0; i10 < this.f6313a.m19365A(); i10++) {
            Keyset.c cVarM19369z = this.f6313a.m19369z(i10);
            if (cVarM19369z.m19378b0() == i9) {
                if (!cVarM19369z.m19380d0().equals(KeyStatusType.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i9);
                }
                this.f6313a.m19367C(i9);
            }
        }
        throw new GeneralSecurityException("key not found: " + i9);
        return this;
    }
}
