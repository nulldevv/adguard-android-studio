package io.noties.markwon.core.spans;

/** LinkSpan.java */
public class LinkSpan extends android.text.style.URLSpan {
    public final G6.c e;
    public final String i;
    public final F6.c j;

    public LinkSpan(G6.c item, String text, F6.c item2) {
        super(text);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public void onClick(android.view.View view) {
        F6.c item = this.j;
        String text = this.i;
        item.a(view, text);
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        G6.c item = this.e;
        item.f(textPaint);
    }
}
