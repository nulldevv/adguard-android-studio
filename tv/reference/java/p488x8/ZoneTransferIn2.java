package p488x8;

import androidx.core.internal.view.SupportMenu;
import androidx.work.PeriodicWorkRequest;
import java.io.IOException;
import java.io.PrintStream;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: x8.j1, reason: use source file name */
/* JADX INFO: compiled from: ZoneTransferIn.java */
/* JADX INFO: loaded from: classes3.dex */
public class ZoneTransferIn2 {

    /* JADX INFO: renamed from: a */
    public Name3 f21619a;

    /* JADX INFO: renamed from: b */
    public int f21620b;

    /* JADX INFO: renamed from: c */
    public int f21621c;

    /* JADX INFO: renamed from: d */
    public long f21622d;

    /* JADX INFO: renamed from: e */
    public boolean f21623e;

    /* JADX INFO: renamed from: f */
    public c f21624f;

    /* JADX INFO: renamed from: g */
    public SocketAddress f21625g;

    /* JADX INFO: renamed from: h */
    public SocketAddress f21626h;

    /* JADX INFO: renamed from: i */
    public TCPClient f21627i;

    /* JADX INFO: renamed from: j */
    public TSIG.a f21628j;

    /* JADX INFO: renamed from: k */
    public long f21629k = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;

    /* JADX INFO: renamed from: l */
    public int f21630l;

    /* JADX INFO: renamed from: m */
    public long f21631m;

    /* JADX INFO: renamed from: n */
    public long f21632n;

    /* JADX INFO: renamed from: o */
    public Record f21633o;

    /* JADX INFO: renamed from: p */
    public int f21634p;

    /* JADX INFO: renamed from: x8.j1$a */
    /* JADX INFO: compiled from: ZoneTransferIn.java */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        public List f21635a;

        /* JADX INFO: renamed from: b */
        public List f21636b;

        public a() {
        }

        @Override // p488x8.ZoneTransferIn2.c
        /* JADX INFO: renamed from: a */
        public void mo26001a(Record record) {
            List list = this.f21636b;
            b bVar = (b) list.get(list.size() - 1);
            bVar.f21639c.add(record);
            bVar.f21638b = ZoneTransferIn2.m25982h(record);
        }

        @Override // p488x8.ZoneTransferIn2.c
        /* JADX INFO: renamed from: b */
        public void mo26002b() {
            this.f21635a = new ArrayList();
        }

        @Override // p488x8.ZoneTransferIn2.c
        /* JADX INFO: renamed from: c */
        public void mo26003c() {
            this.f21636b = new ArrayList();
        }

        @Override // p488x8.ZoneTransferIn2.c
        /* JADX INFO: renamed from: d */
        public void mo26004d(Record record) {
            b bVar = new b();
            bVar.f21640d.add(record);
            bVar.f21637a = ZoneTransferIn2.m25982h(record);
            this.f21636b.add(bVar);
        }

