package p197V7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p070H6._Ranges;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.k, reason: use source file name */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 '2\u00060\u0001j\u0002`\u0002:\u0001\u0015B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u001fJ%\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070&2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010+¨\u0006,"}, m19802d2 = {"LV7/k;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "LV7/m;", "option", "(Ljava/lang/String;LV7/m;)V", "", "options", "(Ljava/lang/String;Ljava/util/Set;)V", "", "input", "", "e", "(Ljava/lang/CharSequence;)Z", "a", "", "startIndex", "LV7/i;", "b", "(Ljava/lang/CharSequence;I)LV7/i;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;)LV7/i;", "replacement", "f", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", "g", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "h", "limit", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "Ljava/util/regex/Pattern;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Regex4 implements Serializable {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Pattern nativePattern;

    /* JADX INFO: renamed from: V7.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LV7/k$a;", "", "<init>", "()V", "", "flags", "b", "(I)I", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final int m7027b(int flags) {
            return (flags & 2) != 0 ? flags | 64 : flags;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Regex4(Pattern nativePattern) {
        Intrinsics.m19859f(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ MatchResult2 m7017c(Regex4 regex4, CharSequence charSequence, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return regex4.m7019b(charSequence, i9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7018a(CharSequence input) {
        Intrinsics.m19859f(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    /* JADX INFO: renamed from: b */
    public final MatchResult2 m7019b(CharSequence input, int startIndex) {
        Intrinsics.m19859f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        Intrinsics.m19858e(matcher, "matcher(...)");
        return Regex5.m7033f(matcher, startIndex, input);
    }

    /* JADX INFO: renamed from: d */
    public final MatchResult2 m7020d(CharSequence input) {
        Intrinsics.m19859f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        Intrinsics.m19858e(matcher, "matcher(...)");
        return Regex5.m7034g(matcher, input);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7021e(CharSequence input) {
        Intrinsics.m19859f(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    /* JADX INFO: renamed from: f */
    public final String m7022f(CharSequence input, String replacement) {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        Intrinsics.m19858e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: g */
    public final String m7023g(CharSequence input, Function1<? super MatchResult2, ? extends CharSequence> transform) {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(transform, "transform");
        int iIntValue = 0;
        MatchResult2 matchResult2M7017c = m7017c(this, input, 0, 2, null);
        if (matchResult2M7017c == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(input, iIntValue, matchResult2M7017c.mo7006c().getStart().intValue());
            sb.append(transform.invoke(matchResult2M7017c));
            iIntValue = matchResult2M7017c.mo7006c().getEndInclusive().intValue() + 1;
            matchResult2M7017c = matchResult2M7017c.next();
            if (iIntValue >= length) {
                break;
            }
        } while (matchResult2M7017c != null);
        if (iIntValue < length) {
            sb.append(input, iIntValue, length);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final String m7024h(CharSequence input, String replacement) {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(replacement, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        Intrinsics.m19858e(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m7025i(CharSequence input, int limit) {
        Intrinsics.m19859f(input, "input");
        Strings2.m7217y0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return CollectionsJVM.m22317e(input.toString());
        }
        ArrayList arrayList = new ArrayList(limit > 0 ? _Ranges.m2281e(limit, 10) : 10);
        int i9 = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i9 >= 0 && arrayList.size() == i9) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex4(String pattern) {
        Intrinsics.m19859f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        Intrinsics.m19858e(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex4(String pattern, Regex6 option) {
        Intrinsics.m19859f(pattern, "pattern");
        Intrinsics.m19859f(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.m7027b(option.getValue()));
        Intrinsics.m19858e(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex4(String pattern, Set<? extends Regex6> options) {
        Intrinsics.m19859f(pattern, "pattern");
        Intrinsics.m19859f(options, "options");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.m7027b(Regex5.m7037j(options)));
        Intrinsics.m19858e(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
