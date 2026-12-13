package p221Y4;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import p212X4.Aead;
import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;
import p212X4.Registry2;
import p305f5.MonitoringUtil;
import p305f5.MutableMonitoringRegistry;
import p335i5.MonitoringClient;
import p335i5.MonitoringKeysetInfo;
import p375m5.Bytes;

/* JADX INFO: renamed from: Y4.d, reason: use source file name */
/* JADX INFO: compiled from: AeadWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class AeadWrapper implements PrimitiveWrapper<Aead, Aead> {

    /* JADX INFO: renamed from: a */
    public static final Logger f6567a = Logger.getLogger(AeadWrapper.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AeadWrapper f6568b = new AeadWrapper();

    /* JADX INFO: renamed from: Y4.d$b */
    /* JADX INFO: compiled from: AeadWrapper.java */
    public static class b implements Aead {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<Aead> f6569a;

        /* JADX INFO: renamed from: b */
        public final MonitoringClient.a f6570b;

        /* JADX INFO: renamed from: c */
        public final MonitoringClient.a f6571c;

        @Override // p212X4.Aead
        /* JADX INFO: renamed from: a */
        public byte[] mo7549a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrM21535a = Bytes.m21535a(this.f6569a.m7627e().m7638b(), this.f6569a.m7627e().m7643g().mo7549a(bArr, bArr2));
                this.f6570b.mo14857b(this.f6569a.m7627e().m7640d(), bArr.length);
                return bArrM21535a;
            } catch (GeneralSecurityException e9) {
                this.f6570b.mo14856a();
                throw e9;
            }
        }

        @Override // p212X4.Aead
        /* JADX INFO: renamed from: b */
        public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (PrimitiveSet.c<Aead> cVar : this.f6569a.m7628f(bArrCopyOf)) {
                    try {
                        byte[] bArrMo7550b = cVar.m7643g().mo7550b(bArrCopyOfRange, bArr2);
                        this.f6571c.mo14857b(cVar.m7640d(), bArrCopyOfRange.length);
                        return bArrMo7550b;
                    } catch (GeneralSecurityException e9) {
                        AeadWrapper.f6567a.info("ciphertext prefix matches a key, but cannot decrypt: " + e9);
                    }
                }
            }
            for (PrimitiveSet.c<Aead> cVar2 : this.f6569a.m7630h()) {
                try {
                    byte[] bArrMo7550b2 = cVar2.m7643g().mo7550b(bArr, bArr2);
                    this.f6571c.mo14857b(cVar2.m7640d(), bArr.length);
                    return bArrMo7550b2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f6571c.mo14856a();
            throw new GeneralSecurityException("decryption failed");
        }

        public b(PrimitiveSet<Aead> primitiveSet) {
            this.f6569a = primitiveSet;
            if (!primitiveSet.m7631i()) {
                MonitoringClient.a aVar = MonitoringUtil.f13182a;
                this.f6570b = aVar;
                this.f6571c = aVar;
            } else {
                MonitoringClient monitoringClientM14859a = MutableMonitoringRegistry.m14858b().m14859a();
                MonitoringKeysetInfo monitoringKeysetInfoM14853a = MonitoringUtil.m14853a(primitiveSet);
                this.f6570b = monitoringClientM14859a.mo14860a(monitoringKeysetInfoM14853a, "aead", "encrypt");
                this.f6571c = monitoringClientM14859a.mo14860a(monitoringKeysetInfoM14853a, "aead", "decrypt");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8162e() {
        Registry2.m7662n(f6568b);
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<Aead> mo7646a() {
        return Aead.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<Aead> mo7648c() {
        return Aead.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Aead mo7647b(PrimitiveSet<Aead> primitiveSet) {
        return new b(primitiveSet);
    }
}
