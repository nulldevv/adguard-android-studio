package p285d5;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import p212X4.DeterministicAead;
import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;
import p212X4.Registry2;
import p305f5.MonitoringUtil;
import p305f5.MutableMonitoringRegistry;
import p335i5.MonitoringClient;
import p335i5.MonitoringKeysetInfo;
import p375m5.Bytes;

/* JADX INFO: renamed from: d5.c, reason: use source file name */
/* JADX INFO: compiled from: DeterministicAeadWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class DeterministicAeadWrapper implements PrimitiveWrapper<DeterministicAead, DeterministicAead> {

    /* JADX INFO: renamed from: a */
    public static final Logger f12130a = Logger.getLogger(DeterministicAeadWrapper.class.getName());

    /* JADX INFO: renamed from: b */
    public static final DeterministicAeadWrapper f12131b = new DeterministicAeadWrapper();

    /* JADX INFO: renamed from: d5.c$a */
    /* JADX INFO: compiled from: DeterministicAeadWrapper.java */
    public static class a implements DeterministicAead {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<DeterministicAead> f12132a;

        /* JADX INFO: renamed from: b */
        public final MonitoringClient.a f12133b;

        /* JADX INFO: renamed from: c */
        public final MonitoringClient.a f12134c;

        public a(PrimitiveSet<DeterministicAead> primitiveSet) {
            this.f12132a = primitiveSet;
            if (!primitiveSet.m7631i()) {
                MonitoringClient.a aVar = MonitoringUtil.f13182a;
                this.f12133b = aVar;
                this.f12134c = aVar;
            } else {
                MonitoringClient monitoringClientM14859a = MutableMonitoringRegistry.m14858b().m14859a();
                MonitoringKeysetInfo monitoringKeysetInfoM14853a = MonitoringUtil.m14853a(primitiveSet);
                this.f12133b = monitoringClientM14859a.mo14860a(monitoringKeysetInfoM14853a, "daead", "encrypt");
                this.f12134c = monitoringClientM14859a.mo14860a(monitoringKeysetInfoM14853a, "daead", "decrypt");
            }
        }

        @Override // p212X4.DeterministicAead
        /* JADX INFO: renamed from: a */
        public byte[] mo7556a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrM21535a = Bytes.m21535a(this.f12132a.m7627e().m7638b(), this.f12132a.m7627e().m7643g().mo7556a(bArr, bArr2));
                this.f12133b.mo14857b(this.f12132a.m7627e().m7640d(), bArr.length);
                return bArrM21535a;
            } catch (GeneralSecurityException e9) {
                this.f12133b.mo14856a();
                throw e9;
            }
        }

        @Override // p212X4.DeterministicAead
        /* JADX INFO: renamed from: b */
        public byte[] mo7557b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (PrimitiveSet.c<DeterministicAead> cVar : this.f12132a.m7628f(bArrCopyOf)) {
                    try {
                        byte[] bArrMo7557b = cVar.m7643g().mo7557b(bArrCopyOfRange, bArr2);
                        this.f12134c.mo14857b(cVar.m7640d(), bArrCopyOfRange.length);
                        return bArrMo7557b;
                    } catch (GeneralSecurityException e9) {
                        DeterministicAeadWrapper.f12130a.info("ciphertext prefix matches a key, but cannot decrypt: " + e9);
                    }
                }
            }
            for (PrimitiveSet.c<DeterministicAead> cVar2 : this.f12132a.m7630h()) {
                try {
                    byte[] bArrMo7557b2 = cVar2.m7643g().mo7557b(bArr, bArr2);
                    this.f12134c.mo14857b(cVar2.m7640d(), bArr.length);
                    return bArrMo7557b2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f12134c.mo14856a();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m14362e() {
        Registry2.m7662n(f12131b);
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<DeterministicAead> mo7646a() {
        return DeterministicAead.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<DeterministicAead> mo7648c() {
        return DeterministicAead.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public DeterministicAead mo7647b(PrimitiveSet<DeterministicAead> primitiveSet) {
        return new a(primitiveSet);
    }
}
