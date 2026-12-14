package n6;

/** AbstractCollection.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final n6.a e;

    public a$a(n6.a item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(Object object) {
        n6.a item = this.e;
        if (object != item) {
            String text = String.valueOf(object);
            return text;
        }
        return "(this Collection)";
    }

    public Object invoke(Object object) {
        CharSequence charSequence = this.a(object);
        return charSequence;
    }
}
