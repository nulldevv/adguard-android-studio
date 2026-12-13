package p293c6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import p282b6.Aead;
import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;
import p282b6.Registry2;
import p377j6.MonitoringUtil;
import p377j6.MutableMonitoringRegistry;
import p410m6.MonitoringClient;
import p410m6.MonitoringKeysetInfo;
import p454q6.Bytes;

/* JADX INFO: renamed from: c6.d, reason: use source file name */
/* JADX INFO: compiled from: AeadWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class AeadWrapper implements PrimitiveWrapper<Aead, Aead> {

    /* JADX INFO: renamed from: a */
    public static final Logger f14807a = Logger.getLogger(AeadWrapper.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AeadWrapper f14808b = new AeadWrapper();

    /* JADX INFO: renamed from: c6.d$b */
    /* JADX INFO: compiled from: AeadWrapper.java */
    public static class b implements Aead {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<Aead> f14809a;

        /* JADX INFO: renamed from: b */
        public final MonitoringClient.a f14810b;

        /* JADX INFO: renamed from: c */
        public final MonitoringClient.a f14811c;

        @Override // p282b6.Aead
        /* JADX INFO: renamed from: a */
        public byte[] mo15557a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrM37540a = Bytes.m37540a(this.f14809a.m15635e().m15646b(), this.f14809a.m15635e().m15651g().mo15557a(bArr, bArr2));
                this.f14810b.mo33087b(this.f14809a.m15635e().m15648d(), bArr.length);
                return bArrM37540a;
            } catch (GeneralSecurityException e10) {
                this.f14810b.mo33086a();
                throw e10;
            }
        }

        @Override // p282b6.Aead
        /* JADX INFO: renamed from: b */
        public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (PrimitiveSet.c<Aead> cVar : this.f14809a.m15636f(bArrCopyOf)) {
                    try {
                        byte[] bArrMo15558b = cVar.m15651g().mo15558b(bArrCopyOfRange, bArr2);
                        this.f14811c.mo33087b(cVar.m15648d(), bArrCopyOfRange.length);
                        return bArrMo15558b;
                    } catch (GeneralSecurityException e10) {
                        AeadWrapper.f14807a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                    }
                }
            }
            for (PrimitiveSet.c<Aead> cVar2 : this.f14809a.m15638h()) {
                try {
                    byte[] bArrMo15558b2 = cVar2.m15651g().mo15558b(bArr, bArr2);
                    this.f14811c.mo33087b(cVar2.m15648d(), bArr.length);
                    return bArrMo15558b2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f14811c.mo33086a();
            throw new GeneralSecurityException("decryption failed");
        }

        public b(PrimitiveSet<Aead> primitiveSet) {
            this.f14809a = primitiveSet;
            if (!primitiveSet.m15639i()) {
                MonitoringClient.a aVar = MonitoringUtil.f36054a;
                this.f14810b = aVar;
                this.f14811c = aVar;
            } else {
                MonitoringClient monitoringClientM33089a = MutableMonitoringRegistry.m33088b().m33089a();
                MonitoringKeysetInfo monitoringKeysetInfoM33083a = MonitoringUtil.m33083a(primitiveSet);
                this.f14810b = monitoringClientM33089a.mo33090a(monitoringKeysetInfoM33083a, "aead", "encrypt");
                this.f14811c = monitoringClientM33089a.mo33090a(monitoringKeysetInfoM33083a, "aead", "decrypt");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m16258e() {
        Registry2.m15670n(f14808b);
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<Aead> mo15654a() {
        return Aead.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<Aead> mo15656c() {
        return Aead.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Aead mo15655b(PrimitiveSet<Aead> primitiveSet) {
        return new b(primitiveSet);
    }
}
