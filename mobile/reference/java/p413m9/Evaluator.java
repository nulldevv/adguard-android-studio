package p413m9;

import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.parser.Tag;
import p380j9.Validate;
import p391k9.Normalizer;
import p402l9.Attribute2;
import p402l9.Comment;
import p402l9.Document2;
import p402l9.DocumentType;
import p402l9.Element;
import p402l9.Node3;
import p402l9.PseudoTextElement;
import p402l9.TextNode2;
import p402l9.XmlDeclaration;

/* JADX INFO: renamed from: m9.d, reason: use source file name */
/* JADX INFO: compiled from: Evaluator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Evaluator {

    /* JADX INFO: renamed from: m9.d$A */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class A extends o {
        public A(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: b */
        public int mo35293b(Element element, Element element2) {
            return element2.mo34746B().m34763c0().size() - element2.m34767h0();
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: c */
        public String mo35294c() {
            return "nth-last-child";
        }
    }

    /* JADX INFO: renamed from: m9.d$B */
    /* JADX INFO: compiled from: Evaluator.java */
    public static class B extends o {
        public B(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: b */
        public int mo35293b(Element element, Element element2) {
            Elements elementsM34763c0 = element2.mo34746B().m34763c0();
            int i10 = 0;
            for (int iM34767h0 = element2.m34767h0(); iM34767h0 < elementsM34763c0.size(); iM34767h0++) {
                if (elementsM34763c0.get(iM34767h0).m34752H0().equals(element2.m34752H0())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: c */
        public String mo35294c() {
            return "nth-last-of-type";
        }
    }

    /* JADX INFO: renamed from: m9.d$C */
    /* JADX INFO: compiled from: Evaluator.java */
    public static class C extends o {
        public C(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: b */
        public int mo35293b(Element element, Element element2) {
            int i10 = 0;
            for (Element element3 : element2.mo34746B().m34763c0()) {
                if (element3.m34752H0().equals(element2.m34752H0())) {
                    i10++;
                }
                if (element3 == element2) {
                    break;
                }
            }
            return i10;
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: c */
        public String mo35294c() {
            return "nth-of-type";
        }
    }

    /* JADX INFO: renamed from: m9.d$D */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class D extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementMo34746B = element2.mo34746B();
            return (elementMo34746B == null || (elementMo34746B instanceof Document2) || !element2.m34751G0().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* JADX INFO: renamed from: m9.d$E */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class E extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementMo34746B = element2.mo34746B();
            if (elementMo34746B == null || (elementMo34746B instanceof Document2)) {
                return false;
            }
            Iterator<Element> it = elementMo34746B.m34763c0().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (it.next().m34752H0().equals(element2.m34752H0())) {
                    i10++;
                }
            }
            return i10 == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* JADX INFO: renamed from: m9.d$F */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class F extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            if (element instanceof Document2) {
                element = element.m34761a0(0);
            }
            return element2 == element;
        }

        public String toString() {
            return ":root";
        }
    }

    /* JADX INFO: renamed from: m9.d$G */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class G extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            if (element2 instanceof PseudoTextElement) {
                return true;
            }
            for (TextNode2 textNode2 : element2.m34756K0()) {
                PseudoTextElement pseudoTextElement = new PseudoTextElement(Tag.m36995n(element2.m34753I0()), element2.mo34702f(), element2.mo34764e());
                textNode2.m34812J(pseudoTextElement);
                pseudoTextElement.m34757T(textNode2);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    /* JADX INFO: renamed from: m9.d$H */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class H extends Evaluator {

        /* JADX INFO: renamed from: a */
        public Pattern f37483a;

        public H(Pattern pattern) {
            this.f37483a = pattern;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return this.f37483a.matcher(element2.m34754J0()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f37483a);
        }
    }

    /* JADX INFO: renamed from: m9.d$I */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class I extends Evaluator {

        /* JADX INFO: renamed from: a */
        public Pattern f37484a;

        public I(Pattern pattern) {
            this.f37484a = pattern;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return this.f37484a.matcher(element2.m34785w0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f37484a);
        }
    }

    /* JADX INFO: renamed from: m9.d$J */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class J extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37485a;

        public J(String str) {
            this.f37485a = str;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.m34784v0().equals(this.f37485a);
        }

        public String toString() {
            return String.format("%s", this.f37485a);
        }
    }

    /* JADX INFO: renamed from: m9.d$K */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class K extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37486a;

        public K(String str) {
            this.f37486a = str;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.m34784v0().endsWith(this.f37486a);
        }

        public String toString() {
            return String.format("%s", this.f37486a);
        }
    }

    /* JADX INFO: renamed from: m9.d$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11962a extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* JADX INFO: renamed from: m9.d$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11963b extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37487a;

        public C11963b(String str) {
            this.f37487a = str;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.mo34705p(this.f37487a);
        }

        public String toString() {
            return String.format("[%s]", this.f37487a);
        }
    }

    /* JADX INFO: renamed from: m9.d$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class AbstractC11964c extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37488a;

        /* JADX INFO: renamed from: b */
        public String f37489b;

        public AbstractC11964c(String str, String str2) {
            this(str, str2, true);
        }

        public AbstractC11964c(String str, String str2, boolean z9) {
            Validate.m33218h(str);
            Validate.m33218h(str2);
            this.f37488a = Normalizer.m34189b(str);
            boolean z10 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z10 ? str2.substring(1, str2.length() - 1) : str2;
            this.f37489b = z9 ? Normalizer.m34189b(str2) : Normalizer.m34190c(str2, z10);
        }
    }

    /* JADX INFO: renamed from: m9.d$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11965d extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37490a;

        public C11965d(String str) {
            Validate.m33218h(str);
            this.f37490a = Normalizer.m34188a(str);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Iterator<Attribute2> it = element2.mo34764e().m34676g().iterator();
            while (it.hasNext()) {
                if (Normalizer.m34188a(it.next().getKey()).startsWith(this.f37490a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.f37490a);
        }
    }

    /* JADX INFO: renamed from: m9.d$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11966e extends AbstractC11964c {
        public C11966e(String str, String str2) {
            super(str, str2);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.mo34705p(this.f37488a) && this.f37489b.equalsIgnoreCase(element2.mo34701c(this.f37488a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.f37488a, this.f37489b);
        }
    }

    /* JADX INFO: renamed from: m9.d$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11967f extends AbstractC11964c {
        public C11967f(String str, String str2) {
            super(str, str2);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.mo34705p(this.f37488a) && Normalizer.m34188a(element2.mo34701c(this.f37488a)).contains(this.f37489b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.f37488a, this.f37489b);
        }
    }

    /* JADX INFO: renamed from: m9.d$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11968g extends AbstractC11964c {
        public C11968g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.mo34705p(this.f37488a) && Normalizer.m34188a(element2.mo34701c(this.f37488a)).endsWith(this.f37489b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.f37488a, this.f37489b);
        }
    }

    /* JADX INFO: renamed from: m9.d$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11969h extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37491a;

        /* JADX INFO: renamed from: b */
        public Pattern f37492b;

        public C11969h(String str, Pattern pattern) {
            this.f37491a = Normalizer.m34189b(str);
            this.f37492b = pattern;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.mo34705p(this.f37491a) && this.f37492b.matcher(element2.mo34701c(this.f37491a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.f37491a, this.f37492b.toString());
        }
    }

    /* JADX INFO: renamed from: m9.d$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11970i extends AbstractC11964c {
        public C11970i(String str, String str2) {
            super(str, str2);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return !this.f37489b.equalsIgnoreCase(element2.mo34701c(this.f37488a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.f37488a, this.f37489b);
        }
    }

    /* JADX INFO: renamed from: m9.d$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11971j extends AbstractC11964c {
        public C11971j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.mo34705p(this.f37488a) && Normalizer.m34188a(element2.mo34701c(this.f37488a)).startsWith(this.f37489b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.f37488a, this.f37489b);
        }
    }

    /* JADX INFO: renamed from: m9.d$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C11972k extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37493a;

        public C11972k(String str) {
            this.f37493a = str;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.m34774m0(this.f37493a);
        }

        public String toString() {
            return String.format(".%s", this.f37493a);
        }
    }

    /* JADX INFO: renamed from: m9.d$l */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class l extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37494a;

        public l(String str) {
            this.f37494a = Normalizer.m34188a(str);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return Normalizer.m34188a(element2.m34765e0()).contains(this.f37494a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.f37494a);
        }
    }

    /* JADX INFO: renamed from: m9.d$m */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class m extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37495a;

        public m(String str) {
            this.f37495a = Normalizer.m34188a(str);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return Normalizer.m34188a(element2.m34785w0()).contains(this.f37495a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.f37495a);
        }
    }

    /* JADX INFO: renamed from: m9.d$n */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class n extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37496a;

        public n(String str) {
            this.f37496a = Normalizer.m34188a(str);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return Normalizer.m34188a(element2.m34754J0()).contains(this.f37496a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f37496a);
        }
    }

    /* JADX INFO: renamed from: m9.d$o */
    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class o extends Evaluator {

        /* JADX INFO: renamed from: a */
        public final int f37497a;

        /* JADX INFO: renamed from: b */
        public final int f37498b;

        public o(int i10, int i11) {
            this.f37497a = i10;
            this.f37498b = i11;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementMo34746B = element2.mo34746B();
            if (elementMo34746B == null || (elementMo34746B instanceof Document2)) {
                return false;
            }
            int iMo35293b = mo35293b(element, element2);
            int i10 = this.f37497a;
            if (i10 == 0) {
                return iMo35293b == this.f37498b;
            }
            int i11 = this.f37498b;
            return (iMo35293b - i11) * i10 >= 0 && (iMo35293b - i11) % i10 == 0;
        }

        /* JADX INFO: renamed from: b */
        public abstract int mo35293b(Element element, Element element2);

        /* JADX INFO: renamed from: c */
        public abstract String mo35294c();

        public String toString() {
            if (this.f37497a == 0) {
                return String.format(":%s(%d)", mo35294c(), Integer.valueOf(this.f37498b));
            }
            return this.f37498b == 0 ? String.format(":%s(%dn)", mo35294c(), Integer.valueOf(this.f37497a)) : String.format(":%s(%dn%+d)", mo35294c(), Integer.valueOf(this.f37497a), Integer.valueOf(this.f37498b));
        }
    }

    /* JADX INFO: renamed from: m9.d$p */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class p extends Evaluator {

        /* JADX INFO: renamed from: a */
        public String f37499a;

        public p(String str) {
            this.f37499a = str;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return this.f37499a.equals(element2.m34779q0());
        }

        public String toString() {
            return String.format("#%s", this.f37499a);
        }
    }

    /* JADX INFO: renamed from: m9.d$q */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class q extends r {
        public q(int i10) {
            super(i10);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.m34767h0() == this.f37500a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f37500a));
        }
    }

    /* JADX INFO: renamed from: m9.d$r */
    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class r extends Evaluator {

        /* JADX INFO: renamed from: a */
        public int f37500a;

        public r(int i10) {
            this.f37500a = i10;
        }
    }

    /* JADX INFO: renamed from: m9.d$s */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class s extends r {
        public s(int i10) {
            super(i10);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element2.m34767h0() > this.f37500a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f37500a));
        }
    }

    /* JADX INFO: renamed from: m9.d$t */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class t extends r {
        public t(int i10) {
            super(i10);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element != element2 && element2.m34767h0() < this.f37500a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f37500a));
        }
    }

    /* JADX INFO: renamed from: m9.d$u */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class u extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            for (Node3 node3 : element2.m34821j()) {
                if (!(node3 instanceof Comment) && !(node3 instanceof XmlDeclaration) && !(node3 instanceof DocumentType)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* JADX INFO: renamed from: m9.d$v */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class v extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementMo34746B = element2.mo34746B();
            return (elementMo34746B == null || (elementMo34746B instanceof Document2) || element2.m34767h0() != 0) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* JADX INFO: renamed from: m9.d$w */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class w extends C {
        public w() {
            super(0, 1);
        }

        @Override // p413m9.Evaluator.o
        public String toString() {
            return ":first-of-type";
        }
    }

    /* JADX INFO: renamed from: m9.d$x */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class x extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementMo34746B = element2.mo34746B();
            return (elementMo34746B == null || (elementMo34746B instanceof Document2) || element2.m34767h0() != elementMo34746B.m34763c0().size() - 1) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    /* JADX INFO: renamed from: m9.d$y */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class y extends B {
        public y() {
            super(0, 1);
        }

        @Override // p413m9.Evaluator.o
        public String toString() {
            return ":last-of-type";
        }
    }

    /* JADX INFO: renamed from: m9.d$z */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class z extends o {
        public z(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: b */
        public int mo35293b(Element element, Element element2) {
            return element2.m34767h0() + 1;
        }

        @Override // p413m9.Evaluator.o
        /* JADX INFO: renamed from: c */
        public String mo35294c() {
            return "nth-child";
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo35287a(Element element, Element element2);
}
