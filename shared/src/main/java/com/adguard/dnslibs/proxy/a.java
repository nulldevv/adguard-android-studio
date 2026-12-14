package com.adguard.dnslibs.proxy;

/** Forwards DNS log messages with their source class. */
public final class a implements DnsProxy.Logger {
    public final Class<?> a;

    public a(Class<?> source) {
        this.a = source;
    }

    @Override
    public final void log(DnsProxy.LogLevel level, String text, Object... args) {
        DnsProxy.f(a, level, text, args);
    }
}
