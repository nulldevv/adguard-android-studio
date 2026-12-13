package org.jsoup.parser;

/* JADX INFO: renamed from: org.jsoup.parser.d, reason: use source file name */
/* JADX INFO: compiled from: ParseError.java */
/* JADX INFO: loaded from: classes3.dex */
public class ParseError2 {

    /* JADX INFO: renamed from: a */
    public int f38945a;

    /* JADX INFO: renamed from: b */
    public String f38946b;

    public ParseError2(int i10, String str) {
        this.f38945a = i10;
        this.f38946b = str;
    }

    public String toString() {
        return this.f38945a + ": " + this.f38946b;
    }

    public ParseError2(int i10, String str, Object... objArr) {
        this.f38946b = String.format(str, objArr);
        this.f38945a = i10;
    }
}
