package m5;

/** Bezier.kt */
public final class b {
    private b() {}

    public static final m5.e a(m5.e startPoint, float value, float value2) {
        kotlin.jvm.internal.p.g((Object) startPoint, "startPoint");
        Number number = ((m5.a) startPoint).a();
        float value3 = number.floatValue();
        float value4 = (float) 2;
        float value5 = (value / value4);
        float value6 = z7.l.e(value2, value5);
        float value7 = (value3 + value6);
        Number number2 = ((m5.a) startPoint).b();
        float value8 = number2.floatValue();
        return new m5.e(value7, value8);
    }

    public static final m5.e b(boolean flag, m5.e startPoint, float value, float value2, Float item, float value3, float value4) {
        kotlin.jvm.internal.p.g((Object) startPoint, "startPoint");
        if (item == null) {
            float value5 = (value3 + value3);
            float value6 = (float) 2;
            float value7 = (value5 / value6);
            double value8 = (double) value7;
            double value9 = (double) 2;
            double value10 = Math.pow(value8, value9);
            float value11 = (float) value10;
            float value12 = (float) 1;
            float value13 = (value11 + value12);
            double value14 = (double) value13;
            double value15 = (double) -1;
            double value16 = Math.pow(value14, value15);
            float value17 = (float) value16;
            double value18 = (double) value17;
            double value19 = Math.sqrt(value18);
            float value20 = (float) value19;
            double value21 = (double) -2;
            double value22 = Math.pow(value8, value21);
            float value23 = (float) value22;
            float value24 = (value23 + value12);
            double value25 = (double) value24;
            double value26 = Math.pow(value25, value15);
            float value27 = (float) value26;
            double value28 = (double) value27;
            double value29 = Math.sqrt(value28);
            float value30 = (float) value29;
            Number number = ((m5.a) startPoint).a();
            float value31 = number.floatValue();
            float value32 = (value20 * value4);
            float value33 = z7.l.e(value32, value);
            float value34 = (value31 + value33);
            if (!flag) {
                Number number2 = ((m5.a) startPoint).b();
                float value35 = number2.floatValue();
                float value36 = (value4 * value30);
                float value37 = z7.l.e(value36, value2);
                float value38 = (value35 + value37);
                return new m5.e(value34, value38);
            }
            Number number3 = ((m5.a) startPoint).b();
            float value39 = number3.floatValue();
            float value40 = (value4 * value30);
            float value41 = Math.abs(value2);
            float value42 = z7.l.e(value40, value41);
            float value43 = (value39 - value42);
            return new m5.e(value34, value43);
        }
        float value44 = item.floatValue();
        float value45 = (value44 + value3);
        float value46 = (float) 2;
        float value47 = (value45 / value46);
        double value48 = (double) value47;
        double value49 = (double) 2;
        double value50 = Math.pow(value48, value49);
        float value51 = (float) value50;
        float value52 = (float) 1;
        float value53 = (value51 + value52);
        double value54 = (double) value53;
        double value55 = (double) -1;
        double value56 = Math.pow(value54, value55);
        float value57 = (float) value56;
        double value58 = (double) value57;
        double value59 = Math.sqrt(value58);
        float value60 = (float) value59;
        double value61 = (double) -2;
        double value62 = Math.pow(value48, value61);
        float value63 = (float) value62;
        float value64 = (value63 + value52);
        double value65 = (double) value64;
        double value66 = Math.pow(value65, value55);
        float value67 = (float) value66;
        double value68 = (double) value67;
        double value69 = Math.sqrt(value68);
        float value70 = (float) value69;
        Number number4 = ((m5.a) startPoint).a();
        float value71 = number4.floatValue();
        float value72 = (value60 * value4);
        float value73 = z7.l.e(value72, value);
        float value74 = (value71 + value73);
        if (!flag) {
            Number number5 = ((m5.a) startPoint).b();
            float value75 = number5.floatValue();
            float value76 = (value4 * value70);
            float value77 = z7.l.e(value76, value2);
            float value78 = (value75 + value77);
            return new m5.e(value74, value78);
        }
        Number number6 = ((m5.a) startPoint).b();
        float value79 = number6.floatValue();
        float value80 = (value4 * value70);
        float value81 = Math.abs(value2);
        float value82 = z7.l.e(value80, value81);
        float value83 = (value79 - value82);
        return new m5.e(value74, value83);
    }

    public static final float c(m5.e previousPoint, m5.e currentPoint) {
        kotlin.jvm.internal.p.g((Object) previousPoint, "previousPoint");
        kotlin.jvm.internal.p.g((Object) currentPoint, "currentPoint");
        Number number = ((m5.a) currentPoint).a();
        float value = number.floatValue();
        Number number2 = ((m5.a) previousPoint).a();
        float value2 = number2.floatValue();
        float value3 = (value - value2);
        double value4 = (double) value3;
        double value5 = (double) 2;
        double value6 = Math.pow(value4, value5);
        float value7 = (float) value6;
        Number number3 = ((m5.a) currentPoint).b();
        float value8 = number3.floatValue();
        Number number4 = ((m5.a) previousPoint).b();
        float value9 = number4.floatValue();
        float value10 = (value8 - value9);
        double value11 = (double) value10;
        double value12 = Math.pow(value11, value5);
        float value13 = (float) value12;
        float value14 = (value7 + value13);
        double value15 = (double) value14;
        double value16 = Math.sqrt(value15);
        float value17 = (float) value16;
        float value18 = (float) 2;
        return (value17 / value18);
    }

