package com.fasterxml.jackson.datatype.jdk8;

/** PackageVersion.java */
public final class PackageVersion implements com.fasterxml.jackson.core.Versioned {
    public static final com.fasterxml.jackson.core.Version VERSION;

    static {
        com.fasterxml.jackson.core.Version version = com.fasterxml.jackson.core.util.VersionUtil.parseVersion("2.12.0", "com.fasterxml.jackson.datatype", "jackson-datatype-jdk8");
        VERSION = version;
    }

    public PackageVersion() {}

    public com.fasterxml.jackson.core.Version version() {
        return com.fasterxml.jackson.datatype.jdk8.PackageVersion.VERSION;
    }
}
