package io.sentry.config;

/* JADX INFO: renamed from: io.sentry.config.i, reason: use source file name */
/* JADX INFO: compiled from: SystemPropertyPropertiesProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SystemPropertyPropertiesProvider extends AbstractPropertiesProvider {
    public SystemPropertyPropertiesProvider() {
        super("sentry.", System.getProperties());
    }
}
