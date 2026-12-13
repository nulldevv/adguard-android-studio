package p488x8;

import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import p508z8.hexdump;

/* JADX INFO: renamed from: x8.k, reason: use source file name */
/* JADX INFO: compiled from: Client.java */
/* JADX INFO: loaded from: classes3.dex */
public class Client2 {

    /* JADX INFO: renamed from: a */
    public long f21641a;

    /* JADX INFO: renamed from: b */
    public SelectionKey f21642b;

    public Client2(SelectableChannel selectableChannel, long j9) throws Throwable {
        Selector selectorOpen;
        this.f21641a = j9;
        try {
            selectorOpen = Selector.open();
            try {
                selectableChannel.configureBlocking(false);
                this.f21642b = selectableChannel.register(selectorOpen, 1);
            } catch (Throwable th) {
                th = th;
                if (selectorOpen != null) {
                    selectorOpen.close();
                }
                selectableChannel.close();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            selectorOpen = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26006a(SelectionKey selectionKey, long j9) throws IOException {
        int iSelectNow;
        long jCurrentTimeMillis = j9 - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            if (jCurrentTimeMillis == 0) {
                iSelectNow = selectionKey.selector().selectNow();
            }
            throw new SocketTimeoutException();
        }
        iSelectNow = selectionKey.selector().select(jCurrentTimeMillis);
        if (iSelectNow != 0) {
            return;
        }
        throw new SocketTimeoutException();
    }

    /* JADX INFO: renamed from: c */
    public static void m26007c(String str, SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr) {
        if (Options2.m26016a("verbosemsg")) {
            System.err.println(hexdump.m26413a(str, bArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m26008b() throws IOException {
        this.f21642b.selector().close();
        this.f21642b.channel().close();
    }
}
