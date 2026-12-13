package p139N8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p334f7.CollectionsJVM;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.k, reason: use source file name */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 '2\u00060\u0001j\u0002`\u0002:\u0001\u0015B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u001fJ%\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070&2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010+¨\u0006,"}, m34209d2 = {"LN8/k;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "LN8/m;", "option", "(Ljava/lang/String;LN8/m;)V", "", "options", "(Ljava/lang/String;Ljava/util/Set;)V", "", "input", "", "e", "(Ljava/lang/CharSequence;)Z", "a", "", "startIndex", "LN8/i;", "b", "(Ljava/lang/CharSequence;I)LN8/i;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;)LN8/i;", "replacement", "f", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", "g", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "h", "limit", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "Ljava/util/regex/Pattern;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Regex4 implements Serializable {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Pattern nativePattern;

    /* JADX INFO: renamed from: N8.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LN8/k$a;", "", "<init>", "()V", "", "flags", "b", "(I)I", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final int m8877b(int flags) {
            return (flags & 2) != 0 ? flags | 64 : flags;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Regex4(Pattern nativePattern) {
        Intrinsics3.m34267g(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ MatchResult2 m8867c(Regex4 regex4, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex4.m8869b(charSequence, i10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8868a(CharSequence input) {
        Intrinsics3.m34267g(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    /* JADX INFO: renamed from: b */
    public final MatchResult2 m8869b(CharSequence input, int startIndex) {
        Intrinsics3.m34267g(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        Intrinsics3.m34266f(matcher, "matcher(...)");
        return Regex5.m8883f(matcher, startIndex, input);
    }

    /* JADX INFO: renamed from: d */
    public final MatchResult2 m8870d(CharSequence input) {
        Intrinsics3.m34267g(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        Intrinsics3.m34266f(matcher, "matcher(...)");
        return Regex5.m8884g(matcher, input);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8871e(CharSequence input) {
        Intrinsics3.m34267g(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    /* JADX INFO: renamed from: f */
    public final String m8872f(CharSequence input, String replacement) {
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        Intrinsics3.m34266f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: g */
    public final String m8873g(CharSequence input, Function1<? super MatchResult2, ? extends CharSequence> transform) {
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(transform, "transform");
        int iIntValue = 0;
        MatchResult2 matchResult2M8867c = m8867c(this, input, 0, 2, null);
        if (matchResult2M8867c == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(input, iIntValue, matchResult2M8867c.mo8857d().getStart().intValue());
            sb.append(transform.invoke(matchResult2M8867c));
            iIntValue = matchResult2M8867c.mo8857d().getEndInclusive().intValue() + 1;
            matchResult2M8867c = matchResult2M8867c.next();
            if (iIntValue >= length) {
                break;
            }
        } while (matchResult2M8867c != null);
        if (iIntValue < length) {
            sb.append(input, iIntValue, length);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final String m8874h(CharSequence input, String replacement) {
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(replacement, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        Intrinsics3.m34266f(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m8875i(CharSequence input, int limit) {
        Intrinsics3.m34267g(input, "input");
        Strings2.m9071y0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return CollectionsJVM.m28616e(input.toString());
        }
        ArrayList arrayList = new ArrayList(limit > 0 ? _Ranges.m40822f(limit, 10) : 10);
        int i10 = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i10 >= 0 && arrayList.size() == i10) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex4(String pattern) {
        Intrinsics3.m34267g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        Intrinsics3.m34266f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex4(String pattern, Regex6 option) {
        Intrinsics3.m34267g(pattern, "pattern");
        Intrinsics3.m34267g(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.m8877b(option.getValue()));
        Intrinsics3.m34266f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex4(String pattern, Set<? extends Regex6> options) {
        Intrinsics3.m34267g(pattern, "pattern");
        Intrinsics3.m34267g(options, "options");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.m8877b(Regex5.m8887j(options)));
        Intrinsics3.m34266f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
