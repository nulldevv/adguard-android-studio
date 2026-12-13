package p315g5;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import p212X4.Mac;
import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;
import p212X4.Registry2;
import p305f5.MonitoringUtil;
import p305f5.MutableMonitoringRegistry;
import p335i5.MonitoringClient;
import p335i5.MonitoringKeysetInfo;
import p355k5.OutputPrefixType;
import p375m5.Bytes;
import p385n5.Bytes2;

/* JADX INFO: renamed from: g5.r, reason: use source file name */
/* JADX INFO: compiled from: MacWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class MacWrapper implements PrimitiveWrapper<Mac, Mac> {

    /* JADX INFO: renamed from: a */
    public static final Logger f13492a = Logger.getLogger(MacWrapper.class.getName());

    /* JADX INFO: renamed from: b */
    public static final byte[] f13493b = {0};

    /* JADX INFO: renamed from: c */
    public static final MacWrapper f13494c = new MacWrapper();

    /* JADX INFO: renamed from: g5.r$b */
    /* JADX INFO: compiled from: MacWrapper.java */
    public static class b implements Mac {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<Mac> f13495a;

        /* JADX INFO: renamed from: b */
        public final MonitoringClient.a f13496b;

        /* JADX INFO: renamed from: c */
        public final MonitoringClient.a f13497c;

        @Override // p212X4.Mac
        /* JADX INFO: renamed from: a */
        public void mo7620a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f13497c.mo14856a();
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (PrimitiveSet.c<Mac> cVar : this.f13495a.m7628f(bArrCopyOf)) {
                byte[] bArrM21535a = cVar.m7642f().equals(OutputPrefixType.LEGACY) ? Bytes.m21535a(bArr2, MacWrapper.f13493b) : bArr2;
                try {
                    cVar.m7643g().mo7620a(bArrCopyOfRange, bArrM21535a);
                    this.f13497c.mo14857b(cVar.m7640d(), bArrM21535a.length);
                    return;
                } catch (GeneralSecurityException e9) {
                    MacWrapper.f13492a.info("tag prefix matches a key, but cannot verify: " + e9);
                }
            }
            for (PrimitiveSet.c<Mac> cVar2 : this.f13495a.m7630h()) {
                try {
                    cVar2.m7643g().mo7620a(bArr, bArr2);
                    this.f13497c.mo14857b(cVar2.m7640d(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f13497c.mo14856a();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // p212X4.Mac
        /* JADX INFO: renamed from: b */
        public byte[] mo7621b(byte[] bArr) throws GeneralSecurityException {
            if (this.f13495a.m7627e().m7642f().equals(OutputPrefixType.LEGACY)) {
                bArr = Bytes.m21535a(bArr, MacWrapper.f13493b);
            }
            try {
                byte[] bArrM21535a = Bytes.m21535a(this.f13495a.m7627e().m7638b(), this.f13495a.m7627e().m7643g().mo7621b(bArr));
                this.f13496b.mo14857b(this.f13495a.m7627e().m7640d(), bArr.length);
                return bArrM21535a;
            } catch (GeneralSecurityException e9) {
                this.f13496b.mo14856a();
                throw e9;
            }
        }

        public b(PrimitiveSet<Mac> primitiveSet) {
            this.f13495a = primitiveSet;
            if (!primitiveSet.m7631i()) {
                MonitoringClient.a aVar = MonitoringUtil.f13182a;
                this.f13496b = aVar;
                this.f13497c = aVar;
            } else {
                MonitoringClient monitoringClientM14859a = MutableMonitoringRegistry.m14858b().m14859a();
                MonitoringKeysetInfo monitoringKeysetInfoM14853a = MonitoringUtil.m14853a(primitiveSet);
                this.f13496b = monitoringClientM14859a.mo14860a(monitoringKeysetInfoM14853a, "mac", "compute");
                this.f13497c = monitoringClientM14859a.mo14860a(monitoringKeysetInfoM14853a, "mac", "verify");
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m15180f() {
        Registry2.m7662n(f13494c);
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<Mac> mo7646a() {
        return Mac.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<Mac> mo7648c() {
        return Mac.class;
    }

    /* JADX INFO: renamed from: g */
    public final void m15181g(PrimitiveSet<Mac> primitiveSet) throws GeneralSecurityException {
        Iterator<List<PrimitiveSet.c<Mac>>> it = primitiveSet.m7625c().iterator();
        while (it.hasNext()) {
            for (PrimitiveSet.c<Mac> cVar : it.next()) {
                if (cVar.m7639c() instanceof MacKey) {
                    MacKey macKey = (MacKey) cVar.m7639c();
                    Bytes2 bytes2M21870a = Bytes2.m21870a(cVar.m7638b());
                    if (!bytes2M21870a.equals(macKey.mo15101a())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + macKey.mo15102b() + " has wrong output prefix (" + macKey.mo15101a() + ") instead of (" + bytes2M21870a + ")");
                    }
                }
            }
        }
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Mac mo7647b(PrimitiveSet<Mac> primitiveSet) throws GeneralSecurityException {
        m15181g(primitiveSet);
        return new b(primitiveSet);
    }
}
