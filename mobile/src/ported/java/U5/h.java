package U5;

/** SolidLayer.java */
public class h extends U5.b {
    public final android.graphics.RectF D;
    public final android.graphics.Paint E;
    public final float[] F;
    public final android.graphics.Path G;
    public final U5.e H;
    public P5.a I;

    public h(com.airbnb.lottie.D item, U5.e item2) {
        super(item, item2);
        android.graphics.RectF rectF = new android.graphics.RectF();
        this.D = rectF;
        N5.a item3 = new N5.a();
        this.E = item3;
        float[] array = new float[8];
        this.F = array;
        android.graphics.Path path = new android.graphics.Path();
        this.G = path;
        this.H = item2;
        ((android.graphics.Paint) item3).setAlpha(0);
        android.graphics.Paint.Style style = android.graphics.Paint.Style.FILL;
        ((android.graphics.Paint) item3).setStyle(style);
        int value = item2.o();
        ((android.graphics.Paint) item3).setColor(value);
    }

    public void e(android.graphics.RectF rectF, android.graphics.Matrix matrix, boolean flag) {
        super.e(rectF, matrix, flag);
        android.graphics.RectF rectF2 = this.D;
        U5.e item = this.H;
        int value = item.q();
        float value2 = (float) value;
        U5.e item2 = this.H;
        int value3 = item2.p();
        float value4 = (float) value3;
        rectF2.set(0.0f, 0.0f, value2, value4);
        android.graphics.Matrix matrix2 = this.o;
        android.graphics.RectF rectF3 = this.D;
        matrix2.mapRect(rectF3);
        android.graphics.RectF rectF4 = this.D;
        rectF.set(rectF4);
    }

    public void g(Object object, Z5.c item) {
        super.g(object, item);
        android.graphics.ColorFilter colorFilter = com.airbnb.lottie.I.K;
        if (object != colorFilter) {
            return;
        }
        if (item != null) {
            P5.q item2 = new P5.q(item);
            this.I = item2;
            return;
        }
        this.I = null;
    }

