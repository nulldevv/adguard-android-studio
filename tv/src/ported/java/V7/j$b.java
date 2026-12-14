package V7;

/** Regex.kt */
public final class j$b extends n6.a implements V7.h {
    public final V7.j e;

    public j$b(V7.j item) {
        super();
        this.e = item;
    }

    public int a() {
        V7.j item = this.e;
        java.util.regex.MatchResult matchResult = V7.j.d(item);
        int value = matchResult.groupCount();
        return (value + 1);
    }

    public boolean b(V7.g item) {
        return super.contains((Object) item);
    }

    public V7.g c(int value) {
        V7.j item = this.e;
        java.util.regex.MatchResult matchResult = V7.j.d(item);
        H6.h item2 = V7.l.d(matchResult, value);
        Integer integer = item2.k();
        int value2 = integer.intValue();
        if (value2 < 0) {
            return null;
        }
        V7.j item3 = this.e;
        java.util.regex.MatchResult matchResult2 = V7.j.d(item3);
        String text = matchResult2.group(value);
        kotlin.jvm.internal.p.e((Object) text, "group(...)");
        V7.g item4 = new V7.g(text, item2);
        return item4;
    }

    public final boolean contains(Object object) {
        if (object != null) {
            boolean flag = object instanceof V7.g;
            if (flag) {
                V7.g item = (V7.g) object;
                return this.b(item);
            }
            return false;
        }
        V7.g item2 = (V7.g) object;
        return this.b(item2);
    }

    public boolean isEmpty() {
        return false;
    }

    public java.util.Iterator iterator() {
        H6.h item = n6.q.n((java.util.Collection) this);
        U7.h item2 = n6.q.Z((Iterable) item);
        V7.j$b$a item3 = new V7.j$b$a(this);
        U7.h item4 = U7.k.y(item2, (kotlin.jvm.functions.Function1) item3);
        return item4.iterator();
    }
}
