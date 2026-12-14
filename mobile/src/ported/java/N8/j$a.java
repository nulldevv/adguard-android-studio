package N8;

/** Regex.kt */
public final class j$a extends f7.c {
    public final N8.j i;

    public j$a(N8.j item) {
        super();
        this.i = item;
    }

    public int a() {
        N8.j item = this.i;
        java.util.regex.MatchResult matchResult = N8.j.e(item);
        int value = matchResult.groupCount();
        return (value + 1);
    }

    public String b(int value) {
        N8.j item = this.i;
        java.util.regex.MatchResult matchResult = N8.j.e(item);
        String text = matchResult.group(value);
        if (text != null) {
            return text;
        }
        return "";
    }

    public int c(String text) {
        return super.indexOf((Object) text);
    }

    public final boolean contains(Object object) {
        boolean flag = object instanceof String;
        if (flag) {
            String text = (String) object;
            return this.contains(text);
        }
        return false;
    }

    public boolean contains(String text) {
        return super.contains((Object) text);
    }

    public int d(String text) {
        return super.lastIndexOf((Object) text);
    }

    public Object get(int value) {
        String text = this.b(value);
        return text;
    }

    public final int indexOf(Object object) {
        boolean flag = object instanceof String;
        if (flag) {
            String text = (String) object;
            return this.c(text);
        }
        return -1;
    }

    public final int lastIndexOf(Object object) {
        boolean flag = object instanceof String;
        if (flag) {
            String text = (String) object;
            return this.d(text);
        }
        return -1;
    }
}
