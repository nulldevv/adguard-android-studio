package p413m9;

import p402l9.Element;

/* JADX INFO: renamed from: m9.j, reason: use source file name */
/* JADX INFO: compiled from: StructuralEvaluator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class StructuralEvaluator extends Evaluator {

    /* JADX INFO: renamed from: a */
    public Evaluator f37508a;

    /* JADX INFO: renamed from: m9.j$a */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class a extends StructuralEvaluator {
        public a(Evaluator evaluator) {
            this.f37508a = evaluator;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            for (Element element3 : element2.m34769j0()) {
                if (element3 != element2 && this.f37508a.mo35287a(element2, element3)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.f37508a);
        }
    }

    /* JADX INFO: renamed from: m9.j$b */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class b extends StructuralEvaluator {
        public b(Evaluator evaluator) {
            this.f37508a = evaluator;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementMo34746B;
            return (element == element2 || (elementMo34746B = element2.mo34746B()) == null || !this.f37508a.mo35287a(element, elementMo34746B)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.f37508a);
        }
    }

    /* JADX INFO: renamed from: m9.j$c */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class c extends StructuralEvaluator {
        public c(Evaluator evaluator) {
            this.f37508a = evaluator;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            Element elementM34747B0;
            return (element == element2 || (elementM34747B0 = element2.m34747B0()) == null || !this.f37508a.mo35287a(element, elementM34747B0)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.f37508a);
        }
    }

    /* JADX INFO: renamed from: m9.j$d */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class d extends StructuralEvaluator {
        public d(Evaluator evaluator) {
            this.f37508a = evaluator;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return !this.f37508a.mo35287a(element, element2);
        }

        public String toString() {
            return String.format(":not%s", this.f37508a);
        }
    }

    /* JADX INFO: renamed from: m9.j$e */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class e extends StructuralEvaluator {
        public e(Evaluator evaluator) {
            this.f37508a = evaluator;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element elementMo34746B = element2.mo34746B(); !this.f37508a.mo35287a(element, elementMo34746B); elementMo34746B = elementMo34746B.mo34746B()) {
                if (elementMo34746B == element) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return String.format(":parent%s", this.f37508a);
        }
    }

    /* JADX INFO: renamed from: m9.j$f */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class f extends StructuralEvaluator {
        public f(Evaluator evaluator) {
            this.f37508a = evaluator;
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element elementM34747B0 = element2.m34747B0(); elementM34747B0 != null; elementM34747B0 = elementM34747B0.m34747B0()) {
                if (this.f37508a.mo35287a(element, elementM34747B0)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", this.f37508a);
        }
    }

    /* JADX INFO: renamed from: m9.j$g */
    /* JADX INFO: compiled from: StructuralEvaluator.java */
    public static class g extends Evaluator {
        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            return element == element2;
        }
    }
}
