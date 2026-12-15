package N8;

import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import z7.h;

/** Regex.kt */
@kotlin.Metadata(
    d1 = {"\u00000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"},
    d2 = {"", "LN8/f;", "", "j", "(Ljava/lang/Iterable;)I", "Ljava/util/regex/Matcher;", "from", "", "input", "LN8/i;", "f", "(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)LN8/i;", "g", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)LN8/i;", "Ljava/util/regex/MatchResult;", "Lz7/h;", "h", "(Ljava/util/regex/MatchResult;)Lz7/h;", "groupIndex", "i", "(Ljava/util/regex/MatchResult;I)Lz7/h;", "kotlin-stdlib"},
    k = 2,
    mv = {1, 9, 0}
)
public final class l {
    private l() {}

    public static final i a(Matcher matcher, int number, CharSequence charSequence) {
        return f(matcher, number, charSequence);
    }

    public static final i b(Matcher matcher, CharSequence charSequence) {
        return g(matcher, charSequence);
    }

    public static final h c(MatchResult matchResult) {
        return h(matchResult);
    }

    public static final h d(MatchResult matchResult, int number) {
        return i(matchResult, number);
    }

    public static final int e(Iterable iterable) {
        return j(iterable);
    }

    public static final i f(Matcher matcher, int number, CharSequence charSequence) {
        j value;
        if (!matcher.find(number)) {
            value = null;
        } else {
            value = new j(matcher, charSequence);
        }

        return value;
    }

    public static final i g(Matcher matcher, CharSequence charSequence) {
        j value;
        if (!matcher.matches()) {
            value = null;
        } else {
            value = new j(matcher, charSequence);
        }

        return value;
    }

    public static final h h(MatchResult matchResult) {
        return z7.l.q(matchResult.start(), matchResult.end());
    }

    public static final h i(MatchResult matchResult, int number) {
        return z7.l.q(matchResult.start(number), matchResult.end(number));
    }

    public static final int j(Iterable iterable) {
        Iterator iterator = iterable.iterator();
        int number = 0;

        while (iterator.hasNext()) {
            number |= ((f)iterator.next()).getValue();
        }

        return number;
    }
}
