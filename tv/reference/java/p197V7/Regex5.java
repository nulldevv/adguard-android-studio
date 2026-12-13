package p197V7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: V7.l, reason: use source file name */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"", "LV7/f;", "", "j", "(Ljava/lang/Iterable;)I", "Ljava/util/regex/Matcher;", "from", "", "input", "LV7/i;", "f", "(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)LV7/i;", "g", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)LV7/i;", "Ljava/util/regex/MatchResult;", "LH6/h;", "h", "(Ljava/util/regex/MatchResult;)LH6/h;", "groupIndex", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/regex/MatchResult;I)LH6/h;", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Regex5 {
    /* JADX INFO: renamed from: f */
    public static final MatchResult2 m7033f(Matcher matcher, int i9, CharSequence charSequence) {
        if (matcher.find(i9)) {
            return new Regex3(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final MatchResult2 m7034g(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new Regex3(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final PrimitiveRanges2 m7035h(MatchResult matchResult) {
        return _Ranges.m2291o(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: renamed from: i */
    public static final PrimitiveRanges2 m7036i(MatchResult matchResult, int i9) {
        return _Ranges.m2291o(matchResult.start(i9), matchResult.end(i9));
    }

    /* JADX INFO: renamed from: j */
    public static final int m7037j(Iterable<? extends Regex> iterable) {
        Iterator<? extends Regex> it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= it.next().getValue();
        }
        return value;
    }
}
