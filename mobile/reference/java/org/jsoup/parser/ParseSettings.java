package org.jsoup.parser;

import p391k9.Normalizer;
import p402l9.Attributes2;

/* JADX INFO: renamed from: org.jsoup.parser.f, reason: use source file name */
/* JADX INFO: compiled from: ParseSettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class ParseSettings {

    /* JADX INFO: renamed from: c */
    public static final ParseSettings f38948c = new ParseSettings(false, false);

    /* JADX INFO: renamed from: d */
    public static final ParseSettings f38949d = new ParseSettings(true, true);

    /* JADX INFO: renamed from: a */
    public final boolean f38950a;

    /* JADX INFO: renamed from: b */
    public final boolean f38951b;

    public ParseSettings(boolean z9, boolean z10) {
        this.f38950a = z9;
        this.f38951b = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m36983a(String str) {
        String strTrim = str.trim();
        return !this.f38951b ? Normalizer.m34188a(strTrim) : strTrim;
    }

    /* JADX INFO: renamed from: b */
    public Attributes2 m36984b(Attributes2 attributes2) {
        if (attributes2 != null && !this.f38951b) {
            attributes2.m34669A();
        }
        return attributes2;
    }

    /* JADX INFO: renamed from: c */
    public String m36985c(String str) {
        String strTrim = str.trim();
        return !this.f38950a ? Normalizer.m34188a(strTrim) : strTrim;
    }

    /* JADX INFO: renamed from: d */
    public boolean m36986d() {
        return this.f38951b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m36987e() {
        return this.f38950a;
    }
}
