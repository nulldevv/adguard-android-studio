package p437s7;

import java.io.IOException;

/* JADX INFO: renamed from: s7.m, reason: use source file name */
/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyFieldLite2 {

    /* JADX INFO: renamed from: a */
    public ByteString4 f20317a;

    /* JADX INFO: renamed from: b */
    public ExtensionRegistryLite2 f20318b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f20319c;

    /* JADX INFO: renamed from: d */
    public volatile MessageLite2 f20320d;

    /* JADX INFO: renamed from: a */
    public void m24165a(MessageLite2 messageLite2) {
        if (this.f20320d != null) {
            return;
        }
        synchronized (this) {
            if (this.f20320d != null) {
                return;
            }
            try {
                if (this.f20317a != null) {
                    this.f20320d = messageLite2.mo20066e().mo23921c(this.f20317a, this.f20318b);
                } else {
                    this.f20320d = messageLite2;
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m24166b() {
        return this.f20319c ? this.f20320d.mo20064c() : this.f20317a.size();
    }

    /* JADX INFO: renamed from: c */
    public MessageLite2 m24167c(MessageLite2 messageLite2) {
        m24165a(messageLite2);
        return this.f20320d;
    }

    /* JADX INFO: renamed from: d */
    public MessageLite2 m24168d(MessageLite2 messageLite2) {
        MessageLite2 messageLite3 = this.f20320d;
        this.f20320d = messageLite2;
        this.f20317a = null;
        this.f20319c = true;
        return messageLite3;
    }
}