        @Override // p488x8.ZoneTransferIn2.c
        /* JADX INFO: renamed from: e */
        public void mo26005e(Record record) {
            List list;
            List list2 = this.f21636b;
            if (list2 != null) {
                b bVar = (b) list2.get(list2.size() - 1);
                list = bVar.f21639c.size() > 0 ? bVar.f21639c : bVar.f21640d;
            } else {
                list = this.f21635a;
            }
            list.add(record);
        }
    }

    /* JADX INFO: renamed from: x8.j1$b */
    /* JADX INFO: compiled from: ZoneTransferIn.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public long f21637a;

        /* JADX INFO: renamed from: b */
        public long f21638b;

        /* JADX INFO: renamed from: c */
        public List f21639c;

        /* JADX INFO: renamed from: d */
        public List f21640d;

        public b() {
            this.f21639c = new ArrayList();
            this.f21640d = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: x8.j1$c */
    /* JADX INFO: compiled from: ZoneTransferIn.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo26001a(Record record);

        /* JADX INFO: renamed from: b */
        void mo26002b();

        /* JADX INFO: renamed from: c */
        void mo26003c();

        /* JADX INFO: renamed from: d */
        void mo26004d(Record record);

        /* JADX INFO: renamed from: e */
        void mo26005e(Record record);
    }

    public ZoneTransferIn2(Name3 name3, int i9, long j9, boolean z9, SocketAddress socketAddress, TSIG tsig) {
        this.f21626h = socketAddress;
        if (name3.m25972q()) {
            this.f21619a = name3;
        } else {
            try {
                this.f21619a = Name3.m25957i(name3, Name3.f21611m);
            } catch (NameTooLongException unused) {
                throw new IllegalArgumentException("ZoneTransferIn: name too long");
            }
        }
        this.f21620b = i9;
        this.f21621c = 1;
        this.f21622d = j9;
        this.f21623e = z9;
        this.f21630l = 0;
    }

    /* JADX INFO: renamed from: h */
    public static long m25982h(Record record) {
        return ((SOARecord) record).m25825J();
    }

    /* JADX INFO: renamed from: j */
    public static ZoneTransferIn2 m25983j(Name3 name3, SocketAddress socketAddress, TSIG tsig) {
        return new ZoneTransferIn2(name3, 252, 0L, false, socketAddress, tsig);
    }

    /* JADX INFO: renamed from: b */
    public final void m25984b() {
        try {
            TCPClient tCPClient = this.f21627i;
            if (tCPClient != null) {
                tCPClient.m26008b();
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m25985c() throws ZoneTransferException, WireParseException {
        m25996p();
        while (this.f21630l != 7) {
            Message4 message4M25992l = m25992l(this.f21627i.m25875g());
            message4M25992l.m25884b().m25815g();
            Record[] recordArrM25888f = message4M25992l.m25888f(1);
            if (this.f21630l == 0) {
                int iM25887e = message4M25992l.m25887e();
                if (iM25887e != 0) {
                    if (this.f21620b == 251 && iM25887e == 4) {
                        m25987e();
                        m25985c();
                        return;
                    }
                    m25986d(Rcode.m26063b(iM25887e));
                }
                Record recordM25886d = message4M25992l.m25886d();
                if (recordM25886d != null && recordM25886d.m26085s() != this.f21620b) {
                    m25986d("invalid question section");
                }
                if (recordArrM25888f.length == 0 && this.f21620b == 251) {
                    m25987e();
                    m25985c();
                    return;
                }
            }
            for (Record record : recordArrM25888f) {
                m25993m(record);
            }
            int i9 = this.f21630l;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m25986d(String str) throws ZoneTransferException {
        throw new ZoneTransferException(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m25987e() throws ZoneTransferException {
        if (!this.f21623e) {
            m25986d("server doesn't support IXFR");
        }
        m25990i("falling back to AXFR");
        this.f21620b = 252;
        this.f21630l = 0;
    }

    /* JADX INFO: renamed from: f */
    public List m25988f() {
        return m25989g().f21635a;
    }

    /* JADX INFO: renamed from: g */
    public final a m25989g() {
        c cVar = this.f21624f;
        if (cVar instanceof a) {
            return (a) cVar;
        }
        throw new IllegalArgumentException("ZoneTransferIn used callback interface");
    }

    /* JADX INFO: renamed from: i */
    public final void m25990i(String str) {
        if (Options2.m26016a("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f21619a);
            stringBuffer.append(": ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m25991k() throws IOException {
        TCPClient tCPClient = new TCPClient(System.currentTimeMillis() + this.f21629k);
        this.f21627i = tCPClient;
        SocketAddress socketAddress = this.f21625g;
        if (socketAddress != null) {
            tCPClient.m25873e(socketAddress);
        }
        this.f21627i.m25874f(this.f21626h);
    }

    /* JADX INFO: renamed from: l */
    public final Message4 m25992l(byte[] bArr) throws WireParseException {
        try {
            return new Message4(bArr);
        } catch (IOException e9) {
            if (e9 instanceof WireParseException) {
                throw ((WireParseException) e9);
            }
            throw new WireParseException("Error parsing message");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m25993m(Record record) throws ZoneTransferException {
        int iM26085s = record.m26085s();
        switch (this.f21630l) {
            case 0:
                if (iM26085s != 6) {
                    m25986d("missing initial SOA");
                }
                this.f21633o = record;
                long jM25982h = m25982h(record);
                this.f21631m = jM25982h;
                if (this.f21620b == 251 && Serial.m25830a(jM25982h, this.f21622d) <= 0) {
                    m25990i("up to date");
                    this.f21630l = 7;
                } else {
                    this.f21630l = 1;
                }
                break;
            case 1:
                if (this.f21620b == 251 && iM26085s == 6 && m25982h(record) == this.f21622d) {
                    this.f21634p = 251;
                    this.f21624f.mo26003c();
                    m25990i("got incremental response");
                    this.f21630l = 2;
                } else {
                    this.f21634p = 252;
                    this.f21624f.mo26002b();
                    this.f21624f.mo26005e(this.f21633o);
                    m25990i("got nonincremental response");
                    this.f21630l = 6;
                }
                m25993m(record);
                break;
            case 2:
                this.f21624f.mo26004d(record);
                this.f21630l = 3;
                break;
            case 3:
                if (iM26085s != 6) {
                    this.f21624f.mo26005e(record);
                } else {
                    this.f21632n = m25982h(record);
                    this.f21630l = 4;
                    m25993m(record);
                }
                break;
            case 4:
                this.f21624f.mo26001a(record);
                this.f21630l = 5;
                break;
            case 5:
                if (iM26085s == 6) {
                    long jM25982h2 = m25982h(record);
                    if (jM25982h2 == this.f21631m) {
                        this.f21630l = 7;
                    } else if (jM25982h2 == this.f21632n) {
                        this.f21630l = 2;
                        m25993m(record);
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("IXFR out of sync: expected serial ");
                        stringBuffer.append(this.f21632n);
                        stringBuffer.append(" , got ");
                        stringBuffer.append(jM25982h2);
                        m25986d(stringBuffer.toString());
                    }
                }
                this.f21624f.mo26005e(record);
                break;
            case 6:
                if (iM26085s != 1 || record.m26081l() == this.f21621c) {
                    this.f21624f.mo26005e(record);
                    if (iM26085s == 6) {
                        this.f21630l = 7;
                    }
                }
                break;
            case 7:
                m25986d("extra data");
                break;
            default:
                m25986d("invalid state");
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public List m25994n() {
        a aVar = new a();
        m25995o(aVar);
        return aVar.f21635a != null ? aVar.f21635a : aVar.f21636b;
    }

    /* JADX INFO: renamed from: o */
    public void m25995o(c cVar) {
        this.f21624f = cVar;
        try {
            m25991k();
            m25985c();
        } finally {
            m25984b();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m25996p() {
        Record recordM26071t = Record.m26071t(this.f21619a, this.f21620b, this.f21621c);
        Message4 message4 = new Message4();
        message4.m25884b().m25821n(0);
        message4.m25883a(recordM26071t, 0);
        if (this.f21620b == 251) {
            Name3 name3 = this.f21619a;
            int i9 = this.f21621c;
            Name3 name4 = Name3.f21611m;
            message4.m25883a(new SOARecord(name3, i9, 0L, name4, name4, this.f21622d, 0L, 0L, 0L, 0L), 2);
        }
        this.f21627i.m25876h(message4.m25897q(SupportMenu.USER_MASK));
    }

    /* JADX INFO: renamed from: q */
    public void m25997q(SocketAddress socketAddress) {
        this.f21625g = socketAddress;
    }

    /* JADX INFO: renamed from: r */
    public void m25998r(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("timeout cannot be negative");
        }
        this.f21629k = ((long) i9) * 1000;
    }
}
