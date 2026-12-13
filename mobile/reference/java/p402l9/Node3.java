package p402l9;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p369i9.SerializationException;
import p380j9.Validate;
import p391k9.StringUtil2;
import p413m9.NodeTraversor;
import p413m9.NodeVisitor;

/* JADX INFO: renamed from: l9.m, reason: use source file name */
/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Node3 implements Cloneable {

    /* JADX INFO: renamed from: e */
    public Node3 f37155e;

    /* JADX INFO: renamed from: i */
    public int f37156i;

    /* JADX INFO: renamed from: l9.m$a */
    /* JADX INFO: compiled from: Node.java */
    public static class a implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        public Appendable f37157a;

        /* JADX INFO: renamed from: b */
        public Document2.a f37158b;

        public a(Appendable appendable, Document2.a aVar) {
            this.f37157a = appendable;
            this.f37158b = aVar;
            aVar.m34731i();
        }

        @Override // p413m9.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo34789a(Node3 node3, int i10) {
            if (node3.mo34693u().equals("#text")) {
                return;
            }
            try {
                node3.mo34695z(this.f37157a, i10, this.f37158b);
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        }

        @Override // p413m9.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo34790b(Node3 node3, int i10) {
            try {
                node3.mo34694y(this.f37157a, i10, this.f37158b);
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public Document2 m34805A() {
        Node3 node3Mo34755K = mo34755K();
        if (node3Mo34755K instanceof Document2) {
            return (Document2) node3Mo34755K;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public Node3 mo34746B() {
        return this.f37155e;
    }

    /* JADX INFO: renamed from: C */
    public final Node3 m34806C() {
        return this.f37155e;
    }

    /* JADX INFO: renamed from: D */
    public Node3 m34807D() {
        Node3 node3 = this.f37155e;
        if (node3 != null && this.f37156i > 0) {
            return node3.mo34776o().get(this.f37156i - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final void m34808E(int i10) {
        List<Node3> listMo34776o = mo34776o();
        while (i10 < listMo34776o.size()) {
            listMo34776o.get(i10).m34815O(i10);
            i10++;
        }
    }

    /* JADX INFO: renamed from: F */
    public void m34809F() {
        Validate.m33220j(this.f37155e);
        this.f37155e.mo34799G(this);
    }

    /* JADX INFO: renamed from: G */
    public void mo34799G(Node3 node3) {
        Validate.m33214d(node3.f37155e == this);
        int i10 = node3.f37156i;
        mo34776o().remove(i10);
        m34808E(i10);
        node3.f37155e = null;
    }

    /* JADX INFO: renamed from: H */
    public void m34810H(Node3 node3) {
        node3.m34814M(this);
    }

    /* JADX INFO: renamed from: I */
    public void m34811I(Node3 node3, Node3 node4) {
        Validate.m33214d(node3.f37155e == this);
        Validate.m33220j(node4);
        Node3 node5 = node4.f37155e;
        if (node5 != null) {
            node5.mo34799G(node4);
        }
        int i10 = node3.f37156i;
        mo34776o().set(i10, node4);
        node4.f37155e = this;
        node4.m34815O(i10);
        node3.f37155e = null;
    }

    /* JADX INFO: renamed from: J */
    public void m34812J(Node3 node3) {
        Validate.m33220j(node3);
        Validate.m33220j(this.f37155e);
        this.f37155e.m34811I(this, node3);
    }

    /* JADX INFO: renamed from: K */
    public Node3 mo34755K() {
        Node3 node3 = this;
        while (true) {
            Node3 node4 = node3.f37155e;
            if (node4 == null) {
                return node3;
            }
            node3 = node4;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m34813L(String str) {
        Validate.m33220j(str);
        mo34773m(str);
    }

    /* JADX INFO: renamed from: M */
    public void m34814M(Node3 node3) {
        Validate.m33220j(node3);
        Node3 node4 = this.f37155e;
        if (node4 != null) {
            node4.mo34799G(this);
        }
        this.f37155e = node3;
    }

    /* JADX INFO: renamed from: O */
    public void m34815O(int i10) {
        this.f37156i = i10;
    }

    /* JADX INFO: renamed from: P */
    public int m34816P() {
        return this.f37156i;
    }

    /* JADX INFO: renamed from: Q */
    public List<Node3> m34817Q() {
        Node3 node3 = this.f37155e;
        if (node3 == null) {
            return Collections.emptyList();
        }
        List<Node3> listMo34776o = node3.mo34776o();
        ArrayList arrayList = new ArrayList(listMo34776o.size() - 1);
        for (Node3 node4 : listMo34776o) {
            if (node4 != this) {
                arrayList.add(node4);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public String mo34700a(String str) {
        Validate.m33218h(str);
        return !mo34705p(str) ? "" : StringUtil2.m34205o(mo34702f(), mo34701c(str));
    }

    /* JADX INFO: renamed from: b */
    public void m34818b(int i10, Node3... node3Arr) {
        Validate.m33220j(node3Arr);
        if (node3Arr.length == 0) {
            return;
        }
        List<Node3> listMo34776o = mo34776o();
        Node3 node3Mo34746B = node3Arr[0].mo34746B();
        if (node3Mo34746B == null || node3Mo34746B.mo34703i() != node3Arr.length) {
            Validate.m33216f(node3Arr);
            for (Node3 node3 : node3Arr) {
                m34810H(node3);
            }
            listMo34776o.addAll(i10, Arrays.asList(node3Arr));
            m34808E(i10);
            return;
        }
        List<Node3> listM34821j = node3Mo34746B.m34821j();
        int length = node3Arr.length;
        while (true) {
            int i11 = length - 1;
            if (length <= 0 || node3Arr[i11] != listM34821j.get(i11)) {
                break;
            } else {
                length = i11;
            }
        }
        node3Mo34746B.mo34704n();
        listMo34776o.addAll(i10, Arrays.asList(node3Arr));
        int length2 = node3Arr.length;
        while (true) {
            int i12 = length2 - 1;
            if (length2 <= 0) {
                m34808E(i10);
                return;
            } else {
                node3Arr[i12].f37155e = this;
                length2 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public String mo34701c(String str) {
        Validate.m33220j(str);
        if (!mo34778q()) {
            return "";
        }
        String strM34681q = mo34764e().m34681q(str);
        if (strM34681q.length() > 0) {
            return strM34681q;
        }
        return str.startsWith("abs:") ? mo34700a(str.substring(4)) : "";
    }

    /* JADX INFO: renamed from: d */
    public Node3 mo34738d(String str, String str2) {
        mo34764e().m34672E(NodeUtils.m34827b(this).m36993e().m36983a(str), str2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public abstract Attributes2 mo34764e();

    public boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: renamed from: f */
    public abstract String mo34702f();

    /* JADX INFO: renamed from: g */
    public Node3 m34819g(Node3 node3) {
        Validate.m33220j(node3);
        Validate.m33220j(this.f37155e);
        this.f37155e.m34818b(this.f37156i, node3);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public Node3 m34820h(int i10) {
        return mo34776o().get(i10);
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo34703i();

    /* JADX INFO: renamed from: j */
    public List<Node3> m34821j() {
        return Collections.unmodifiableList(mo34776o());
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Node3 mo34721d0() {
        Node3 node3Mo34771l = mo34771l(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(node3Mo34771l);
        while (!linkedList.isEmpty()) {
            Node3 node3 = (Node3) linkedList.remove();
            int iMo34703i = node3.mo34703i();
            for (int i10 = 0; i10 < iMo34703i; i10++) {
                List<Node3> listMo34776o = node3.mo34776o();
                Node3 node3Mo34771l2 = listMo34776o.get(i10).mo34771l(node3);
                listMo34776o.set(i10, node3Mo34771l2);
                linkedList.add(node3Mo34771l2);
            }
        }
        return node3Mo34771l;
    }

    /* JADX INFO: renamed from: l */
    public Node3 mo34771l(Node3 node3) {
        try {
            Node3 node4 = (Node3) super.clone();
            node4.f37155e = node3;
            node4.f37156i = node3 == null ? 0 : this.f37156i;
            return node4;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo34773m(String str);

    /* JADX INFO: renamed from: n */
    public abstract Node3 mo34704n();

    /* JADX INFO: renamed from: o */
    public abstract List<Node3> mo34776o();

    /* JADX INFO: renamed from: p */
    public boolean mo34705p(String str) {
        Validate.m33220j(str);
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (mo34764e().m34683s(strSubstring) && !mo34700a(strSubstring).equals("")) {
                return true;
            }
        }
        return mo34764e().m34683s(str);
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo34778q();

    /* JADX INFO: renamed from: r */
    public boolean m34822r() {
        return this.f37155e != null;
    }

    /* JADX INFO: renamed from: s */
    public void m34823s(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        appendable.append('\n').append(StringUtil2.m34203m(i10 * aVar.m34729g()));
    }

    /* JADX INFO: renamed from: t */
    public Node3 m34824t() {
        Node3 node3 = this.f37155e;
        if (node3 == null) {
            return null;
        }
        List<Node3> listMo34776o = node3.mo34776o();
        int i10 = this.f37156i + 1;
        if (listMo34776o.size() > i10) {
            return listMo34776o.get(i10);
        }
        return null;
    }

    public String toString() {
        return mo34722w();
    }

    /* JADX INFO: renamed from: u */
    public abstract String mo34693u();

    /* JADX INFO: renamed from: w */
    public String mo34722w() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        m34825x(sbM34192b);
        return StringUtil2.m34204n(sbM34192b);
    }

    /* JADX INFO: renamed from: x */
    public void m34825x(Appendable appendable) {
        NodeTraversor.m35296b(new a(appendable, NodeUtils.m34826a(this)), this);
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo34694y(Appendable appendable, int i10, Document2.a aVar);

    /* JADX INFO: renamed from: z */
    public abstract void mo34695z(Appendable appendable, int i10, Document2.a aVar);

    /* JADX INFO: renamed from: v */
    public void mo34783v() {
    }
}
