package p501u9;

import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import p523w9.hexdump;

/* JADX INFO: renamed from: u9.k, reason: use source file name */
/* JADX INFO: compiled from: Client.java */
/* JADX INFO: loaded from: classes3.dex */
public class Client2 {

    /* JADX INFO: renamed from: a */
    public long f40549a;

    /* JADX INFO: renamed from: b */
    public SelectionKey f40550b;

    public Client2(SelectableChannel selectableChannel, long j10) throws Throwable {
        Selector selectorOpen;
        this.f40549a = j10;
        try {
            selectorOpen = Selector.open();
            try {
                selectableChannel.configureBlocking(false);
                this.f40550b = selectableChannel.register(selectorOpen, 1);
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
    public static void m38694a(SelectionKey selectionKey, long j10) throws IOException {
        int iSelectNow;
        long jCurrentTimeMillis = j10 - System.currentTimeMillis();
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
    public static void m38695c(String str, SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr) {
        if (Options2.m38704a("verbosemsg")) {
            System.err.println(hexdump.m39723a(str, bArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38696b() throws IOException {
        this.f40550b.selector().close();
        this.f40550b.channel().close();
    }
}
