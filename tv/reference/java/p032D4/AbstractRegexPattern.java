package p032D4;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p197V7.Regex4;
import p197V7.Regex6;
import p197V7.StringsJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractRegexPattern.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R&\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"LD4/a;", "", "<init>", "()V", "", "line", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "[Ljava/lang/String;", "REGEXP_CHARS", "b", "Ljava/lang/String;", "REGEXP_CHARS_STR", "LV7/k;", "c", "LV7/k;", "getSANITIZING_PATTERN", "()LV7/k;", "SANITIZING_PATTERN", "", "Lm6/n;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "SENTRY_PII_REPLACEMENTS", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        String[] strArr = {CallerData.f8635NA, ".", "+", "[", "]", "(", ")", "{", "}", "#", " ", "\\", "$", "*", "|", "^"};
        this.REGEXP_CHARS = strArr;
        this.REGEXP_CHARS_STR = _Arrays.m22195b0(strArr, "", null, null, 0, null, null, 62, null);
        this.SANITIZING_PATTERN = new Regex4("(set-cookie|cookie|authorization):.*", Regex6.IGNORE_CASE);
        this.SENTRY_PII_REPLACEMENTS = Collections5.m22328p(Tuples3.m21624a("auth", "@uth"), Tuples3.m21624a("token", "t0ken"), Tuples3.m21624a("password", "p@ssword"), Tuples3.m21624a("secret", "s3cret"), Tuples3.m21624a("credential", "cred3ntial"), Tuples3.m21624a("bearer", "be@rer"));
    }

    /* JADX INFO: renamed from: a */
    public final String m771a(String line) {
        Intrinsics.m19859f(line, "line");
        if (this.SANITIZING_PATTERN.m7018a(line)) {
            line = this.SANITIZING_PATTERN.m7022f(line, "$1: [stripped]");
        }
        for (Tuples<String, String> tuples : this.SENTRY_PII_REPLACEMENTS) {
            line = StringsJVM.m7126C(line, tuples.m21608a(), tuples.m21609b(), true);
        }
        return line;
    }
}
