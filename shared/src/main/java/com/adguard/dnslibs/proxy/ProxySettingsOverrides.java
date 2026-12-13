package com.adguard.dnslibs.proxy;

import java.util.Objects;

public class ProxySettingsOverrides {
    private Boolean blockEch;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.blockEch, ((ProxySettingsOverrides) obj).blockEch);
    }

    public Boolean getBlockEch() {
        return this.blockEch;
    }

    public int hashCode() {
        return Objects.hash(this.blockEch);
    }

    public void setBlockEch(Boolean blockEch) {
        this.blockEch = blockEch;
    }
}
