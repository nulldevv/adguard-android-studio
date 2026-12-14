package N8;

/** Regex.kt */
public final class j$b extends f7.a implements N8.h {
    public final N8.j e;

    public j$b(N8.j item) {
        super();
        this.e = item;
    }

    public int a() {
        N8.j item = this.e;
        java.util.regex.MatchResult matchResult = N8.j.e(item);
        int value = matchResult.groupCount();
        return (value + 1);
    }

    public boolean b(N8.g item) {
        return super.contains((Object) item);
    }

    public final boolean contains(Object object) {
        if (object != null) {
            boolean flag = object instanceof N8.g;
            if (flag) {
                N8.g item = (N8.g) object;
                return this.b(item);
            }
            return false;
        }
        N8.g item2 = (N8.g) object;
        return this.b(item2);
    }

    public N8.g get(int value) {
        N8.j item = this.e;
        java.util.regex.MatchResult matchResult = N8.j.e(item);
        z7.h item2 = N8.l.d(matchResult, value);
        Integer integer = item2.k();
        int value2 = integer.intValue();
        if (value2 < 0) {
            return null;
        }
        N8.j item3 = this.e;
        java.util.regex.MatchResult matchResult2 = N8.j.e(item3);
        String text = matchResult2.group(value);
        kotlin.jvm.internal.p.f((Object) text, "group(...)");
        N8.g item4 = new N8.g(text, item2);
        return item4;
    }

    public boolean isEmpty() {
        return false;
    }

    public java.util.Iterator iterator() {
        z7.h item = f7.q.n((java.util.Collection) this);
        M8.h item2 = f7.q.Z((Iterable) item);
        N8.j$b$a item3 = new N8.j$b$a(this);
        M8.h item4 = M8.k.y(item2, (kotlin.jvm.functions.Function1) item3);
        return item4.iterator();
    }
}
