package com.adguard.dnslibs.proxy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Objects;

public class DnsStamp {
    private ArrayList<byte[]> hashes;
    private String path;
    private EnumSet<InformalProperties> properties;
    private ProtoType proto;
    private String providerName;
    private String serverAddr;
    private byte[] serverPublicKey;

    public enum InformalProperties {
        DNSSEC(1),
        NO_LOG(2),
        NO_FILTER(4);

        private final int flagValue;

        InformalProperties(int i) {
            this.flagValue = i;
        }

        private static EnumSet<InformalProperties> toEnumSet(int i) {
            EnumSet<InformalProperties> enumSetNoneOf = EnumSet.noneOf(InformalProperties.class);
            for (InformalProperties informalProperties : values()) {
                int i2 = informalProperties.flagValue;
                if (i2 != 0 && (i2 & i) != 0) {
                    enumSetNoneOf.add(informalProperties);
                }
            }
            return enumSetNoneOf;
        }
    }

    public enum ProtoType {
        PLAIN,
        DNSCRYPT,
        DOH,
        TLS,
        DOQ
    }

    public DnsStamp() {
    }

    private boolean hashesEqual(DnsStamp dnsStamp) {
        ArrayList<byte[]> arrayList = this.hashes;
        if (arrayList == null) {
            return dnsStamp.hashes == null;
        }
        if (dnsStamp.hashes == null || arrayList.size() != dnsStamp.hashes.size()) {
            return false;
        }
        for (int i = 0; i != this.hashes.size(); i++) {
            if (!Arrays.equals(this.hashes.get(i), dnsStamp.hashes.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static DnsStamp parse(String str) {
        Objects.requireNonNull(str, "stampStr");
        return parse0(str);
    }

    private static native DnsStamp parse0(String str);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DnsStamp dnsStamp = (DnsStamp) obj;
        return getProto() == dnsStamp.getProto() && Objects.equals(getServerAddr(), dnsStamp.getServerAddr()) && Objects.equals(getProviderName(), dnsStamp.getProviderName()) && Objects.equals(getPath(), dnsStamp.getPath()) && Arrays.equals(getServerPublicKey(), dnsStamp.getServerPublicKey()) && Objects.equals(getProperties(), dnsStamp.getProperties()) && hashesEqual(dnsStamp);
    }

    public ArrayList<byte[]> getHashes() {
        return this.hashes;
    }

    public String getPath() {
        return this.path;
    }

    public native String getPrettierUrl();

    public native String getPrettyUrl();

    public EnumSet<InformalProperties> getProperties() {
        return this.properties;
    }

    public ProtoType getProto() {
        return this.proto;
    }

    public String getProviderName() {
        return this.providerName;
    }

    public String getServerAddr() {
        return this.serverAddr;
    }

    public byte[] getServerPublicKey() {
        return this.serverPublicKey;
    }

    public void setHashes(ArrayList<byte[]> hashes) {
        this.hashes = hashes;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setProperties(EnumSet<InformalProperties> properties) {
        this.properties = properties;
    }

    public void setProto(ProtoType proto) {
        this.proto = proto;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public void setServerAddr(String serverAddr) {
        this.serverAddr = serverAddr;
    }

    public void setServerPublicKey(byte[] serverPublicKey) {
        this.serverPublicKey = serverPublicKey;
    }

    public native String toString();

    public DnsStamp(ProtoType protoType, String str, String str2, String str3, byte[] bArr, EnumSet<InformalProperties> enumSet, ArrayList<byte[]> arrayList) {
        setProto(protoType);
        setServerAddr(str);
        setProviderName(str2);
        setPath(str3);
        setServerPublicKey(bArr);
        setProperties(enumSet);
        setHashes(arrayList);
    }
}
