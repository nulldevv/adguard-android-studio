package p488x8;

import androidx.core.internal.view.SupportMenu;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x8.L0, reason: use source file name */
/* JADX INFO: compiled from: SimpleResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class SimpleResolver implements Resolver2 {

    /* JADX INFO: renamed from: g */
    public static String f21461g = "localhost";

    /* JADX INFO: renamed from: h */
    public static int f21462h;

    /* JADX INFO: renamed from: a */
    public InetSocketAddress f21463a;

    /* JADX INFO: renamed from: b */
    public InetSocketAddress f21464b;

    /* JADX INFO: renamed from: c */
    public boolean f21465c;

    /* JADX INFO: renamed from: d */
    public boolean f21466d;

    /* JADX INFO: renamed from: e */
    public OPTRecord f21467e;

    /* JADX INFO: renamed from: f */
    public long f21468f;

    public SimpleResolver(String str) {
        this.f21468f = 10000L;
        if (str == null && (str = ResolverConfig.m26105p().m26124u()) == null) {
            str = f21461g;
        }
        this.f21463a = new InetSocketAddress(str.equals("0") ? InetAddress.getLocalHost() : InetAddress.getByName(str), 53);
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: a */
    public void mo25843a(int i9) {
        mo25845c(i9, 0);
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: b */
    public Message4 mo25844b(Message4 message4) throws WireParseException {
        Record recordM25886d;
        if (Options2.m26016a("verbose")) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Sending to ");
            stringBuffer.append(this.f21463a.getAddress().getHostAddress());
            stringBuffer.append(":");
            stringBuffer.append(this.f21463a.getPort());
            printStream.println(stringBuffer.toString());
        }
        if (message4.m25884b().m25814f() == 0 && (recordM25886d = message4.m25886d()) != null && recordM25886d.m26085s() == 252) {
            return m25851i(message4);
        }
        Message4 message5 = (Message4) message4.clone();
        m25847e(message5);
        byte[] bArrM25897q = message5.m25897q(SupportMenu.USER_MASK);
        int iM25849g = m25849g(message5);
        long jCurrentTimeMillis = System.currentTimeMillis() + this.f21468f;
        boolean z9 = false;
        while (true) {
            boolean z10 = (this.f21465c || bArrM25897q.length > iM25849g) ? true : z9;
            byte[] bArrM25871i = z10 ? TCPClient.m25871i(this.f21464b, this.f21463a, bArrM25897q, jCurrentTimeMillis) : UDPClient2.m25921k(this.f21464b, this.f21463a, bArrM25897q, iM25849g, jCurrentTimeMillis);
            if (bArrM25871i.length < 12) {
                throw new WireParseException("invalid DNS header - too short");
            }
            int i9 = ((bArrM25871i[0] & 255) << 8) + (bArrM25871i[1] & 255);
            int iM25813e = message5.m25884b().m25813e();
            if (i9 != iM25813e) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("invalid message id: expected ");
                stringBuffer2.append(iM25813e);
                stringBuffer2.append("; got id ");
                stringBuffer2.append(i9);
                String string = stringBuffer2.toString();
                if (z10) {
                    throw new WireParseException(string);
                }
                if (Options2.m26016a("verbose")) {
                    System.err.println(string);
                }
                z9 = z10;
            } else {
                Message4 message4M25850h = m25850h(bArrM25871i);
                m25852j(message5, message4M25850h, bArrM25871i, null);
                if (z10 || this.f21466d || !message4M25850h.m25884b().m25811c(6)) {
                    return message4M25850h;
                }
                z9 = true;
            }
        }
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: c */
    public void mo25845c(int i9, int i10) {
        this.f21468f = (((long) i9) * 1000) + ((long) i10);
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: d */
    public Object mo25846d(Message4 message4, ResolverListener resolverListener) {
        Integer num;
        synchronized (this) {
            int i9 = f21462h;
            f21462h = i9 + 1;
            num = new Integer(i9);
        }
        Record recordM25886d = message4.m25886d();
        String string = recordM25886d != null ? recordM25886d.m26082o().toString() : "(none)";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getClass());
        stringBuffer.append(": ");
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        ResolveThread resolveThread = new ResolveThread(this, message4, num, resolverListener);
        resolveThread.setName(string2);
        resolveThread.setDaemon(true);
        resolveThread.start();
        return num;
    }

    /* JADX INFO: renamed from: e */
    public final void m25847e(Message4 message4) {
        if (this.f21467e == null || message4.m25885c() != null) {
            return;
        }
        message4.m25883a(this.f21467e, 3);
    }

    /* JADX INFO: renamed from: f */
    public long m25848f() {
        return this.f21468f;
    }

    /* JADX INFO: renamed from: g */
    public final int m25849g(Message4 message4) {
        OPTRecord oPTRecordM25885c = message4.m25885c();
        if (oPTRecordM25885c == null) {
            return 512;
        }
        return oPTRecordM25885c.m26011K();
    }

    /* JADX INFO: renamed from: h */
    public final Message4 m25850h(byte[] bArr) throws WireParseException {
        try {
            return new Message4(bArr);
        } catch (IOException e9) {
            e = e9;
            if (Options2.m26016a("verbose")) {
                e.printStackTrace();
            }
            if (!(e instanceof WireParseException)) {
                e = new WireParseException("Error parsing message");
            }
            throw ((WireParseException) e);
        }
    }

    /* JADX INFO: renamed from: i */
    public final Message4 m25851i(Message4 message4) throws WireParseException {
        ZoneTransferIn2 zoneTransferIn2M25983j = ZoneTransferIn2.m25983j(message4.m25886d().m26082o(), this.f21463a, null);
        zoneTransferIn2M25983j.m25998r((int) (m25848f() / 1000));
        zoneTransferIn2M25983j.m25997q(this.f21464b);
        try {
            zoneTransferIn2M25983j.m25994n();
            List listM25988f = zoneTransferIn2M25983j.m25988f();
            Message4 message5 = new Message4(message4.m25884b().m25813e());
            message5.m25884b().m25819l(5);
            message5.m25884b().m25819l(0);
            message5.m25883a(message4.m25886d(), 0);
            Iterator it = listM25988f.iterator();
            while (it.hasNext()) {
                message5.m25883a((Record) it.next(), 1);
            }
            return message5;
        } catch (ZoneTransferException e9) {
            throw new WireParseException(e9.getMessage());
        }
    }

    public SimpleResolver() {
        this(null);
    }

    /* JADX INFO: renamed from: j */
    public final void m25852j(Message4 message4, Message4 message5, byte[] bArr, TSIG tsig) {
    }
}
