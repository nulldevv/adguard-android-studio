package m9;

/** Selector.java */
public class i$a extends IllegalStateException {
    public i$a(String text, Object... value) {
        super(String.format(text, value));
    }
}
