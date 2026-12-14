package lowered.org.jsoup.parser;

/** org.jsoup.parser.e */
public final class e {
    public int e;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.java.util.ArrayList) self).$init(arg1);
        ((api.org.jsoup.parser.e) self).e = arg2;
        return;
    }

    /** b()Lorg/jsoup/parser/e; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.org.jsoup.parser.e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.org.jsoup.parser.e) o0).$init(i1, i1);
        return o0;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractCollection) self).size();
                    i1 = ((api.org.jsoup.parser.e) self).e;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
