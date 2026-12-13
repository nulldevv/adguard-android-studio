package p390k8;

import java.util.List;

/* JADX INFO: renamed from: k8.w, reason: use source file name */
/* JADX INFO: compiled from: UninitializedMessageException.java */
/* JADX INFO: loaded from: classes3.dex */
public class UninitializedMessageException2 extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final List<String> f36685e;

    public UninitializedMessageException2(MessageLite2 messageLite2) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f36685e = null;
    }

    /* JADX INFO: renamed from: a */
    public InvalidProtocolBufferException2 m34164a() {
        return new InvalidProtocolBufferException2(getMessage());
    }
}
