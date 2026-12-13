package p390k8;

import java.io.IOException;

/* JADX INFO: renamed from: k8.m, reason: use source file name */
/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyFieldLite2 {

    /* JADX INFO: renamed from: a */
    public ByteString4 f36638a;

    /* JADX INFO: renamed from: b */
    public ExtensionRegistryLite2 f36639b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f36640c;

    /* JADX INFO: renamed from: d */
    public volatile MessageLite2 f36641d;

    /* JADX INFO: renamed from: a */
    public void m34105a(MessageLite2 messageLite2) {
        if (this.f36641d != null) {
            return;
        }
        synchronized (this) {
            if (this.f36641d != null) {
                return;
            }
            try {
                if (this.f36638a != null) {
                    this.f36641d = messageLite2.mo26453e().mo33860a(this.f36638a, this.f36639b);
                } else {
                    this.f36641d = messageLite2;
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m34106b() {
        return this.f36640c ? this.f36641d.mo26451c() : this.f36638a.size();
    }

    /* JADX INFO: renamed from: c */
    public MessageLite2 m34107c(MessageLite2 messageLite2) {
        m34105a(messageLite2);
        return this.f36641d;
    }

    /* JADX INFO: renamed from: d */
    public MessageLite2 m34108d(MessageLite2 messageLite2) {
        MessageLite2 messageLite3 = this.f36641d;
        this.f36641d = messageLite2;
        this.f36638a = null;
        this.f36640c = true;
        return messageLite3;
    }
}
