package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: renamed from: org.jsoup.parser.e, reason: use source file name */
/* JADX INFO: compiled from: ParseErrorList.java */
/* JADX INFO: loaded from: classes3.dex */
public class ParseErrorList extends ArrayList<ParseError2> {

    /* JADX INFO: renamed from: e */
    public final int f38947e;

    public ParseErrorList(int i10, int i11) {
        super(i10);
        this.f38947e = i11;
    }

    /* JADX INFO: renamed from: b */
    public static ParseErrorList m36981b() {
        return new ParseErrorList(0, 0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m36982a() {
        return size() < this.f38947e;
    }
}
