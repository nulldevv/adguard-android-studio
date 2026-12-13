package p355h6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import p282b6.DeterministicAead;
import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;
import p282b6.Registry2;
import p377j6.MonitoringUtil;
import p377j6.MutableMonitoringRegistry;
import p410m6.MonitoringClient;
import p410m6.MonitoringKeysetInfo;
import p454q6.Bytes;

/* JADX INFO: renamed from: h6.c, reason: use source file name */
/* JADX INFO: compiled from: DeterministicAeadWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class DeterministicAeadWrapper implements PrimitiveWrapper<DeterministicAead, DeterministicAead> {

    /* JADX INFO: renamed from: a */
    public static final Logger f32824a = Logger.getLogger(DeterministicAeadWrapper.class.getName());

    /* JADX INFO: renamed from: b */
    public static final DeterministicAeadWrapper f32825b = new DeterministicAeadWrapper();

    /* JADX INFO: renamed from: h6.c$a */
    /* JADX INFO: compiled from: DeterministicAeadWrapper.java */
    public static class a implements DeterministicAead {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<DeterministicAead> f32826a;

        /* JADX INFO: renamed from: b */
        public final MonitoringClient.a f32827b;

        /* JADX INFO: renamed from: c */
        public final MonitoringClient.a f32828c;

        public a(PrimitiveSet<DeterministicAead> primitiveSet) {
            this.f32826a = primitiveSet;
            if (!primitiveSet.m15639i()) {
                MonitoringClient.a aVar = MonitoringUtil.f36054a;
                this.f32827b = aVar;
                this.f32828c = aVar;
            } else {
                MonitoringClient monitoringClientM33089a = MutableMonitoringRegistry.m33088b().m33089a();
                MonitoringKeysetInfo monitoringKeysetInfoM33083a = MonitoringUtil.m33083a(primitiveSet);
                this.f32827b = monitoringClientM33089a.mo33090a(monitoringKeysetInfoM33083a, "daead", "encrypt");
                this.f32828c = monitoringClientM33089a.mo33090a(monitoringKeysetInfoM33083a, "daead", "decrypt");
            }
        }

        @Override // p282b6.DeterministicAead
        /* JADX INFO: renamed from: a */
        public byte[] mo15564a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrM37540a = Bytes.m37540a(this.f32826a.m15635e().m15646b(), this.f32826a.m15635e().m15651g().mo15564a(bArr, bArr2));
                this.f32827b.mo33087b(this.f32826a.m15635e().m15648d(), bArr.length);
                return bArrM37540a;
            } catch (GeneralSecurityException e10) {
                this.f32827b.mo33086a();
                throw e10;
            }
        }

        @Override // p282b6.DeterministicAead
        /* JADX INFO: renamed from: b */
        public byte[] mo15565b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (PrimitiveSet.c<DeterministicAead> cVar : this.f32826a.m15636f(bArrCopyOf)) {
                    try {
                        byte[] bArrMo15565b = cVar.m15651g().mo15565b(bArrCopyOfRange, bArr2);
                        this.f32828c.mo33087b(cVar.m15648d(), bArrCopyOfRange.length);
                        return bArrMo15565b;
                    } catch (GeneralSecurityException e10) {
                        DeterministicAeadWrapper.f32824a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                    }
                }
            }
            for (PrimitiveSet.c<DeterministicAead> cVar2 : this.f32826a.m15638h()) {
                try {
                    byte[] bArrMo15565b2 = cVar2.m15651g().mo15565b(bArr, bArr2);
                    this.f32828c.mo33087b(cVar2.m15648d(), bArr.length);
                    return bArrMo15565b2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f32828c.mo33086a();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m29588e() {
        Registry2.m15670n(f32825b);
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<DeterministicAead> mo15654a() {
        return DeterministicAead.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<DeterministicAead> mo15656c() {
        return DeterministicAead.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public DeterministicAead mo15655b(PrimitiveSet<DeterministicAead> primitiveSet) {
        return new a(primitiveSet);
    }
}
