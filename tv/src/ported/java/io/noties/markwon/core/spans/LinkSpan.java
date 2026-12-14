package io.noties.markwon.core.spans;

/** LinkSpan.java */
public class LinkSpan extends android.text.style.URLSpan {
    public final O5.c e;
    public final String i;
    public final N5.c j;

    public LinkSpan(O5.c item, String text, N5.c item2) {
        super(text);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public void onClick(android.view.View view) {
        N5.c item = this.j;
        String text = this.i;
        item.a(view, text);
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        O5.c item = this.e;
        item.f(textPaint);
    }
}
