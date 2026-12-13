package p413m9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import p391k9.StringUtil2;
import p402l9.Element;

/* JADX INFO: renamed from: m9.b, reason: use source file name */
/* JADX INFO: compiled from: CombiningEvaluator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CombiningEvaluator extends Evaluator {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Evaluator> f37481a;

    /* JADX INFO: renamed from: b */
    public int f37482b;

    /* JADX INFO: renamed from: m9.b$a */
    /* JADX INFO: compiled from: CombiningEvaluator.java */
    public static final class a extends CombiningEvaluator {
        public a(Collection<Evaluator> collection) {
            super(collection);
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            for (int i10 = 0; i10 < this.f37482b; i10++) {
                if (!this.f37481a.get(i10).mo35287a(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return StringUtil2.m34200j(this.f37481a, " ");
        }

        public a(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }
    }

    public CombiningEvaluator() {
        this.f37482b = 0;
        this.f37481a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public void m35284b(Evaluator evaluator) {
        this.f37481a.set(this.f37482b - 1, evaluator);
    }

    /* JADX INFO: renamed from: c */
    public Evaluator m35285c() {
        int i10 = this.f37482b;
        if (i10 > 0) {
            return this.f37481a.get(i10 - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m35286d() {
        this.f37482b = this.f37481a.size();
    }

    public CombiningEvaluator(Collection<Evaluator> collection) {
        this();
        this.f37481a.addAll(collection);
        m35286d();
    }

    /* JADX INFO: renamed from: m9.b$b */
    /* JADX INFO: compiled from: CombiningEvaluator.java */
    public static final class b extends CombiningEvaluator {
        public b(Collection<Evaluator> collection) {
            if (this.f37482b > 1) {
                this.f37481a.add(new a(collection));
            } else {
                this.f37481a.addAll(collection);
            }
            m35286d();
        }

        @Override // p413m9.Evaluator
        /* JADX INFO: renamed from: a */
        public boolean mo35287a(Element element, Element element2) {
            for (int i10 = 0; i10 < this.f37482b; i10++) {
                if (this.f37481a.get(i10).mo35287a(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m35288e(Evaluator evaluator) {
            this.f37481a.add(evaluator);
            m35286d();
        }

        public String toString() {
            return StringUtil2.m34200j(this.f37481a, ", ");
        }

        public b(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }

        public b() {
        }
    }
}
