package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.E, reason: use source file name */
/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: e */
    public static final ExtensionRegistryLite f11745e = ExtensionRegistryLite.m13692b();

    /* JADX INFO: renamed from: a */
    public ByteString f11746a;

    /* JADX INFO: renamed from: b */
    public ExtensionRegistryLite f11747b;

    /* JADX INFO: renamed from: c */
    public volatile MessageLite f11748c;

    /* JADX INFO: renamed from: d */
    public volatile ByteString f11749d;

    /* JADX INFO: renamed from: a */
    public void m13006a(MessageLite messageLite) {
        if (this.f11748c != null) {
            return;
        }
        synchronized (this) {
            if (this.f11748c != null) {
                return;
            }
            try {
                if (this.f11746a != null) {
                    this.f11748c = messageLite.mo13082e().mo13197a(this.f11746a, this.f11747b);
                    this.f11749d = this.f11746a;
                } else {
                    this.f11748c = messageLite;
                    this.f11749d = ByteString.f11815i;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f11748c = messageLite;
                this.f11749d = ByteString.f11815i;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m13007b() {
        if (this.f11749d != null) {
            return this.f11749d.size();
        }
        ByteString byteString = this.f11746a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.f11748c != null) {
            return this.f11748c.mo13080c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public MessageLite m13008c(MessageLite messageLite) {
        m13006a(messageLite);
        return this.f11748c;
    }

    /* JADX INFO: renamed from: d */
    public MessageLite m13009d(MessageLite messageLite) {
        MessageLite messageLite2 = this.f11748c;
        this.f11746a = null;
        this.f11749d = null;
        this.f11748c = messageLite;
        return messageLite2;
    }

    /* JADX INFO: renamed from: e */
    public ByteString m13010e() {
        if (this.f11749d != null) {
            return this.f11749d;
        }
        ByteString byteString = this.f11746a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.f11749d != null) {
                    return this.f11749d;
                }
                if (this.f11748c == null) {
                    this.f11749d = ByteString.f11815i;
                } else {
                    this.f11749d = this.f11748c.mo13084g();
                }
                return this.f11749d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyFieldLite)) {
            return false;
        }
        LazyFieldLite lazyFieldLite = (LazyFieldLite) obj;
        MessageLite messageLite = this.f11748c;
        MessageLite messageLite2 = lazyFieldLite.f11748c;
        if (messageLite == null && messageLite2 == null) {
            return m13010e().equals(lazyFieldLite.m13010e());
        }
        if (messageLite == null || messageLite2 == null) {
            return messageLite != null ? messageLite.equals(lazyFieldLite.m13008c(messageLite.mo13089a())) : m13008c(messageLite2.mo13089a()).equals(messageLite2);
        }
        return messageLite.equals(messageLite2);
    }

    public int hashCode() {
        return 1;
    }
}
