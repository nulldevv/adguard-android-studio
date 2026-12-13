package p501u9;

import androidx.core.internal.view.SupportMenu;
import androidx.work.PeriodicWorkRequest;
import java.io.IOException;
import java.io.PrintStream;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u9.j1, reason: use source file name */
/* JADX INFO: compiled from: ZoneTransferIn.java */
/* JADX INFO: loaded from: classes3.dex */
public class ZoneTransferIn2 {

    /* JADX INFO: renamed from: a */
    public Name3 f40527a;

    /* JADX INFO: renamed from: b */
    public int f40528b;

    /* JADX INFO: renamed from: c */
    public int f40529c;

    /* JADX INFO: renamed from: d */
    public long f40530d;

    /* JADX INFO: renamed from: e */
    public boolean f40531e;

    /* JADX INFO: renamed from: f */
    public c f40532f;

    /* JADX INFO: renamed from: g */
    public SocketAddress f40533g;

    /* JADX INFO: renamed from: h */
    public SocketAddress f40534h;

    /* JADX INFO: renamed from: i */
    public TCPClient f40535i;

    /* JADX INFO: renamed from: j */
    public TSIG.a f40536j;

    /* JADX INFO: renamed from: k */
    public long f40537k = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;

    /* JADX INFO: renamed from: l */
    public int f40538l;

    /* JADX INFO: renamed from: m */
    public long f40539m;

    /* JADX INFO: renamed from: n */
    public long f40540n;

    /* JADX INFO: renamed from: o */
    public Record f40541o;

    /* JADX INFO: renamed from: p */
    public int f40542p;

    /* JADX INFO: renamed from: u9.j1$a */
    /* JADX INFO: compiled from: ZoneTransferIn.java */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        public List f40543a;

        /* JADX INFO: renamed from: b */
        public List f40544b;

        public a() {
        }

        @Override // p501u9.ZoneTransferIn2.c
        /* JADX INFO: renamed from: a */
        public void mo38689a() {
            this.f40543a = new ArrayList();
        }

        @Override // p501u9.ZoneTransferIn2.c
        /* JADX INFO: renamed from: b */
        public void mo38690b(Record record) {
            b bVar = new b();
            bVar.f40548d.add(record);
            bVar.f40545a = ZoneTransferIn2.m38670h(record);
            this.f40544b.add(bVar);
        }

        @Override // p501u9.ZoneTransferIn2.c
        /* JADX INFO: renamed from: c */
        public void mo38691c(Record record) {
            List list;
            List list2 = this.f40544b;
            if (list2 != null) {
                b bVar = (b) list2.get(list2.size() - 1);
                list = bVar.f40547c.size() > 0 ? bVar.f40547c : bVar.f40548d;
            } else {
                list = this.f40543a;
            }
            list.add(record);
        }

        @Override // p501u9.ZoneTransferIn2.c
        /* JADX INFO: renamed from: d */
        public void mo38692d() {
            this.f40544b = new ArrayList();
        }

