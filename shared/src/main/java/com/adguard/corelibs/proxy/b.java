package com.adguard.corelibs.proxy;

import java.util.concurrent.Callable;

/** Profiles a listener task with a return value. */
public final class b<T> implements Callable<T> {
    public final ProxyServer.Callbacks e;
    public final Callable<T> i;
    public final String j;

    public b(ProxyServer.Callbacks callbacks, Callable<T> task, String method) {
        this.e = callbacks;
        this.i = task;
        this.j = method;
    }

    @Override
    public final T call() throws Exception {
        return ProxyServer.Callbacks.b(e, i, j);
    }
}
