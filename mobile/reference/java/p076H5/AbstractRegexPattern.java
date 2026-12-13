package p076H5;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.Regex6;
import p139N8.StringsJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H5.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractRegexPattern.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R&\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LH5/a;", "", "<init>", "()V", "", "line", "b", "(Ljava/lang/String;)Ljava/lang/String;", "input", "a", "", "[Ljava/lang/String;", "REGEXP_CHARS", "Ljava/lang/String;", "REGEXP_CHARS_STR", "LN8/k;", "c", "LN8/k;", "getSANITIZING_PATTERN", "()LN8/k;", "SANITIZING_PATTERN", "", "Le7/n;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "SENTRY_PII_REPLACEMENTS", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractRegexPattern {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String[] REGEXP_CHARS;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String REGEXP_CHARS_STR;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Regex4 SANITIZING_PATTERN;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<Tuples<String, String>> SENTRY_PII_REPLACEMENTS;

    public AbstractRegexPattern() {
        String[] strArr = {CallerData.f14938NA, ".", "+", "[", "]", "(", ")", "{", "}", "#", " ", "\\", "$", "*", "|", "^"};
        this.REGEXP_CHARS = strArr;
        this.REGEXP_CHARS_STR = _Arrays.m28497e0(strArr, "", null, null, 0, null, null, 62, null);
        this.SANITIZING_PATTERN = new Regex4("(set-cookie|cookie|authorization):.*", Regex6.IGNORE_CASE);
        this.SENTRY_PII_REPLACEMENTS = Collections4.m28627p(Tuples3.m27680a("auth", "@uth"), Tuples3.m27680a("token", "t0ken"), Tuples3.m27680a("password", "p@ssword"), Tuples3.m27680a("secret", "s3cret"), Tuples3.m27680a("credential", "cred3ntial"), Tuples3.m27680a("bearer", "be@rer"));
    }

    /* JADX INFO: renamed from: a */
    public final String m4407a(String input) {
        MatchResult2 matchResult2M8867c;
        if (input == null || (matchResult2M8867c = Regex4.m8867c(new Regex4(PatternsCompat2.f3237a.m4409a()), input, 0, 2, null)) == null) {
            return null;
        }
        return matchResult2M8867c.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final String m4408b(String line) {
        Intrinsics3.m34267g(line, "line");
        if (this.SANITIZING_PATTERN.m8868a(line)) {
            line = this.SANITIZING_PATTERN.m8872f(line, "$1: [stripped]");
        }
        for (Tuples<String, String> tuples : this.SENTRY_PII_REPLACEMENTS) {
            line = StringsJVM.m8980C(line, tuples.m27664a(), tuples.m27665b(), true);
        }
        return line;
    }
}
