package com.adguard.corelibs.proxy;

/** Delivers a DNS message on the listener executor. */
public final class c implements Runnable {
    public final ProxyServer.Callbacks e;
    public final DnsMessageEvent i;

    public c(ProxyServer.Callbacks callbacks, DnsMessageEvent event) {
        this.e = callbacks;
        this.i = event;
    }

    @Override
    public final void run() {
        ProxyServer.Callbacks.c(e, i);
    }
}
