package com.adguard.flm;

import com.adguard.flm.driver.FilterListManagerDriver;
import com.adguard.flm.logging.FlmLogger;
import com.adguard.flm.protobuf.Configuration;
import java.util.Objects;

public final class FlmAdapterFactory {
    public static final FlmAdapterFactory INSTANCE = new FlmAdapterFactory();

    private FlmAdapterFactory() {}

    public final FlmAdapter create(Configuration configuration) {
        Objects.requireNonNull(configuration, "configuration");
        try {
            return new FlmAdapterImpl(new FilterListManagerDriver(configuration));
        } catch (Throwable failure) {
            FlmLogger.INSTANCE.error$flm_release("The error occurred while creating FlmAdapter", failure);
            return null;
        }
    }
}
