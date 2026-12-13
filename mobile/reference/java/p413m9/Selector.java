package p413m9;

import p380j9.Validate;
import p402l9.Element;

/* JADX INFO: renamed from: m9.i, reason: use source file name */
/* JADX INFO: compiled from: Selector.java */
/* JADX INFO: loaded from: classes3.dex */
public class Selector {

    /* JADX INFO: renamed from: m9.i$a */
    /* JADX INFO: compiled from: Selector.java */
    public static class a extends IllegalStateException {
        public a(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static Elements m35317a(String str, Element element) {
        Validate.m33218h(str);
        return m35318b(QueryParser.m35297t(str), element);
    }

    /* JADX INFO: renamed from: b */
    public static Elements m35318b(Evaluator evaluator, Element element) {
        Validate.m33220j(evaluator);
        Validate.m33220j(element);
        return Collector.m35279a(evaluator, element);
    }

    /* JADX INFO: renamed from: c */
    public static Element m35319c(String str, Element element) {
        Validate.m33218h(str);
        return Collector.m35280b(QueryParser.m35297t(str), element);
    }
}
