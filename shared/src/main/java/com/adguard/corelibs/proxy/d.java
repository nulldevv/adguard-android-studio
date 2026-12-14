package com.adguard.corelibs.proxy;

/** Profiles a listener task. */
public final class d implements Runnable {
    public final ProxyServer.Callbacks e;
    public final Runnable i;
    public final String j;

    public d(ProxyServer.Callbacks callbacks, Runnable task, String method) {
        this.e = callbacks;
        this.i = task;
        this.j = method;
    }

    @Override
    public final void run() {
        ProxyServer.Callbacks.a(e, i, j);
    }
}
