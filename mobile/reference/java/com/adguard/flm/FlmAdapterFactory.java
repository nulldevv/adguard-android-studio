package com.adguard.flm;

import com.adguard.flm.driver.FilterListManagerDriver;
import com.adguard.flm.logging.FlmLogger;
import com.adguard.flm.protobuf.Configuration;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: FlmAdapterFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/flm/FlmAdapterFactory;", "", "()V", "create", "Lcom/adguard/flm/FlmAdapter;", "configuration", "Lcom/adguard/flm/protobuf/Configuration;", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class FlmAdapterFactory {
    public static final FlmAdapterFactory INSTANCE = new FlmAdapterFactory();

    private FlmAdapterFactory() {
    }

    public final FlmAdapter create(Configuration configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        try {
            return new FlmAdapterImpl(new FilterListManagerDriver(configuration));
        } catch (Throwable th) {
            FlmLogger.INSTANCE.error$flm_release("The error occurred while creating FlmAdapter", th);
            return null;
        }
    }
}
