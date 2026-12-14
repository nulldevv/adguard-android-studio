package lowered.org.jsoup.parser;

/** org.jsoup.parser.l$X */
public final class l$X {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.l) self).$init(arg1, arg2, o0);
        return;
    }

    /** read(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;)V */
    public static void read(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.org.jsoup.parser.a) arg2).e();
                    i0 = 9;
                    if (iA2 == i0) { block = 14; continue; }
                case 1:
                    i0 = 10;
                    if (iA2 == i0) { block = 14; continue; }
                case 2:
                    i0 = 12;
                    if (iA2 == i0) { block = 14; continue; }
                case 3:
                    i0 = 13;
                    if (iA2 == i0) { block = 14; continue; }
                case 4:
                    i0 = 32;
                    if (iA2 == i0) { block = 14; continue; }
                case 5:
                    i0 = 34;
                    if (iA2 == i0) { block = 13; continue; }
                case 6:
                    i0 = 39;
                    if (iA2 == i0) { block = 12; continue; }
                case 7:
                    i0 = 62;
                    i1 = 1;
                    if (iA2 == i0) { block = 11; continue; }
                case 8:
                    i0 = 65535;
                    if (iA2 == i0) { block = 10; continue; }
                case 9:
                    ((api.org.jsoup.parser.k) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.k) arg1).m;
                    ((api.org.jsoup.parser.i$e) arg2).f = i1;
                    arg2 = api.org.jsoup.parser.l.BogusDoctype;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 15; continue;
                case 10:
                    ((api.org.jsoup.parser.k) arg1).q(self);
                    arg2 = ((api.org.jsoup.parser.k) arg1).m;
                    ((api.org.jsoup.parser.i$e) arg2).f = i1;
                    ((api.org.jsoup.parser.k) arg1).o();
                    arg2 = api.org.jsoup.parser.l.Data;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 15; continue;
                case 11:
                    ((api.org.jsoup.parser.k) arg1).s(self);
                    arg2 = ((api.org.jsoup.parser.k) arg1).m;
                    ((api.org.jsoup.parser.i$e) arg2).f = i1;
                    ((api.org.jsoup.parser.k) arg1).o();
                    arg2 = api.org.jsoup.parser.l.Data;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 15; continue;
                case 12:
                    ((api.org.jsoup.parser.k) arg1).s(self);
                    arg2 = api.org.jsoup.parser.l.DoctypePublicIdentifier_singleQuoted;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 15; continue;
                case 13:
                    ((api.org.jsoup.parser.k) arg1).s(self);
                    arg2 = api.org.jsoup.parser.l.DoctypePublicIdentifier_doubleQuoted;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                    block = 15; continue;
                case 14:
                    arg2 = api.org.jsoup.parser.l.BeforeDoctypePublicIdentifier;
                    ((api.org.jsoup.parser.k) arg1).v(arg2);
                case 15:
                    return;
            }
        }
    }
}