    public void t(android.graphics.Canvas canvas, android.graphics.Matrix matrix, int value) {
        U5.e item = this.H;
        int value2 = item.o();
        int value3 = android.graphics.Color.alpha(value2);
        if (value3 != 0) {
            P5.p item2 = this.x;
            P5.a item3 = item2.h();
            if (item3 != null) {
                P5.p item4 = this.x;
                P5.a item5 = item4.h();
                Object object = item5.h();
                Integer integer = (Integer) object;
                int value4 = integer.intValue();
                float value5 = (float) value;
                float value6 = (value5 / 255.0f);
                float value7 = (float) value3;
                float value8 = (value7 / 255.0f);
                float value9 = (float) value4;
                float value10 = (value8 * value9);
                float value11 = (value10 / 100.0f);
                float value12 = (value6 * value11);
                float value13 = (value12 * 255.0f);
                int value14 = (int) value13;
                android.graphics.Paint paint = this.E;
                paint.setAlpha(value14);
                P5.a item6 = this.I;
                if (item6 == null) {
                    if (value14 <= 0) {
                        return;
                    }
                    float[] array = this.F;
                    array[0] = 0.0f;
                    array[1] = 0.0f;
                    U5.e item7 = this.H;
                    int value15 = item7.q();
                    float value16 = (float) value15;
                    array[2] = value16;
                    float[] array2 = this.F;
                    array2[3] = 0.0f;
                    U5.e item8 = this.H;
                    int value17 = item8.q();
                    float value18 = (float) value17;
                    array2[4] = value18;
                    float[] array3 = this.F;
                    U5.e item9 = this.H;
                    int value19 = item9.p();
                    float value20 = (float) value19;
                    array3[5] = value20;
                    float[] array4 = this.F;
                    array4[6] = 0.0f;
                    U5.e item10 = this.H;
                    int value21 = item10.p();
                    float value22 = (float) value21;
                    array4[7] = value22;
                    float[] array5 = this.F;
                    matrix.mapPoints(array5);
                    android.graphics.Path path = this.G;
                    path.reset();
                    android.graphics.Path path2 = this.G;
                    float[] array6 = this.F;
                    float value23 = array6[0];
                    float value24 = array6[1];
                    path2.moveTo(value23, value24);
                    android.graphics.Path path3 = this.G;
                    float[] array7 = this.F;
                    float value25 = array7[2];
                    float value26 = array7[3];
                    path3.lineTo(value25, value26);
                    android.graphics.Path path4 = this.G;
                    float[] array8 = this.F;
                    float value27 = array8[4];
                    float value28 = array8[5];
                    path4.lineTo(value27, value28);
                    android.graphics.Path path5 = this.G;
                    float[] array9 = this.F;
                    float value29 = array9[6];
                    float value30 = array9[7];
                    path5.lineTo(value29, value30);
                    android.graphics.Path path6 = this.G;
                    float[] array10 = this.F;
                    float value31 = array10[0];
                    float value32 = array10[1];
                    path6.lineTo(value31, value32);
                    android.graphics.Path path7 = this.G;
                    path7.close();
                    android.graphics.Path path8 = this.G;
                    android.graphics.Paint paint2 = this.E;
                    canvas.drawPath(path8, paint2);
                    return;
                }
                android.graphics.Paint paint3 = this.E;
                Object object2 = item6.h();
                android.graphics.ColorFilter colorFilter = (android.graphics.ColorFilter) object2;
                paint3.setColorFilter(colorFilter);
                if (value14 <= 0) {
                    return;
                }
                float[] array11 = this.F;
                array11[0] = 0.0f;
                array11[1] = 0.0f;
                U5.e item11 = this.H;
                int value33 = item11.q();
                float value34 = (float) value33;
                array11[2] = value34;
                float[] array12 = this.F;
                array12[3] = 0.0f;
                U5.e item12 = this.H;
                int value35 = item12.q();
                float value36 = (float) value35;
                array12[4] = value36;
                float[] array13 = this.F;
                U5.e item13 = this.H;
                int value37 = item13.p();
                float value38 = (float) value37;
                array13[5] = value38;
                float[] array14 = this.F;
                array14[6] = 0.0f;
                U5.e item14 = this.H;
                int value39 = item14.p();
                float value40 = (float) value39;
                array14[7] = value40;
                float[] array15 = this.F;
                matrix.mapPoints(array15);
                android.graphics.Path path9 = this.G;
                path9.reset();
                android.graphics.Path path10 = this.G;
                float[] array16 = this.F;
                float value41 = array16[0];
                float value42 = array16[1];
                path10.moveTo(value41, value42);
                android.graphics.Path path11 = this.G;
                float[] array17 = this.F;
                float value43 = array17[2];
                float value44 = array17[3];
                path11.lineTo(value43, value44);
                android.graphics.Path path12 = this.G;
                float[] array18 = this.F;
                float value45 = array18[4];
                float value46 = array18[5];
                path12.lineTo(value45, value46);
                android.graphics.Path path13 = this.G;
                float[] array19 = this.F;
                float value47 = array19[6];
                float value48 = array19[7];
                path13.lineTo(value47, value48);
                android.graphics.Path path14 = this.G;
                float[] array20 = this.F;
                float value49 = array20[0];
                float value50 = array20[1];
                path14.lineTo(value49, value50);
                android.graphics.Path path15 = this.G;
                path15.close();
                android.graphics.Path path16 = this.G;
                android.graphics.Paint paint4 = this.E;
                canvas.drawPath(path16, paint4);
                return;
            }
            float value51 = (float) value;
            float value52 = (value51 / 255.0f);
            float value53 = (float) value3;
            float value54 = (value53 / 255.0f);
            float value55 = (float) 100;
            float value56 = (value54 * value55);
            float value57 = (value56 / 100.0f);
            float value58 = (value52 * value57);
            float value59 = (value58 * 255.0f);
            int value60 = (int) value59;
            android.graphics.Paint paint5 = this.E;
            paint5.setAlpha(value60);
            P5.a item15 = this.I;
            if (item15 == null) {
                if (value60 <= 0) {
                    return;
                }
                float[] array21 = this.F;
                array21[0] = 0.0f;
                array21[1] = 0.0f;
                U5.e item16 = this.H;
                int value61 = item16.q();
                float value62 = (float) value61;
                array21[2] = value62;
                float[] array22 = this.F;
                array22[3] = 0.0f;
                U5.e item17 = this.H;
                int value63 = item17.q();
                float value64 = (float) value63;
                array22[4] = value64;
                float[] array23 = this.F;
                U5.e item18 = this.H;
                int value65 = item18.p();
                float value66 = (float) value65;
                array23[5] = value66;
                float[] array24 = this.F;
                array24[6] = 0.0f;
                U5.e item19 = this.H;
                int value67 = item19.p();
                float value68 = (float) value67;
                array24[7] = value68;
                float[] array25 = this.F;
                matrix.mapPoints(array25);
                android.graphics.Path path17 = this.G;
                path17.reset();
                android.graphics.Path path18 = this.G;
                float[] array26 = this.F;
                float value69 = array26[0];
                float value70 = array26[1];
                path18.moveTo(value69, value70);
                android.graphics.Path path19 = this.G;
                float[] array27 = this.F;
                float value71 = array27[2];
                float value72 = array27[3];
                path19.lineTo(value71, value72);
                android.graphics.Path path20 = this.G;
                float[] array28 = this.F;
                float value73 = array28[4];
                float value74 = array28[5];
                path20.lineTo(value73, value74);
                android.graphics.Path path21 = this.G;
                float[] array29 = this.F;
                float value75 = array29[6];
                float value76 = array29[7];
                path21.lineTo(value75, value76);
                android.graphics.Path path22 = this.G;
                float[] array30 = this.F;
                float value77 = array30[0];
                float value78 = array30[1];
                path22.lineTo(value77, value78);
                android.graphics.Path path23 = this.G;
                path23.close();
                android.graphics.Path path24 = this.G;
                android.graphics.Paint paint6 = this.E;
                canvas.drawPath(path24, paint6);
                return;
            }
            android.graphics.Paint paint7 = this.E;
            Object object3 = item15.h();
            android.graphics.ColorFilter colorFilter2 = (android.graphics.ColorFilter) object3;
            paint7.setColorFilter(colorFilter2);
            if (value60 <= 0) {
                return;
            }
            float[] array31 = this.F;
            array31[0] = 0.0f;
            array31[1] = 0.0f;
            U5.e item20 = this.H;
            int value79 = item20.q();
            float value80 = (float) value79;
            array31[2] = value80;
            float[] array32 = this.F;
            array32[3] = 0.0f;
            U5.e item21 = this.H;
            int value81 = item21.q();
            float value82 = (float) value81;
            array32[4] = value82;
            float[] array33 = this.F;
            U5.e item22 = this.H;
            int value83 = item22.p();
            float value84 = (float) value83;
            array33[5] = value84;
            float[] array34 = this.F;
            array34[6] = 0.0f;
            U5.e item23 = this.H;
            int value85 = item23.p();
            float value86 = (float) value85;
            array34[7] = value86;
            float[] array35 = this.F;
            matrix.mapPoints(array35);
            android.graphics.Path path25 = this.G;
            path25.reset();
            android.graphics.Path path26 = this.G;
            float[] array36 = this.F;
            float value87 = array36[0];
            float value88 = array36[1];
            path26.moveTo(value87, value88);
            android.graphics.Path path27 = this.G;
            float[] array37 = this.F;
            float value89 = array37[2];
            float value90 = array37[3];
            path27.lineTo(value89, value90);
            android.graphics.Path path28 = this.G;
            float[] array38 = this.F;
            float value91 = array38[4];
            float value92 = array38[5];
            path28.lineTo(value91, value92);
            android.graphics.Path path29 = this.G;
            float[] array39 = this.F;
            float value93 = array39[6];
            float value94 = array39[7];
            path29.lineTo(value93, value94);
            android.graphics.Path path30 = this.G;
            float[] array40 = this.F;
            float value95 = array40[0];
            float value96 = array40[1];
            path30.lineTo(value95, value96);
            android.graphics.Path path31 = this.G;
            path31.close();
            android.graphics.Path path32 = this.G;
            android.graphics.Paint paint8 = this.E;
            canvas.drawPath(path32, paint8);
            return;
        }
    }
}
