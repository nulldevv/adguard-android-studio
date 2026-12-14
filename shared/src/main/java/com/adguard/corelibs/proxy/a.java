package com.adguard.corelibs.proxy;

/** Passes a new connection to the proxy listener. */
public final class a implements Runnable {
    public final ProxyServer e;
    public final long i;
    public final int j;
    public final byte[] k;
    public final int l;
    public final int m;

    public a(ProxyServer server, long id, int fd, byte[] data, int offset, int size) {
        this.e = server;
        this.i = id;
        this.j = fd;
        this.k = data;
        this.l = offset;
        this.m = size;
    }

    @Override
    public final void run() {
        ProxyServer.f(e, i, j, k, l, m);
    }
}