    public static final m5.e d(m5.e endPoint, float value, float value2) {
        kotlin.jvm.internal.p.g((Object) endPoint, "endPoint");
        Number number = ((m5.a) endPoint).a();
        float value3 = number.floatValue();
        float value4 = (float) 2;
        float value5 = (value / value4);
        float value6 = z7.l.e(value2, value5);
        float value7 = (value3 - value6);
        Number number2 = ((m5.a) endPoint).b();
        float value8 = number2.floatValue();
        return new m5.e(value7, value8);
    }

    public static final m5.e e(boolean flag, m5.e endPoint, float value, float value2, Float item, float value3, float value4) {
        kotlin.jvm.internal.p.g((Object) endPoint, "endPoint");
        if (item == null) {
            float value5 = (value3 + value3);
            float value6 = (float) 2;
            float value7 = (value5 / value6);
            double value8 = (double) value7;
            double value9 = (double) 2;
            double value10 = Math.pow(value8, value9);
            float value11 = (float) value10;
            float value12 = (float) 1;
            float value13 = (value11 + value12);
            double value14 = (double) value13;
            double value15 = (double) -1;
            double value16 = Math.pow(value14, value15);
            float value17 = (float) value16;
            double value18 = (double) value17;
            double value19 = Math.sqrt(value18);
            float value20 = (float) value19;
            double value21 = (double) -2;
            double value22 = Math.pow(value8, value21);
            float value23 = (float) value22;
            float value24 = (value23 + value12);
            double value25 = (double) value24;
            double value26 = Math.pow(value25, value15);
            float value27 = (float) value26;
            double value28 = (double) value27;
            double value29 = Math.sqrt(value28);
            float value30 = (float) value29;
            Number number = ((m5.a) endPoint).a();
            float value31 = number.floatValue();
            float value32 = (value20 * value4);
            float value33 = z7.l.e(value32, value);
            float value34 = (value31 - value33);
            if (!flag) {
                Number number2 = ((m5.a) endPoint).b();
                float value35 = number2.floatValue();
                float value36 = (value4 * value30);
                float value37 = Math.abs(value2);
                float value38 = z7.l.e(value36, value37);
                float value39 = (value35 - value38);
                return new m5.e(value34, value39);
            }
            Number number3 = ((m5.a) endPoint).b();
            float value40 = number3.floatValue();
            float value41 = (value4 * value30);
            float value42 = Math.abs(value2);
            float value43 = z7.l.e(value41, value42);
            float value44 = (value40 + value43);
            return new m5.e(value34, value44);
        }
        float value45 = item.floatValue();
        float value46 = (value45 + value3);
        float value47 = (float) 2;
        float value48 = (value46 / value47);
        double value49 = (double) value48;
        double value50 = (double) 2;
        double value51 = Math.pow(value49, value50);
        float value52 = (float) value51;
        float value53 = (float) 1;
        float value54 = (value52 + value53);
        double value55 = (double) value54;
        double value56 = (double) -1;
        double value57 = Math.pow(value55, value56);
        float value58 = (float) value57;
        double value59 = (double) value58;
        double value60 = Math.sqrt(value59);
        float value61 = (float) value60;
        double value62 = (double) -2;
        double value63 = Math.pow(value49, value62);
        float value64 = (float) value63;
        float value65 = (value64 + value53);
        double value66 = (double) value65;
        double value67 = Math.pow(value66, value56);
        float value68 = (float) value67;
        double value69 = (double) value68;
        double value70 = Math.sqrt(value69);
        float value71 = (float) value70;
        Number number4 = ((m5.a) endPoint).a();
        float value72 = number4.floatValue();
        float value73 = (value61 * value4);
        float value74 = z7.l.e(value73, value);
        float value75 = (value72 - value74);
        if (!flag) {
            Number number5 = ((m5.a) endPoint).b();
            float value76 = number5.floatValue();
            float value77 = (value4 * value71);
            float value78 = Math.abs(value2);
            float value79 = z7.l.e(value77, value78);
            float value80 = (value76 - value79);
            return new m5.e(value75, value80);
        }
        Number number6 = ((m5.a) endPoint).b();
        float value81 = number6.floatValue();
        float value82 = (value4 * value71);
        float value83 = Math.abs(value2);
        float value84 = z7.l.e(value82, value83);
        float value85 = (value81 + value84);
        return new m5.e(value75, value85);
    }
}
