package I6;

/** OrderedListItemSpan.java */
public class h implements android.text.style.LeadingMarginSpan {
    public final G6.c e;
    public final String i;
    public final android.graphics.Paint j;
    public int k;

    public h(G6.c item, String text) {
        android.graphics.Paint paint = I6.g.a();
        this.j = paint;
        this.e = item;
        this.i = text;
    }

    public void drawLeadingMargin(android.graphics.Canvas canvas, android.graphics.Paint paint, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, int value6, int value7, boolean flag, android.text.Layout layout) {
        if (!flag) {
            return;
        }
        boolean flag2 = M6.c.b(value6, charSequence, (Object) this);
        if (flag2) {
            android.graphics.Paint paint2 = this.j;
            paint2.set(paint);
            G6.c item = this.e;
            android.graphics.Paint paint3 = this.j;
            item.g(paint3);
            android.graphics.Paint paint4 = this.j;
            String text = this.i;
            float value8 = paint4.measureText(text);
            float value9 = (value8 + 0.5f);
            int value10 = (int) value9;
            G6.c item2 = this.e;
            int value11 = item2.j();
            if (value10 <= value11) {
                this.k = 0;
                if (value2 <= 0) {
                    int value12 = (value2 * value11);
                    int value13 = (value + value12);
                    int value14 = (value11 - value10);
                    int value15 = (value13 + value14);
                    String text2 = this.i;
                    float value16 = (float) value15;
                    float value17 = (float) value4;
                    android.graphics.Paint paint5 = this.j;
                    canvas.drawText(text2, value16, value17, paint5);
                    return;
                }
                int value18 = (value11 * value2);
                int value19 = (value + value18);
                int value20 = (value19 - value10);
                String text3 = this.i;
                float value21 = (float) value20;
                float value22 = (float) value4;
                android.graphics.Paint paint6 = this.j;
                canvas.drawText(text3, value21, value22, paint6);
                return;
            }
            this.k = value10;
            if (value2 <= 0) {
                int value23 = (value2 * value10);
                int value24 = (value + value23);
                int value25 = (value10 - value10);
                int value26 = (value24 + value25);
                String text4 = this.i;
                float value27 = (float) value26;
                float value28 = (float) value4;
                android.graphics.Paint paint7 = this.j;
                canvas.drawText(text4, value27, value28, paint7);
                return;
            }
            int value29 = (value10 * value2);
            int value30 = (value + value29);
            int value31 = (value30 - value10);
            String text5 = this.i;
            float value32 = (float) value31;
            float value33 = (float) value4;
            android.graphics.Paint paint8 = this.j;
            canvas.drawText(text5, value32, value33, paint8);
            return;
        }
    }

    public int getLeadingMargin(boolean flag) {
        int value = this.k;
        G6.c item = this.e;
        int value2 = item.j();
        return Math.max(value, value2);
    }
}
