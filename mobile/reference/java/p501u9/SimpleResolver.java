package p501u9;

import androidx.core.internal.view.SupportMenu;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: u9.L0, reason: use source file name */
/* JADX INFO: compiled from: SimpleResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class SimpleResolver implements Resolver2 {

    /* JADX INFO: renamed from: g */
    public static String f40369g = "localhost";

    /* JADX INFO: renamed from: h */
    public static int f40370h;

    /* JADX INFO: renamed from: a */
    public InetSocketAddress f40371a;

    /* JADX INFO: renamed from: b */
    public InetSocketAddress f40372b;

    /* JADX INFO: renamed from: c */
    public boolean f40373c;

    /* JADX INFO: renamed from: d */
    public boolean f40374d;

    /* JADX INFO: renamed from: e */
    public OPTRecord f40375e;

    /* JADX INFO: renamed from: f */
    public long f40376f;

    public SimpleResolver(String str) {
        this.f40376f = 10000L;
        if (str == null && (str = ResolverConfig.m38793p().m38812u()) == null) {
            str = f40369g;
        }
        this.f40371a = new InetSocketAddress(str.equals("0") ? InetAddress.getLocalHost() : InetAddress.getByName(str), 53);
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: a */
    public void mo38531a(int i10) {
        mo38533c(i10, 0);
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: b */
    public Object mo38532b(Message4 message4, ResolverListener resolverListener) {
        Integer num;
        synchronized (this) {
            int i10 = f40370h;
            f40370h = i10 + 1;
            num = new Integer(i10);
        }
        Record recordM38574d = message4.m38574d();
        String string = recordM38574d != null ? recordM38574d.m38770n().toString() : "(none)";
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

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: c */
    public void mo38533c(int i10, int i11) {
        this.f40376f = (((long) i10) * 1000) + ((long) i11);
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: d */
    public Message4 mo38534d(Message4 message4) throws WireParseException {
        Record recordM38574d;
        if (Options2.m38704a("verbose")) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Sending to ");
            stringBuffer.append(this.f40371a.getAddress().getHostAddress());
            stringBuffer.append(":");
            stringBuffer.append(this.f40371a.getPort());
            printStream.println(stringBuffer.toString());
        }
        if (message4.m38572b().m38502f() == 0 && (recordM38574d = message4.m38574d()) != null && recordM38574d.m38773r() == 252) {
            return m38539i(message4);
        }
        Message4 message5 = (Message4) message4.clone();
        m38535e(message5);
        byte[] bArrM38585q = message5.m38585q(SupportMenu.USER_MASK);
        int iM38537g = m38537g(message5);
        long jCurrentTimeMillis = System.currentTimeMillis() + this.f40376f;
        boolean z9 = false;
        while (true) {
            boolean z10 = (this.f40373c || bArrM38585q.length > iM38537g) ? true : z9;
            byte[] bArrM38559i = z10 ? TCPClient.m38559i(this.f40372b, this.f40371a, bArrM38585q, jCurrentTimeMillis) : UDPClient2.m38609k(this.f40372b, this.f40371a, bArrM38585q, iM38537g, jCurrentTimeMillis);
            if (bArrM38559i.length < 12) {
                throw new WireParseException("invalid DNS header - too short");
            }
            int i10 = ((bArrM38559i[0] & 255) << 8) + (bArrM38559i[1] & 255);
            int iM38501e = message5.m38572b().m38501e();
            if (i10 != iM38501e) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("invalid message id: expected ");
                stringBuffer2.append(iM38501e);
                stringBuffer2.append("; got id ");
                stringBuffer2.append(i10);
                String string = stringBuffer2.toString();
                if (z10) {
                    throw new WireParseException(string);
                }
                if (Options2.m38704a("verbose")) {
                    System.err.println(string);
                }
                z9 = z10;
            } else {
                Message4 message4M38538h = m38538h(bArrM38559i);
                m38540j(message5, message4M38538h, bArrM38559i, null);
                if (z10 || this.f40374d || !message4M38538h.m38572b().m38499c(6)) {
                    return message4M38538h;
                }
                z9 = true;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m38535e(Message4 message4) {
        if (this.f40375e == null || message4.m38573c() != null) {
            return;
        }
        message4.m38571a(this.f40375e, 3);
    }

    /* JADX INFO: renamed from: f */
    public long m38536f() {
        return this.f40376f;
    }

    /* JADX INFO: renamed from: g */
    public final int m38537g(Message4 message4) {
        OPTRecord oPTRecordM38573c = message4.m38573c();
        if (oPTRecordM38573c == null) {
            return 512;
        }
        return oPTRecordM38573c.m38699K();
    }

    /* JADX INFO: renamed from: h */
    public final Message4 m38538h(byte[] bArr) throws WireParseException {
        try {
            return new Message4(bArr);
        } catch (IOException e10) {
            e = e10;
            if (Options2.m38704a("verbose")) {
                e.printStackTrace();
            }
            if (!(e instanceof WireParseException)) {
                e = new WireParseException("Error parsing message");
            }
            throw ((WireParseException) e);
        }
    }

    /* JADX INFO: renamed from: i */
    public final Message4 m38539i(Message4 message4) throws WireParseException {
        ZoneTransferIn2 zoneTransferIn2M38671j = ZoneTransferIn2.m38671j(message4.m38574d().m38770n(), this.f40371a, null);
        zoneTransferIn2M38671j.m38686r((int) (m38536f() / 1000));
        zoneTransferIn2M38671j.m38685q(this.f40372b);
        try {
            zoneTransferIn2M38671j.m38682n();
            List listM38676f = zoneTransferIn2M38671j.m38676f();
            Message4 message5 = new Message4(message4.m38572b().m38501e());
            message5.m38572b().m38507l(5);
            message5.m38572b().m38507l(0);
            message5.m38571a(message4.m38574d(), 0);
            Iterator it = listM38676f.iterator();
            while (it.hasNext()) {
                message5.m38571a((Record) it.next(), 1);
            }
            return message5;
        } catch (ZoneTransferException e10) {
            throw new WireParseException(e10.getMessage());
        }
    }

    public SimpleResolver() {
        this(null);
    }

    /* JADX INFO: renamed from: j */
    public final void m38540j(Message4 message4, Message4 message5, byte[] bArr, TSIG tsig) {
    }
}
