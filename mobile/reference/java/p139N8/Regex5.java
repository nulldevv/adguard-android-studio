package p139N8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: N8.l, reason: use source file name */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"", "LN8/f;", "", "j", "(Ljava/lang/Iterable;)I", "Ljava/util/regex/Matcher;", "from", "", "input", "LN8/i;", "f", "(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)LN8/i;", "g", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)LN8/i;", "Ljava/util/regex/MatchResult;", "Lz7/h;", "h", "(Ljava/util/regex/MatchResult;)Lz7/h;", "groupIndex", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/regex/MatchResult;I)Lz7/h;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Regex5 {
    /* JADX INFO: renamed from: f */
    public static final MatchResult2 m8883f(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new Regex3(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final MatchResult2 m8884g(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new Regex3(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final PrimitiveRanges2 m8885h(MatchResult matchResult) {
        return _Ranges.m40833q(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: renamed from: i */
    public static final PrimitiveRanges2 m8886i(MatchResult matchResult, int i10) {
        return _Ranges.m40833q(matchResult.start(i10), matchResult.end(i10));
    }

    /* JADX INFO: renamed from: j */
    public static final int m8887j(Iterable<? extends Regex> iterable) {
        Iterator<? extends Regex> it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= it.next().getValue();
        }
        return value;
    }
}
