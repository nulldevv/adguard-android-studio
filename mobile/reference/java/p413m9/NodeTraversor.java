package p413m9;

import p402l9.Node3;

/* JADX INFO: renamed from: m9.f, reason: use source file name */
/* JADX INFO: compiled from: NodeTraversor.java */
/* JADX INFO: loaded from: classes3.dex */
public class NodeTraversor {
    /* JADX INFO: renamed from: a */
    public static NodeFilter.a m35295a(NodeFilter nodeFilter, Node3 node3) {
        Node3 node3M34820h = node3;
        int i10 = 0;
        while (node3M34820h != null) {
            NodeFilter.a aVarMo35283b = nodeFilter.mo35283b(node3M34820h, i10);
            if (aVarMo35283b == NodeFilter.a.STOP) {
                return aVarMo35283b;
            }
            if (aVarMo35283b != NodeFilter.a.CONTINUE || node3M34820h.mo34703i() <= 0) {
                while (node3M34820h.m34824t() == null && i10 > 0) {
                    NodeFilter.a aVar = NodeFilter.a.CONTINUE;
                    if ((aVarMo35283b == aVar || aVarMo35283b == NodeFilter.a.SKIP_CHILDREN) && (aVarMo35283b = nodeFilter.mo35282a(node3M34820h, i10)) == NodeFilter.a.STOP) {
                        return aVarMo35283b;
                    }
                    Node3 node3M34806C = node3M34820h.m34806C();
                    i10--;
                    if (aVarMo35283b == NodeFilter.a.REMOVE) {
                        node3M34820h.m34809F();
                    }
                    aVarMo35283b = aVar;
                    node3M34820h = node3M34806C;
                }
                if ((aVarMo35283b == NodeFilter.a.CONTINUE || aVarMo35283b == NodeFilter.a.SKIP_CHILDREN) && (aVarMo35283b = nodeFilter.mo35282a(node3M34820h, i10)) == NodeFilter.a.STOP) {
                    return aVarMo35283b;
                }
                if (node3M34820h == node3) {
                    return aVarMo35283b;
                }
                Node3 node3M34824t = node3M34820h.m34824t();
                if (aVarMo35283b == NodeFilter.a.REMOVE) {
                    node3M34820h.m34809F();
                }
                node3M34820h = node3M34824t;
            } else {
                node3M34820h = node3M34820h.m34820h(0);
                i10++;
            }
        }
        return NodeFilter.a.CONTINUE;
    }

    /* JADX INFO: renamed from: b */
    public static void m35296b(NodeVisitor nodeVisitor, Node3 node3) {
        Node3 node3M34820h = node3;
        int i10 = 0;
        while (node3M34820h != null) {
            nodeVisitor.mo34790b(node3M34820h, i10);
            if (node3M34820h.mo34703i() > 0) {
                node3M34820h = node3M34820h.m34820h(0);
                i10++;
            } else {
                while (node3M34820h.m34824t() == null && i10 > 0) {
                    nodeVisitor.mo34789a(node3M34820h, i10);
                    node3M34820h = node3M34820h.m34806C();
                    i10--;
                }
                nodeVisitor.mo34789a(node3M34820h, i10);
                if (node3M34820h == node3) {
                    return;
                } else {
                    node3M34820h = node3M34820h.m34824t();
                }
            }
        }
    }
}
