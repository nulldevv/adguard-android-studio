package p413m9;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.parser.TokenQueue;
import p380j9.Validate;
import p391k9.Normalizer;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: m9.h, reason: use source file name */
/* JADX INFO: compiled from: QueryParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class QueryParser {

    /* JADX INFO: renamed from: d */
    public static final String[] f37501d = {",", ">", "+", "~", " "};

    /* JADX INFO: renamed from: e */
    public static final String[] f37502e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* JADX INFO: renamed from: f */
    public static final Pattern f37503f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* JADX INFO: renamed from: g */
    public static final Pattern f37504g = Pattern.compile("([+-])?(\\d+)");

    /* JADX INFO: renamed from: a */
    public TokenQueue f37505a;

    /* JADX INFO: renamed from: b */
    public String f37506b;

    /* JADX INFO: renamed from: c */
    public List<Evaluator> f37507c = new ArrayList();

    public QueryParser(String str) {
        Validate.m33218h(str);
        String strTrim = str.trim();
        this.f37506b = strTrim;
        this.f37505a = new TokenQueue(strTrim);
    }

    /* JADX INFO: renamed from: t */
    public static Evaluator m35297t(String str) {
        try {
            return new QueryParser(str).m35316s();
        } catch (IllegalArgumentException e10) {
            throw new Selector.a(e10.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m35298a() {
        this.f37507c.add(new Evaluator.C11962a());
    }

    /* JADX INFO: renamed from: b */
    public final void m35299b() {
        TokenQueue tokenQueue = new TokenQueue(this.f37505a.m37054a('[', ']'));
        String strM37061h = tokenQueue.m37061h(f37502e);
        Validate.m33218h(strM37061h);
        tokenQueue.m37062i();
        if (tokenQueue.m37063j()) {
            if (strM37061h.startsWith("^")) {
                this.f37507c.add(new Evaluator.C11965d(strM37061h.substring(1)));
                return;
            } else {
                this.f37507c.add(new Evaluator.C11963b(strM37061h));
                return;
            }
        }
        if (tokenQueue.m37064k("=")) {
            this.f37507c.add(new Evaluator.C11966e(strM37061h, tokenQueue.m37070q()));
            return;
        }
        if (tokenQueue.m37064k("!=")) {
            this.f37507c.add(new Evaluator.C11970i(strM37061h, tokenQueue.m37070q()));
            return;
        }
        if (tokenQueue.m37064k("^=")) {
            this.f37507c.add(new Evaluator.C11971j(strM37061h, tokenQueue.m37070q()));
            return;
        }
        if (tokenQueue.m37064k("$=")) {
            this.f37507c.add(new Evaluator.C11968g(strM37061h, tokenQueue.m37070q()));
        } else if (tokenQueue.m37064k("*=")) {
            this.f37507c.add(new Evaluator.C11967f(strM37061h, tokenQueue.m37070q()));
        } else {
            if (!tokenQueue.m37064k("~=")) {
                throw new Selector.a("Could not parse attribute query '%s': unexpected token at '%s'", this.f37506b, tokenQueue.m37070q());
            }
            this.f37507c.add(new Evaluator.C11969h(strM37061h, Pattern.compile(tokenQueue.m37070q())));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m35300c() {
        String strM37058e = this.f37505a.m37058e();
        Validate.m33218h(strM37058e);
        this.f37507c.add(new Evaluator.C11972k(strM37058e.trim()));
    }

    /* JADX INFO: renamed from: d */
    public final void m35301d() {
        String strM37058e = this.f37505a.m37058e();
        Validate.m33218h(strM37058e);
        this.f37507c.add(new Evaluator.p(strM37058e));
    }

    /* JADX INFO: renamed from: e */
    public final void m35302e() {
        String strM34189b = Normalizer.m34189b(this.f37505a.m37059f());
        Validate.m33218h(strM34189b);
        if (strM34189b.startsWith("*|")) {
            this.f37507c.add(new CombiningEvaluator.b(new Evaluator.J(strM34189b), new Evaluator.K(strM34189b.replace("*|", ":"))));
            return;
        }
        if (strM34189b.contains("|")) {
            strM34189b = strM34189b.replace("|", ":");
        }
        this.f37507c.add(new Evaluator.J(strM34189b));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00c0, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public final void m35303f(char c10) {
        Evaluator aVar;
        Evaluator evaluator;
        boolean z9;
        Evaluator aVar2;
        Evaluator evaluator2;
        this.f37505a.m37062i();
        Evaluator evaluatorM35297t = m35297t(m35305h());
        if (this.f37507c.size() == 1) {
            aVar = this.f37507c.get(0);
            if ((aVar instanceof CombiningEvaluator.b) && c10 != ',') {
                z9 = true;
                evaluator = aVar;
                aVar = ((CombiningEvaluator.b) aVar).m35285c();
            }
            this.f37507c.clear();
            if (c10 == '>') {
                aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.b(aVar));
            } else if (c10 == ' ') {
                aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.e(aVar));
            } else if (c10 == '+') {
                aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.c(aVar));
            } else if (c10 == '~') {
                aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.f(aVar));
            } else {
                if (c10 == ',') {
                    throw new Selector.a("Unknown combinator: " + c10, new Object[0]);
                }
                if (aVar instanceof CombiningEvaluator.b) {
                    CombiningEvaluator.b bVar = (CombiningEvaluator.b) aVar;
                    bVar.m35288e(evaluatorM35297t);
                    aVar2 = bVar;
                } else {
                    CombiningEvaluator.b bVar2 = new CombiningEvaluator.b();
                    bVar2.m35288e(aVar);
                    bVar2.m35288e(evaluatorM35297t);
                    aVar2 = bVar2;
                }
            }
            if (z9) {
                ((CombiningEvaluator.b) evaluator).m35284b(aVar2);
                evaluator2 = evaluator;
            } else {
                evaluator2 = aVar2;
            }
            this.f37507c.add(evaluator2);
        }
        aVar = new CombiningEvaluator.a(this.f37507c);
        evaluator = aVar;
        z9 = false;
        this.f37507c.clear();
        if (c10 == '>') {
            aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.b(aVar));
        } else if (c10 == ' ') {
            aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.e(aVar));
        } else if (c10 == '+') {
            aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.c(aVar));
        } else if (c10 == '~') {
            aVar2 = new CombiningEvaluator.a(evaluatorM35297t, new StructuralEvaluator.f(aVar));
        } else {
            if (c10 == ',') {
                throw new Selector.a("Unknown combinator: " + c10, new Object[0]);
            }
            if (aVar instanceof CombiningEvaluator.b) {
                CombiningEvaluator.b bVar3 = (CombiningEvaluator.b) aVar;
                bVar3.m35288e(evaluatorM35297t);
                aVar2 = bVar3;
            } else {
                CombiningEvaluator.b bVar4 = new CombiningEvaluator.b();
                bVar4.m35288e(aVar);
                bVar4.m35288e(evaluatorM35297t);
                aVar2 = bVar4;
            }
        }
        if (z9) {
            ((CombiningEvaluator.b) evaluator).m35284b(aVar2);
            evaluator2 = evaluator;
        } else {
            evaluator2 = aVar2;
        }
        this.f37507c.add(evaluator2);
    }

    /* JADX INFO: renamed from: g */
    public final int m35304g() {
        String strTrim = this.f37505a.m37055b(")").trim();
        Validate.m33215e(StringUtil2.m34198h(strTrim), "Index must be numeric");
        return Integer.parseInt(strTrim);
    }

    /* JADX INFO: renamed from: h */
    public final String m35305h() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        while (!this.f37505a.m37063j()) {
            if (this.f37505a.m37065l("(")) {
                sbM34192b.append("(");
                sbM34192b.append(this.f37505a.m37054a(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
                sbM34192b.append(")");
            } else if (this.f37505a.m37065l("[")) {
                sbM34192b.append("[");
                sbM34192b.append(this.f37505a.m37054a('[', ']'));
                sbM34192b.append("]");
            } else {
                if (this.f37505a.m37067n(f37501d)) {
                    break;
                }
                sbM34192b.append(this.f37505a.m37056c());
            }
        }
        return StringUtil2.m34204n(sbM34192b);
    }

    /* JADX INFO: renamed from: i */
    public final void m35306i(boolean z9) {
        this.f37505a.m37057d(z9 ? ":containsOwn" : ":contains");
        String strM37053s = TokenQueue.m37053s(this.f37505a.m37054a(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        Validate.m33219i(strM37053s, ":contains(text) query must not be empty");
        if (z9) {
            this.f37507c.add(new Evaluator.m(strM37053s));
        } else {
            this.f37507c.add(new Evaluator.n(strM37053s));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m35307j() {
        this.f37505a.m37057d(":containsData");
        String strM37053s = TokenQueue.m37053s(this.f37505a.m37054a(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        Validate.m33219i(strM37053s, ":containsData(text) query must not be empty");
        this.f37507c.add(new Evaluator.l(strM37053s));
    }

    /* JADX INFO: renamed from: k */
    public final void m35308k(boolean z9, boolean z10) {
        String strM34189b = Normalizer.m34189b(this.f37505a.m37055b(")"));
        Matcher matcher = f37503f.matcher(strM34189b);
        Matcher matcher2 = f37504g.matcher(strM34189b);
        int i10 = 2;
        int i11 = 1;
        if (!"odd".equals(strM34189b)) {
            if ("even".equals(strM34189b)) {
                i11 = 0;
            } else if (matcher.matches()) {
                int i12 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                i11 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i10 = i12;
            } else {
                if (!matcher2.matches()) {
                    throw new Selector.a("Could not parse nth-index '%s': unexpected format", strM34189b);
                }
                i11 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i10 = 0;
            }
        }
        if (z10) {
            if (z9) {
                this.f37507c.add(new Evaluator.B(i10, i11));
                return;
            } else {
                this.f37507c.add(new Evaluator.C(i10, i11));
                return;
            }
        }
        if (z9) {
            this.f37507c.add(new Evaluator.A(i10, i11));
        } else {
            this.f37507c.add(new Evaluator.z(i10, i11));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m35309l() {
        if (this.f37505a.m37064k("#")) {
            m35301d();
            return;
        }
        if (this.f37505a.m37064k(".")) {
            m35300c();
            return;
        }
        if (this.f37505a.m37069p() || this.f37505a.m37065l("*|")) {
            m35302e();
            return;
        }
        if (this.f37505a.m37065l("[")) {
            m35299b();
            return;
        }
        if (this.f37505a.m37064k("*")) {
            m35298a();
            return;
        }
        if (this.f37505a.m37064k(":lt(")) {
            m35313p();
            return;
        }
        if (this.f37505a.m37064k(":gt(")) {
            m35312o();
            return;
        }
        if (this.f37505a.m37064k(":eq(")) {
            m35311n();
            return;
        }
        if (this.f37505a.m37065l(":has(")) {
            m35310m();
            return;
        }
        if (this.f37505a.m37065l(":contains(")) {
            m35306i(false);
            return;
        }
        if (this.f37505a.m37065l(":containsOwn(")) {
            m35306i(true);
            return;
        }
        if (this.f37505a.m37065l(":containsData(")) {
            m35307j();
            return;
        }
        if (this.f37505a.m37065l(":matches(")) {
            m35314q(false);
            return;
        }
        if (this.f37505a.m37065l(":matchesOwn(")) {
            m35314q(true);
            return;
        }
        if (this.f37505a.m37065l(":not(")) {
            m35315r();
            return;
        }
        if (this.f37505a.m37064k(":nth-child(")) {
            m35308k(false, false);
            return;
        }
        if (this.f37505a.m37064k(":nth-last-child(")) {
            m35308k(true, false);
            return;
        }
        if (this.f37505a.m37064k(":nth-of-type(")) {
            m35308k(false, true);
            return;
        }
        if (this.f37505a.m37064k(":nth-last-of-type(")) {
            m35308k(true, true);
            return;
        }
        if (this.f37505a.m37064k(":first-child")) {
            this.f37507c.add(new Evaluator.v());
            return;
        }
        if (this.f37505a.m37064k(":last-child")) {
            this.f37507c.add(new Evaluator.x());
            return;
        }
        if (this.f37505a.m37064k(":first-of-type")) {
            this.f37507c.add(new Evaluator.w());
            return;
        }
        if (this.f37505a.m37064k(":last-of-type")) {
            this.f37507c.add(new Evaluator.y());
            return;
        }
        if (this.f37505a.m37064k(":only-child")) {
            this.f37507c.add(new Evaluator.D());
            return;
        }
        if (this.f37505a.m37064k(":only-of-type")) {
            this.f37507c.add(new Evaluator.E());
            return;
        }
        if (this.f37505a.m37064k(":empty")) {
            this.f37507c.add(new Evaluator.u());
        } else if (this.f37505a.m37064k(":root")) {
            this.f37507c.add(new Evaluator.F());
        } else {
            if (!this.f37505a.m37064k(":matchText")) {
                throw new Selector.a("Could not parse query '%s': unexpected token at '%s'", this.f37506b, this.f37505a.m37070q());
            }
            this.f37507c.add(new Evaluator.G());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m35310m() {
        this.f37505a.m37057d(":has");
        String strM37054a = this.f37505a.m37054a(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
        Validate.m33219i(strM37054a, ":has(el) subselect must not be empty");
        this.f37507c.add(new StructuralEvaluator.a(m35297t(strM37054a)));
    }

    /* JADX INFO: renamed from: n */
    public final void m35311n() {
        this.f37507c.add(new Evaluator.q(m35304g()));
    }

    /* JADX INFO: renamed from: o */
    public final void m35312o() {
        this.f37507c.add(new Evaluator.s(m35304g()));
    }

    /* JADX INFO: renamed from: p */
    public final void m35313p() {
        this.f37507c.add(new Evaluator.t(m35304g()));
    }

    /* JADX INFO: renamed from: q */
    public final void m35314q(boolean z9) {
        this.f37505a.m37057d(z9 ? ":matchesOwn" : ":matches");
        String strM37054a = this.f37505a.m37054a(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
        Validate.m33219i(strM37054a, ":matches(regex) query must not be empty");
        if (z9) {
            this.f37507c.add(new Evaluator.I(Pattern.compile(strM37054a)));
        } else {
            this.f37507c.add(new Evaluator.H(Pattern.compile(strM37054a)));
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m35315r() {
        this.f37505a.m37057d(":not");
        String strM37054a = this.f37505a.m37054a(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
        Validate.m33219i(strM37054a, ":not(selector) subselect must not be empty");
        this.f37507c.add(new StructuralEvaluator.d(m35297t(strM37054a)));
    }

    /* JADX INFO: renamed from: s */
    public Evaluator m35316s() {
        this.f37505a.m37062i();
        if (this.f37505a.m37067n(f37501d)) {
            this.f37507c.add(new StructuralEvaluator.g());
            m35303f(this.f37505a.m37056c());
        } else {
            m35309l();
        }
        while (!this.f37505a.m37063j()) {
            boolean zM37062i = this.f37505a.m37062i();
            if (this.f37505a.m37067n(f37501d)) {
                m35303f(this.f37505a.m37056c());
            } else if (zM37062i) {
                m35303f(' ');
            } else {
                m35309l();
            }
        }
        return this.f37507c.size() == 1 ? this.f37507c.get(0) : new CombiningEvaluator.a(this.f37507c);
    }
}
