package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.E, reason: use source file name */
/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: e */
    public static final ExtensionRegistryLite f26132e = ExtensionRegistryLite.m25671b();

    /* JADX INFO: renamed from: a */
    public ByteString3 f26133a;

    /* JADX INFO: renamed from: b */
    public ExtensionRegistryLite f26134b;

    /* JADX INFO: renamed from: c */
    public volatile MessageLite f26135c;

    /* JADX INFO: renamed from: d */
    public volatile ByteString3 f26136d;

    /* JADX INFO: renamed from: a */
    public void m24985a(MessageLite messageLite) {
        if (this.f26135c != null) {
            return;
        }
        synchronized (this) {
            if (this.f26135c != null) {
                return;
            }
            try {
                if (this.f26133a != null) {
                    this.f26135c = messageLite.mo25061e().mo25176a(this.f26133a, this.f26134b);
                    this.f26136d = this.f26133a;
                } else {
                    this.f26135c = messageLite;
                    this.f26136d = ByteString3.f26202i;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f26135c = messageLite;
                this.f26136d = ByteString3.f26202i;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m24986b() {
        if (this.f26136d != null) {
            return this.f26136d.size();
        }
        ByteString3 byteString3 = this.f26133a;
        if (byteString3 != null) {
            return byteString3.size();
        }
        if (this.f26135c != null) {
            return this.f26135c.mo25059c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public MessageLite m24987c(MessageLite messageLite) {
        m24985a(messageLite);
        return this.f26135c;
    }

    /* JADX INFO: renamed from: d */
    public MessageLite m24988d(MessageLite messageLite) {
        MessageLite messageLite2 = this.f26135c;
        this.f26133a = null;
        this.f26136d = null;
        this.f26135c = messageLite;
        return messageLite2;
    }

    /* JADX INFO: renamed from: e */
    public ByteString3 m24989e() {
        if (this.f26136d != null) {
            return this.f26136d;
        }
        ByteString3 byteString3 = this.f26133a;
        if (byteString3 != null) {
            return byteString3;
        }
        synchronized (this) {
            try {
                if (this.f26136d != null) {
                    return this.f26136d;
                }
                if (this.f26135c == null) {
                    this.f26136d = ByteString3.f26202i;
                } else {
                    this.f26136d = this.f26135c.mo25063g();
                }
                return this.f26136d;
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
        MessageLite messageLite = this.f26135c;
        MessageLite messageLite2 = lazyFieldLite.f26135c;
        if (messageLite == null && messageLite2 == null) {
            return m24989e().equals(lazyFieldLite.m24989e());
        }
        if (messageLite == null || messageLite2 == null) {
            return messageLite != null ? messageLite.equals(lazyFieldLite.m24987c(messageLite.mo25068a())) : m24987c(messageLite2.mo25068a()).equals(messageLite2);
        }
        return messageLite.equals(messageLite2);
    }

    public int hashCode() {
        return 1;
    }
}
