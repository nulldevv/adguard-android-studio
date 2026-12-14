package V7;

/** Regex.kt */
public final class j implements V7.i {
    public final java.util.regex.Matcher a;
    public final CharSequence b;
    public final V7.h c;
    public java.util.List d;

    public j(java.util.regex.Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.p.f((Object) matcher, "matcher");
        kotlin.jvm.internal.p.f((Object) input, "input");
        this.a = matcher;
        this.b = input;
        V7.j$b item = new V7.j$b(this);
        this.c = item;
    }

    public static final java.util.regex.MatchResult d(V7.j item) {
        return item.e();
    }

    public V7.i$b a() {
        return V7.i$a.a((V7.i) this);
    }

    public java.util.List b() {
        java.util.List list = this.d;
        if (list != null) {
            java.util.List list2 = this.d;
            kotlin.jvm.internal.p.c((Object) list2);
            return list2;
        }
        V7.j$a item = new V7.j$a(this);
        this.d = item;
        java.util.List list3 = this.d;
        kotlin.jvm.internal.p.c((Object) list3);
        return list3;
    }

    public H6.h c() {
        java.util.regex.MatchResult matchResult = this.e();
        return V7.l.c(matchResult);
    }

    public final java.util.regex.MatchResult e() {
        java.util.regex.Matcher matcher = this.a;
        return matcher;
    }

    public String getValue() {
        java.util.regex.MatchResult matchResult = this.e();
        String text = matchResult.group();
        kotlin.jvm.internal.p.e((Object) text, "group(...)");
        return text;
    }

    public V7.i next() {
        java.util.regex.MatchResult matchResult = this.e();
        int value = matchResult.end();
        java.util.regex.MatchResult matchResult2 = this.e();
        int value2 = matchResult2.end();
        java.util.regex.MatchResult matchResult3 = this.e();
        int value3 = matchResult3.start();
        if (value2 != value3) {
            int value4 = (value + 0);
            CharSequence charSequence = this.b;
            int value5 = charSequence.length();
            if (value4 > value5) {
                return null;
            }
            java.util.regex.Matcher matcher = this.a;
            java.util.regex.Pattern pattern = matcher.pattern();
            CharSequence charSequence2 = this.b;
            java.util.regex.Matcher matcher2 = pattern.matcher(charSequence2);
            kotlin.jvm.internal.p.e((Object) matcher2, "matcher(...)");
            CharSequence charSequence3 = this.b;
            V7.i item = V7.l.a(matcher2, value4, charSequence3);
            return item;
        }
        int value6 = (value + 1);
        CharSequence charSequence4 = this.b;
        int value7 = charSequence4.length();
        if (value6 > value7) {
            return null;
        }
        java.util.regex.Matcher matcher3 = this.a;
        java.util.regex.Pattern pattern2 = matcher3.pattern();
        CharSequence charSequence5 = this.b;
        java.util.regex.Matcher matcher4 = pattern2.matcher(charSequence5);
        kotlin.jvm.internal.p.e((Object) matcher4, "matcher(...)");
        CharSequence charSequence6 = this.b;
        V7.i item2 = V7.l.a(matcher4, value6, charSequence6);
        return item2;
    }
}
