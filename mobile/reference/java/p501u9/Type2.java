package p501u9;

import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.joran.action.ActionConst;
import java.util.HashMap;

/* JADX INFO: renamed from: u9.X0, reason: use source file name */
/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Type2 {

    /* JADX INFO: renamed from: a */
    public static a f40445a;

    /* JADX INFO: renamed from: u9.X0$a */
    /* JADX INFO: compiled from: Type.java */
    public static class a extends Mnemonic {

        /* JADX INFO: renamed from: i */
        public HashMap f40446i;

        public a() {
            super("Type", 2);
            m38601i("TYPE");
            this.f40446i = new HashMap();
        }

        @Override // p501u9.Mnemonic
        /* JADX INFO: renamed from: d */
        public void mo38590d(int i10) {
            Type2.m38586a(i10);
        }

        /* JADX INFO: renamed from: k */
        public void m38591k(int i10, String str, Record record) {
            super.m38594a(i10, str);
            this.f40446i.put(Mnemonic.m38593j(i10), record);
        }

        /* JADX INFO: renamed from: l */
        public Record m38592l(int i10) {
            mo38590d(i10);
            return (Record) this.f40446i.get(Mnemonic.m38593j(i10));
        }
    }

    static {
        a aVar = new a();
        f40445a = aVar;
        aVar.m38591k(1, "A", new ARecord());
        f40445a.m38591k(2, "NS", new NSRecord());
        f40445a.m38591k(3, "MD", new MDRecord());
        f40445a.m38591k(4, "MF", new MFRecord());
        f40445a.m38591k(5, "CNAME", new CNAMERecord());
        f40445a.m38591k(6, "SOA", new SOARecord());
        f40445a.m38591k(7, "MB", new MBRecord());
        f40445a.m38591k(8, "MG", new MGRecord());
        f40445a.m38591k(9, "MR", new MRRecord());
        f40445a.m38591k(10, ActionConst.NULL, new NULLRecord());
        f40445a.m38591k(11, "WKS", new WKSRecord());
        f40445a.m38591k(12, "PTR", new PTRRecord());
        f40445a.m38591k(13, "HINFO", new HINFORecord());
        f40445a.m38591k(14, "MINFO", new MINFORecord());
        f40445a.m38591k(15, "MX", new MXRecord());
        f40445a.m38591k(16, "TXT", new TXTRecord());
        f40445a.m38591k(17, "RP", new RPRecord());
        f40445a.m38591k(18, "AFSDB", new AFSDBRecord());
        f40445a.m38591k(19, "X25", new X25Record());
        f40445a.m38591k(20, "ISDN", new ISDNRecord());
        f40445a.m38591k(21, "RT", new RTRecord());
        f40445a.m38591k(22, "NSAP", new NSAPRecord());
        f40445a.m38591k(23, "NSAP-PTR", new NSAP_PTRRecord());
        f40445a.m38591k(24, "SIG", new SIGRecord());
        f40445a.m38591k(25, "KEY", new KEYRecord());
        f40445a.m38591k(26, "PX", new PXRecord());
        f40445a.m38591k(27, "GPOS", new GPOSRecord());
        f40445a.m38591k(28, "AAAA", new AAAARecord());
        f40445a.m38591k(29, "LOC", new LOCRecord());
        f40445a.m38591k(30, "NXT", new NXTRecord());
        f40445a.m38594a(31, "EID");
        f40445a.m38594a(32, "NIMLOC");
        f40445a.m38591k(33, "SRV", new SRVRecord());
        f40445a.m38594a(34, "ATMA");
        f40445a.m38591k(35, "NAPTR", new NAPTRRecord());
        f40445a.m38591k(36, "KX", new KXRecord());
        f40445a.m38591k(37, "CERT", new CERTRecord());
        f40445a.m38591k(38, "A6", new A6Record());
        f40445a.m38591k(39, "DNAME", new DNAMERecord());
        f40445a.m38591k(41, "OPT", new OPTRecord());
        f40445a.m38591k(42, "APL", new APLRecord2());
        f40445a.m38591k(43, "DS", new DSRecord());
        f40445a.m38591k(44, "SSHFP", new SSHFPRecord());
        f40445a.m38591k(45, "IPSECKEY", new IPSECKEYRecord());
        f40445a.m38591k(46, "RRSIG", new RRSIGRecord());
        f40445a.m38591k(47, "NSEC", new NSECRecord());
        f40445a.m38591k(48, "DNSKEY", new DNSKEYRecord());
        f40445a.m38591k(49, "DHCID", new DHCIDRecord());
        f40445a.m38591k(50, "NSEC3", new NSEC3Record());
        f40445a.m38591k(51, "NSEC3PARAM", new NSEC3PARAMRecord());
        f40445a.m38591k(52, "TLSA", new TLSARecord());
        f40445a.m38591k(99, "SPF", new SPFRecord());
        f40445a.m38591k(249, "TKEY", new TKEYRecord());
        f40445a.m38591k(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, "TSIG", new TSIGRecord());
        f40445a.m38594a(251, "IXFR");
        f40445a.m38594a(252, "AXFR");
        f40445a.m38594a(253, "MAILB");
        f40445a.m38594a(254, "MAILA");
        f40445a.m38594a(255, "ANY");
        f40445a.m38591k(256, "URI", new URIRecord());
        f40445a.m38591k(32769, "DLV", new DLVRecord());
    }

    /* JADX INFO: renamed from: a */
    public static void m38586a(int i10) {
        if (i10 < 0 || i10 > 65535) {
            throw new InvalidTypeException(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Record m38587b(int i10) {
        return f40445a.m38592l(i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38588c(int i10) {
        if (i10 == 41) {
            return false;
        }
        switch (i10) {
            case 249:
            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
            case 251:
            case 252:
            case 253:
            case 254:
            case 255:
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m38589d(int i10) {
        return f40445a.m38597e(i10);
    }
}
