package U5;

/** ImageLayer.java */
public class d extends U5.b {
    public final android.graphics.Paint D;
    public final android.graphics.Rect E;
    public final android.graphics.Rect F;
    public final com.airbnb.lottie.E G;
    public P5.a H;
    public P5.a I;

    public d(com.airbnb.lottie.D item, U5.e item2) {
        super(item, item2);
        N5.a item3 = new N5.a(3);
        this.D = item3;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.E = rect;
        android.graphics.Rect rect2 = new android.graphics.Rect();
        this.F = rect2;
        String text = item2.m();
        com.airbnb.lottie.E item4 = item.M(text);
        this.G = item4;
    }

    public final android.graphics.Bitmap O() {
        P5.a item = this.I;
        if (item == null) {
            U5.e item2 = this.q;
            String text = item2.m();
            com.airbnb.lottie.D item3 = this.p;
            android.graphics.Bitmap bitmap = item3.E(text);
            if (bitmap == null) {
                com.airbnb.lottie.E item4 = this.G;
                if (item4 == null) {
                    return null;
                }
                return item4.a();
            }
            return bitmap;
        }
        Object object = item.h();
        android.graphics.Bitmap bitmap2 = (android.graphics.Bitmap) object;
        if (bitmap2 == null) {
            U5.e item5 = this.q;
            String text2 = item5.m();
            com.airbnb.lottie.D item6 = this.p;
            android.graphics.Bitmap bitmap3 = item6.E(text2);
            if (bitmap3 == null) {
                com.airbnb.lottie.E item7 = this.G;
                if (item7 == null) {
                    return null;
                }
                return item7.a();
            }
            return bitmap3;
        }
        return bitmap2;
    }

    public void e(android.graphics.RectF rectF, android.graphics.Matrix matrix, boolean flag) {
        super.e(rectF, matrix, flag);
        com.airbnb.lottie.E item = this.G;
        if (item == null) {
            return;
        }
        float value = Y5.h.e();
        com.airbnb.lottie.E item2 = this.G;
        int value2 = item2.e();
        float value3 = (float) value2;
        float value4 = (value3 * value);
        com.airbnb.lottie.E item3 = this.G;
        int value5 = item3.c();
        float value6 = (float) value5;
        float value7 = (value6 * value);
        rectF.set(0.0f, 0.0f, value4, value7);
        android.graphics.Matrix matrix2 = this.o;
        matrix2.mapRect(rectF);
    }

    public void g(Object object, Z5.c item) {
        super.g(object, item);
        android.graphics.ColorFilter colorFilter = com.airbnb.lottie.I.K;
        if (object != colorFilter) {
            android.graphics.Bitmap bitmap = com.airbnb.lottie.I.N;
            if (object != bitmap) {
                return;
            }
            if (item != null) {
                P5.q item2 = new P5.q(item);
                this.I = item2;
                return;
            }
            this.I = null;
            return;
        }
        if (item != null) {
            P5.q item3 = new P5.q(item);
            this.H = item3;
            return;
        }
        this.H = null;
    }

    public void t(android.graphics.Canvas canvas, android.graphics.Matrix matrix, int value) {
        android.graphics.Bitmap bitmap = this.O();
        if (bitmap == null) {
            return;
        }
        boolean flag = bitmap.isRecycled();
        if (flag) {
            return;
        }
        com.airbnb.lottie.E item = this.G;
        if (item != null) {
            float value2 = Y5.h.e();
            android.graphics.Paint paint = this.D;
            paint.setAlpha(value);
            P5.a item2 = this.H;
            if (item2 == null) {
                canvas.save();
                canvas.concat(matrix);
                android.graphics.Rect rect = this.E;
                int value3 = bitmap.getWidth();
                int value4 = bitmap.getHeight();
                rect.set(0, 0, value3, value4);
                com.airbnb.lottie.D item3 = this.p;
                boolean flag2 = item3.N();
                if (!flag2) {
                    android.graphics.Rect rect2 = this.F;
                    int value5 = bitmap.getWidth();
                    float value6 = (float) value5;
                    float value7 = (value6 * value2);
                    int value8 = (int) value7;
                    int value9 = bitmap.getHeight();
                    float value10 = (float) value9;
                    float value11 = (value10 * value2);
                    int value12 = (int) value11;
                    rect2.set(0, 0, value8, value12);
                    android.graphics.Rect rect3 = this.E;
                    android.graphics.Rect rect4 = this.F;
                    android.graphics.Paint paint2 = this.D;
                    canvas.drawBitmap(bitmap, rect3, rect4, paint2);
                    canvas.restore();
                    return;
                }
                android.graphics.Rect rect5 = this.F;
                com.airbnb.lottie.E item4 = this.G;
                int value13 = item4.e();
                float value14 = (float) value13;
                float value15 = (value14 * value2);
                int value16 = (int) value15;
                com.airbnb.lottie.E item5 = this.G;
                int value17 = item5.c();
                float value18 = (float) value17;
                float value19 = (value18 * value2);
                int value20 = (int) value19;
                rect5.set(0, 0, value16, value20);
                android.graphics.Rect rect6 = this.E;
                android.graphics.Rect rect7 = this.F;
                android.graphics.Paint paint3 = this.D;
                canvas.drawBitmap(bitmap, rect6, rect7, paint3);
                canvas.restore();
                return;
            }
            android.graphics.Paint paint4 = this.D;
            Object object = item2.h();
            android.graphics.ColorFilter colorFilter = (android.graphics.ColorFilter) object;
            paint4.setColorFilter(colorFilter);
            canvas.save();
            canvas.concat(matrix);
            android.graphics.Rect rect8 = this.E;
            int value21 = bitmap.getWidth();
            int value22 = bitmap.getHeight();
            rect8.set(0, 0, value21, value22);
            com.airbnb.lottie.D item6 = this.p;
            boolean flag3 = item6.N();
            if (!flag3) {
                android.graphics.Rect rect9 = this.F;
                int value23 = bitmap.getWidth();
                float value24 = (float) value23;
                float value25 = (value24 * value2);
                int value26 = (int) value25;
                int value27 = bitmap.getHeight();
                float value28 = (float) value27;
                float value29 = (value28 * value2);
                int value30 = (int) value29;
                rect9.set(0, 0, value26, value30);
                android.graphics.Rect rect10 = this.E;
                android.graphics.Rect rect11 = this.F;
                android.graphics.Paint paint5 = this.D;
                canvas.drawBitmap(bitmap, rect10, rect11, paint5);
                canvas.restore();
                return;
            }
            android.graphics.Rect rect12 = this.F;
            com.airbnb.lottie.E item7 = this.G;
            int value31 = item7.e();
            float value32 = (float) value31;
            float value33 = (value32 * value2);
            int value34 = (int) value33;
            com.airbnb.lottie.E item8 = this.G;
            int value35 = item8.c();
            float value36 = (float) value35;
            float value37 = (value36 * value2);
            int value38 = (int) value37;
            rect12.set(0, 0, value34, value38);
            android.graphics.Rect rect13 = this.E;
            android.graphics.Rect rect14 = this.F;
            android.graphics.Paint paint6 = this.D;
            canvas.drawBitmap(bitmap, rect13, rect14, paint6);
            canvas.restore();
            return;
        }
    }
}
