package p488x8;

import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.joran.action.ActionConst;
import java.util.HashMap;

/* JADX INFO: renamed from: x8.X0, reason: use source file name */
/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Type2 {

    /* JADX INFO: renamed from: a */
    public static a f21537a;

    /* JADX INFO: renamed from: x8.X0$a */
    /* JADX INFO: compiled from: Type.java */
    public static class a extends Mnemonic {

        /* JADX INFO: renamed from: i */
        public HashMap f21538i;

        public a() {
            super("Type", 2);
            m25913i("TYPE");
            this.f21538i = new HashMap();
        }

        @Override // p488x8.Mnemonic
        /* JADX INFO: renamed from: d */
        public void mo25902d(int i9) {
            Type2.m25898a(i9);
        }

        /* JADX INFO: renamed from: k */
        public void m25903k(int i9, String str, Record record) {
            super.m25906a(i9, str);
            this.f21538i.put(Mnemonic.m25905j(i9), record);
        }

        /* JADX INFO: renamed from: l */
        public Record m25904l(int i9) {
            mo25902d(i9);
            return (Record) this.f21538i.get(Mnemonic.m25905j(i9));
        }
    }

    static {
        a aVar = new a();
        f21537a = aVar;
        aVar.m25903k(1, "A", new ARecord());
        f21537a.m25903k(2, "NS", new NSRecord());
        f21537a.m25903k(3, "MD", new MDRecord());
        f21537a.m25903k(4, "MF", new MFRecord());
        f21537a.m25903k(5, "CNAME", new CNAMERecord());
        f21537a.m25903k(6, "SOA", new SOARecord());
        f21537a.m25903k(7, "MB", new MBRecord());
        f21537a.m25903k(8, "MG", new MGRecord());
        f21537a.m25903k(9, "MR", new MRRecord());
        f21537a.m25903k(10, ActionConst.NULL, new NULLRecord());
        f21537a.m25903k(11, "WKS", new WKSRecord());
        f21537a.m25903k(12, "PTR", new PTRRecord());
        f21537a.m25903k(13, "HINFO", new HINFORecord());
        f21537a.m25903k(14, "MINFO", new MINFORecord());
        f21537a.m25903k(15, "MX", new MXRecord());
        f21537a.m25903k(16, "TXT", new TXTRecord());
        f21537a.m25903k(17, "RP", new RPRecord());
        f21537a.m25903k(18, "AFSDB", new AFSDBRecord());
        f21537a.m25903k(19, "X25", new X25Record());
        f21537a.m25903k(20, "ISDN", new ISDNRecord());
        f21537a.m25903k(21, "RT", new RTRecord());
        f21537a.m25903k(22, "NSAP", new NSAPRecord());
        f21537a.m25903k(23, "NSAP-PTR", new NSAP_PTRRecord());
        f21537a.m25903k(24, "SIG", new SIGRecord());
        f21537a.m25903k(25, "KEY", new KEYRecord());
        f21537a.m25903k(26, "PX", new PXRecord());
        f21537a.m25903k(27, "GPOS", new GPOSRecord());
        f21537a.m25903k(28, "AAAA", new AAAARecord());
        f21537a.m25903k(29, "LOC", new LOCRecord());
        f21537a.m25903k(30, "NXT", new NXTRecord());
        f21537a.m25906a(31, "EID");
        f21537a.m25906a(32, "NIMLOC");
        f21537a.m25903k(33, "SRV", new SRVRecord());
        f21537a.m25906a(34, "ATMA");
        f21537a.m25903k(35, "NAPTR", new NAPTRRecord());
        f21537a.m25903k(36, "KX", new KXRecord());
        f21537a.m25903k(37, "CERT", new CERTRecord());
        f21537a.m25903k(38, "A6", new A6Record());
        f21537a.m25903k(39, "DNAME", new DNAMERecord());
        f21537a.m25903k(41, "OPT", new OPTRecord());
        f21537a.m25903k(42, "APL", new APLRecord2());
        f21537a.m25903k(43, "DS", new DSRecord());
        f21537a.m25903k(44, "SSHFP", new SSHFPRecord());
        f21537a.m25903k(45, "IPSECKEY", new IPSECKEYRecord());
        f21537a.m25903k(46, "RRSIG", new RRSIGRecord());
        f21537a.m25903k(47, "NSEC", new NSECRecord());
        f21537a.m25903k(48, "DNSKEY", new DNSKEYRecord());
        f21537a.m25903k(49, "DHCID", new DHCIDRecord());
        f21537a.m25903k(50, "NSEC3", new NSEC3Record());
        f21537a.m25903k(51, "NSEC3PARAM", new NSEC3PARAMRecord());
        f21537a.m25903k(52, "TLSA", new TLSARecord());
        f21537a.m25903k(99, "SPF", new SPFRecord());
        f21537a.m25903k(249, "TKEY", new TKEYRecord());
        f21537a.m25903k(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, "TSIG", new TSIGRecord());
        f21537a.m25906a(251, "IXFR");
        f21537a.m25906a(252, "AXFR");
        f21537a.m25906a(253, "MAILB");
        f21537a.m25906a(254, "MAILA");
        f21537a.m25906a(255, "ANY");
        f21537a.m25903k(256, "URI", new URIRecord());
        f21537a.m25903k(32769, "DLV", new DLVRecord());
    }

    /* JADX INFO: renamed from: a */
    public static void m25898a(int i9) {
        if (i9 < 0 || i9 > 65535) {
            throw new InvalidTypeException(i9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Record m25899b(int i9) {
        return f21537a.m25904l(i9);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25900c(int i9) {
        if (i9 == 41) {
            return false;
        }
        switch (i9) {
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
    public static String m25901d(int i9) {
        return f21537a.m25909e(i9);
    }
}
