package p413m9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p391k9.StringUtil2;
import p402l9.Element;

/* JADX INFO: renamed from: m9.c, reason: use source file name */
/* JADX INFO: compiled from: Elements.java */
/* JADX INFO: loaded from: classes3.dex */
public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    @Override // java.util.ArrayList
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Elements clone() {
        Elements elements = new Elements(size());
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            elements.add(it.next().mo34721d0());
        }
        return elements;
    }

    /* JADX INFO: renamed from: b */
    public Element m35290b() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    /* JADX INFO: renamed from: c */
    public String m35291c() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        for (Element element : this) {
            if (sbM34192b.length() != 0) {
                sbM34192b.append("\n");
            }
            sbM34192b.append(element.mo34722w());
        }
        return StringUtil2.m34204n(sbM34192b);
    }

    /* JADX INFO: renamed from: d */
    public Elements m35292d() {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m34809F();
        }
        return this;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return m35291c();
    }

    public Elements(int i10) {
        super(i10);
    }

    public Elements(List<Element> list) {
        super(list);
    }
}
