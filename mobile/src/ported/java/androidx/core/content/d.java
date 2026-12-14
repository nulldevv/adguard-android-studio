package androidx.core.content;

/** R8$$SyntheticClass */
public final class d implements androidx.core.util.Predicate {
    public final String a;

    public d(String text) {
        this.a = text;
    }

    public final boolean test(Object object) {
        String text = this.a;
        String text2 = (String) object;
        return text.equals((Object) text2);
    }
}