        @Override // p501u9.ZoneTransferIn2.c
        /* JADX INFO: renamed from: e */
        public void mo38693e(Record record) {
            List list = this.f40544b;
            b bVar = (b) list.get(list.size() - 1);
            bVar.f40547c.add(record);
            bVar.f40546b = ZoneTransferIn2.m38670h(record);
        }
    }

    /* JADX INFO: renamed from: u9.j1$b */
    /* JADX INFO: compiled from: ZoneTransferIn.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public long f40545a;

        /* JADX INFO: renamed from: b */
        public long f40546b;

        /* JADX INFO: renamed from: c */
        public List f40547c;

        /* JADX INFO: renamed from: d */
        public List f40548d;

        public b() {
            this.f40547c = new ArrayList();
            this.f40548d = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: u9.j1$c */
    /* JADX INFO: compiled from: ZoneTransferIn.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo38689a();

        /* JADX INFO: renamed from: b */
        void mo38690b(Record record);

        /* JADX INFO: renamed from: c */
        void mo38691c(Record record);

        /* JADX INFO: renamed from: d */
        void mo38692d();

        /* JADX INFO: renamed from: e */
        void mo38693e(Record record);
    }

    public ZoneTransferIn2(Name3 name3, int i10, long j10, boolean z9, SocketAddress socketAddress, TSIG tsig) {
        this.f40534h = socketAddress;
        if (name3.m38660p()) {
            this.f40527a = name3;
        } else {
            try {
                this.f40527a = Name3.m38645i(name3, Name3.f40519m);
            } catch (NameTooLongException unused) {
                throw new IllegalArgumentException("ZoneTransferIn: name too long");
            }
        }
        this.f40528b = i10;
        this.f40529c = 1;
        this.f40530d = j10;
        this.f40531e = z9;
        this.f40538l = 0;
    }

    /* JADX INFO: renamed from: h */
    public static long m38670h(Record record) {
        return ((SOARecord) record).m38513J();
    }

    /* JADX INFO: renamed from: j */
    public static ZoneTransferIn2 m38671j(Name3 name3, SocketAddress socketAddress, TSIG tsig) {
        return new ZoneTransferIn2(name3, 252, 0L, false, socketAddress, tsig);
    }

    /* JADX INFO: renamed from: b */
    public final void m38672b() {
        try {
            TCPClient tCPClient = this.f40535i;
            if (tCPClient != null) {
                tCPClient.m38696b();
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m38673c() throws ZoneTransferException, WireParseException {
        m38684p();
        while (this.f40538l != 7) {
            Message4 message4M38680l = m38680l(this.f40535i.m38563g());
            message4M38680l.m38572b().m38503g();
            Record[] recordArrM38576f = message4M38680l.m38576f(1);
            if (this.f40538l == 0) {
                int iM38575e = message4M38680l.m38575e();
                if (iM38575e != 0) {
                    if (this.f40528b == 251 && iM38575e == 4) {
                        m38675e();
                        m38673c();
                        return;
                    }
                    m38674d(Rcode.m38751b(iM38575e));
                }
                Record recordM38574d = message4M38680l.m38574d();
                if (recordM38574d != null && recordM38574d.m38773r() != this.f40528b) {
                    m38674d("invalid question section");
                }
                if (recordArrM38576f.length == 0 && this.f40528b == 251) {
                    m38675e();
                    m38673c();
                    return;
                }
            }
            for (Record record : recordArrM38576f) {
                m38681m(record);
            }
            int i10 = this.f40538l;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m38674d(String str) throws ZoneTransferException {
        throw new ZoneTransferException(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m38675e() throws ZoneTransferException {
        if (!this.f40531e) {
            m38674d("server doesn't support IXFR");
        }
        m38678i("falling back to AXFR");
        this.f40528b = 252;
        this.f40538l = 0;
    }

    /* JADX INFO: renamed from: f */
    public List m38676f() {
        return m38677g().f40543a;
    }

    /* JADX INFO: renamed from: g */
    public final a m38677g() {
        c cVar = this.f40532f;
        if (cVar instanceof a) {
            return (a) cVar;
        }
        throw new IllegalArgumentException("ZoneTransferIn used callback interface");
    }

    /* JADX INFO: renamed from: i */
    public final void m38678i(String str) {
        if (Options2.m38704a("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f40527a);
            stringBuffer.append(": ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m38679k() throws IOException {
        TCPClient tCPClient = new TCPClient(System.currentTimeMillis() + this.f40537k);
        this.f40535i = tCPClient;
        SocketAddress socketAddress = this.f40533g;
        if (socketAddress != null) {
            tCPClient.m38561e(socketAddress);
        }
        this.f40535i.m38562f(this.f40534h);
    }

    /* JADX INFO: renamed from: l */
    public final Message4 m38680l(byte[] bArr) throws WireParseException {
        try {
            return new Message4(bArr);
        } catch (IOException e10) {
            if (e10 instanceof WireParseException) {
                throw ((WireParseException) e10);
            }
            throw new WireParseException("Error parsing message");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m38681m(Record record) throws ZoneTransferException {
        int iM38773r = record.m38773r();
        switch (this.f40538l) {
            case 0:
                if (iM38773r != 6) {
                    m38674d("missing initial SOA");
                }
                this.f40541o = record;
                long jM38670h = m38670h(record);
                this.f40539m = jM38670h;
                if (this.f40528b == 251 && Serial.m38518a(jM38670h, this.f40530d) <= 0) {
                    m38678i("up to date");
                    this.f40538l = 7;
                } else {
                    this.f40538l = 1;
                }
                break;
            case 1:
                if (this.f40528b == 251 && iM38773r == 6 && m38670h(record) == this.f40530d) {
                    this.f40542p = 251;
                    this.f40532f.mo38692d();
                    m38678i("got incremental response");
                    this.f40538l = 2;
                } else {
                    this.f40542p = 252;
                    this.f40532f.mo38689a();
                    this.f40532f.mo38691c(this.f40541o);
                    m38678i("got nonincremental response");
                    this.f40538l = 6;
                }
                m38681m(record);
                break;
            case 2:
                this.f40532f.mo38690b(record);
                this.f40538l = 3;
                break;
            case 3:
                if (iM38773r != 6) {
                    this.f40532f.mo38691c(record);
                } else {
                    this.f40540n = m38670h(record);
                    this.f40538l = 4;
                    m38681m(record);
                }
                break;
            case 4:
                this.f40532f.mo38693e(record);
                this.f40538l = 5;
                break;
            case 5:
                if (iM38773r == 6) {
                    long jM38670h2 = m38670h(record);
                    if (jM38670h2 == this.f40539m) {
                        this.f40538l = 7;
                    } else if (jM38670h2 == this.f40540n) {
                        this.f40538l = 2;
                        m38681m(record);
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("IXFR out of sync: expected serial ");
                        stringBuffer.append(this.f40540n);
                        stringBuffer.append(" , got ");
                        stringBuffer.append(jM38670h2);
                        m38674d(stringBuffer.toString());
                    }
                }
                this.f40532f.mo38691c(record);
                break;
            case 6:
                if (iM38773r != 1 || record.m38769l() == this.f40529c) {
                    this.f40532f.mo38691c(record);
                    if (iM38773r == 6) {
                        this.f40538l = 7;
                    }
                }
                break;
            case 7:
                m38674d("extra data");
                break;
            default:
                m38674d("invalid state");
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public List m38682n() {
        a aVar = new a();
        m38683o(aVar);
        return aVar.f40543a != null ? aVar.f40543a : aVar.f40544b;
    }

    /* JADX INFO: renamed from: o */
    public void m38683o(c cVar) {
        this.f40532f = cVar;
        try {
            m38679k();
            m38673c();
        } finally {
            m38672b();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m38684p() {
        Record recordM38759t = Record.m38759t(this.f40527a, this.f40528b, this.f40529c);
        Message4 message4 = new Message4();
        message4.m38572b().m38509n(0);
        message4.m38571a(recordM38759t, 0);
        if (this.f40528b == 251) {
            Name3 name3 = this.f40527a;
            int i10 = this.f40529c;
            Name3 name4 = Name3.f40519m;
            message4.m38571a(new SOARecord(name3, i10, 0L, name4, name4, this.f40530d, 0L, 0L, 0L, 0L), 2);
        }
        this.f40535i.m38564h(message4.m38585q(SupportMenu.USER_MASK));
    }

    /* JADX INFO: renamed from: q */
    public void m38685q(SocketAddress socketAddress) {
        this.f40533g = socketAddress;
    }

    /* JADX INFO: renamed from: r */
    public void m38686r(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("timeout cannot be negative");
        }
        this.f40537k = ((long) i10) * 1000;
    }
}
