package p388k6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import p282b6.Mac;
import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;
import p282b6.Registry2;
import p377j6.MonitoringUtil;
import p377j6.MutableMonitoringRegistry;
import p410m6.MonitoringClient;
import p410m6.MonitoringKeysetInfo;
import p432o6.OutputPrefixType;
import p454q6.Bytes;
import p465r6.Bytes2;

/* JADX INFO: renamed from: k6.r, reason: use source file name */
/* JADX INFO: compiled from: MacWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class MacWrapper implements PrimitiveWrapper<Mac, Mac> {

    /* JADX INFO: renamed from: a */
    public static final Logger f36553a = Logger.getLogger(MacWrapper.class.getName());

    /* JADX INFO: renamed from: b */
    public static final byte[] f36554b = {0};

    /* JADX INFO: renamed from: c */
    public static final MacWrapper f36555c = new MacWrapper();

    /* JADX INFO: renamed from: k6.r$b */
    /* JADX INFO: compiled from: MacWrapper.java */
    public static class b implements Mac {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<Mac> f36556a;

        /* JADX INFO: renamed from: b */
        public final MonitoringClient.a f36557b;

        /* JADX INFO: renamed from: c */
        public final MonitoringClient.a f36558c;

        @Override // p282b6.Mac
        /* JADX INFO: renamed from: a */
        public void mo15628a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f36558c.mo33086a();
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (PrimitiveSet.c<Mac> cVar : this.f36556a.m15636f(bArrCopyOf)) {
                byte[] bArrM37540a = cVar.m15650f().equals(OutputPrefixType.LEGACY) ? Bytes.m37540a(bArr2, MacWrapper.f36554b) : bArr2;
                try {
                    cVar.m15651g().mo15628a(bArrCopyOfRange, bArrM37540a);
                    this.f36558c.mo33087b(cVar.m15648d(), bArrM37540a.length);
                    return;
                } catch (GeneralSecurityException e10) {
                    MacWrapper.f36553a.info("tag prefix matches a key, but cannot verify: " + e10);
                }
            }
            for (PrimitiveSet.c<Mac> cVar2 : this.f36556a.m15638h()) {
                try {
                    cVar2.m15651g().mo15628a(bArr, bArr2);
                    this.f36558c.mo33087b(cVar2.m15648d(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f36558c.mo33086a();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // p282b6.Mac
        /* JADX INFO: renamed from: b */
        public byte[] mo15629b(byte[] bArr) throws GeneralSecurityException {
            if (this.f36556a.m15635e().m15650f().equals(OutputPrefixType.LEGACY)) {
                bArr = Bytes.m37540a(bArr, MacWrapper.f36554b);
            }
            try {
                byte[] bArrM37540a = Bytes.m37540a(this.f36556a.m15635e().m15646b(), this.f36556a.m15635e().m15651g().mo15629b(bArr));
                this.f36557b.mo33087b(this.f36556a.m15635e().m15648d(), bArr.length);
                return bArrM37540a;
            } catch (GeneralSecurityException e10) {
                this.f36557b.mo33086a();
                throw e10;
            }
        }

        public b(PrimitiveSet<Mac> primitiveSet) {
            this.f36556a = primitiveSet;
            if (!primitiveSet.m15639i()) {
                MonitoringClient.a aVar = MonitoringUtil.f36054a;
                this.f36557b = aVar;
                this.f36558c = aVar;
            } else {
                MonitoringClient monitoringClientM33089a = MutableMonitoringRegistry.m33088b().m33089a();
                MonitoringKeysetInfo monitoringKeysetInfoM33083a = MonitoringUtil.m33083a(primitiveSet);
                this.f36557b = monitoringClientM33089a.mo33090a(monitoringKeysetInfoM33083a, "mac", "compute");
                this.f36558c = monitoringClientM33089a.mo33090a(monitoringKeysetInfoM33083a, "mac", "verify");
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m33846f() {
        Registry2.m15670n(f36555c);
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<Mac> mo15654a() {
        return Mac.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<Mac> mo15656c() {
        return Mac.class;
    }

    /* JADX INFO: renamed from: g */
    public final void m33847g(PrimitiveSet<Mac> primitiveSet) throws GeneralSecurityException {
        Iterator<List<PrimitiveSet.c<Mac>>> it = primitiveSet.m15633c().iterator();
        while (it.hasNext()) {
            for (PrimitiveSet.c<Mac> cVar : it.next()) {
                if (cVar.m15647c() instanceof MacKey) {
                    MacKey macKey = (MacKey) cVar.m15647c();
                    Bytes2 bytes2M37773a = Bytes2.m37773a(cVar.m15646b());
                    if (!bytes2M37773a.equals(macKey.mo33767a())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + macKey.mo33768b() + " has wrong output prefix (" + macKey.mo33767a() + ") instead of (" + bytes2M37773a + ")");
                    }
                }
            }
        }
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Mac mo15655b(PrimitiveSet<Mac> primitiveSet) throws GeneralSecurityException {
        m33847g(primitiveSet);
        return new b(primitiveSet);
    }
}
