package b2;

/** TvDialogAllowlistAddItemViewModel.kt */
public final class j$a extends kotlin.jvm.internal.r implements B6.a {
    public final String e;
    public final b2.j i;

    public j$a(String text, b2.j item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public final b2.l$a a() {
        String text = this.e;
        if (text == null) {
            return b2.l$a.EmptyFieldError;
        }
        boolean flag = V7.o.y((CharSequence) text);
        if (!flag) {
            java.util.regex.Pattern pattern = android.util.Patterns.DOMAIN_NAME;
            String text2 = this.e;
            java.util.regex.Matcher matcher = pattern.matcher((CharSequence) text2);
            boolean flag2 = matcher.matches();
            if (flag2) {
                b2.j item = this.i;
                java.util.List list = b2.j.a(item);
                String text3 = this.e;
                java.util.Locale locale = java.util.Locale.ROOT;
                String text4 = text3.toLowerCase(locale);
                kotlin.jvm.internal.p.e((Object) text4, "toLowerCase(...)");
                boolean flag3 = list.contains((Object) text4);
                if (!flag3) {
                    String text5 = this.e;
                    String text6 = text5.toLowerCase(locale);
                    kotlin.jvm.internal.p.e((Object) text6, "toLowerCase(...)");
                    list.add((Object) text6);
                    b2.j item2 = this.i;
                    com.adguard.android.management.filtering.a item3 = b2.j.b(item2);
                    String text7 = n6.q.v0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                    item3.C1(text7);
                    return b2.l$a.Added;
                }
                return b2.l$a.DuplicateError;
            }
            return b2.l$a.NotValidError;
        }
        return b2.l$a.EmptyFieldError;
    }

    public Object invoke() {
        b2.l$a item = this.a();
        return item;
    }
}
