package p413m9;

import p402l9.Node3;

/* JADX INFO: renamed from: m9.e, reason: use source file name */
/* JADX INFO: compiled from: NodeFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface NodeFilter {

    /* JADX INFO: renamed from: m9.e$a */
    /* JADX INFO: compiled from: NodeFilter.java */
    public enum a {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    /* JADX INFO: renamed from: a */
    a mo35282a(Node3 node3, int i10);

    /* JADX INFO: renamed from: b */
    a mo35283b(Node3 node3, int i10);
}
