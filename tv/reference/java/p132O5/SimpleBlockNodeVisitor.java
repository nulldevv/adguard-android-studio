package p132O5;

import androidx.annotation.NonNull;
import p123N5.MarkwonVisitor;
import p378m8.Node2;

/* JADX INFO: renamed from: O5.d, reason: use source file name */
/* JADX INFO: compiled from: SimpleBlockNodeVisitor.java */
/* JADX INFO: loaded from: classes2.dex */
public class SimpleBlockNodeVisitor implements MarkwonVisitor.c<Node2> {
    @Override // p123N5.MarkwonVisitor.c
    /* JADX INFO: renamed from: a */
    public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2) {
        markwonVisitor.mo4610w(node2);
        int length = markwonVisitor.length();
        markwonVisitor.mo4604g(node2);
        markwonVisitor.mo4601C(node2, length);
        markwonVisitor.mo4608s(node2);
    }
}
