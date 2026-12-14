package Y5;

/** GammaEvaluator.java */
public class b {
    public b() {}

    public static float a(float value) {
        int value2 = (value == 0.040449999272823334f ? 0 : value < 0.040449999272823334f ? -1 : 1);
        if (value2 > 0) {
            float value3 = (value + 0.054999999701976776f);
            float value4 = (value3 / 1.0549999475479126f);
            double value5 = (double) value4;
            double value6 = Math.pow(value5, 2.4000000953674316d);
            return (float) value6;
        }
        float value7 = (value / 12.920000076293945f);
        return value7;
    }

    public static float b(float value) {
        int value2 = (value == 0.0031308000907301903f ? 0 : value < 0.0031308000907301903f ? -1 : 1);
        if (value2 > 0) {
            double value3 = (double) value;
            double value4 = Math.pow(value3, 0.4166666567325592d);
            double value5 = (value4 * 1.0549999475479126d);
            double value6 = (value5 - 0.054999999701976776d);
            return (float) value6;
        }
        float value7 = (value * 12.920000076293945f);
        return value7;
    }

    public static int c(float value, int value2, int value3) {
        if (value2 != value3) {
            int value4 = (value2 >> 24);
            int value5 = (value4 & 255);
            float value6 = (float) value5;
            float value7 = (value6 / 255.0f);
            int value8 = (value2 >> 16);
            int value9 = (value8 & 255);
            float value10 = (float) value9;
            float value11 = (value10 / 255.0f);
            int value12 = (value2 >> 8);
            int value13 = (value12 & 255);
            float value14 = (float) value13;
            float value15 = (value14 / 255.0f);
            int value16 = (value2 & 255);
            float value17 = (float) value16;
            float value18 = (value17 / 255.0f);
            int value19 = (value3 >> 24);
            int value20 = (value19 & 255);
            float value21 = (float) value20;
            float value22 = (value21 / 255.0f);
            int value23 = (value3 >> 16);
            int value24 = (value23 & 255);
            float value25 = (float) value24;
            float value26 = (value25 / 255.0f);
            int value27 = (value3 >> 8);
            int value28 = (value27 & 255);
            float value29 = (float) value28;
            float value30 = (value29 / 255.0f);
            int value31 = (value3 & 255);
            float value32 = (float) value31;
            float value33 = (value32 / 255.0f);
            float value34 = Y5.b.a(value11);
            float value35 = Y5.b.a(value15);
            float value36 = Y5.b.a(value18);
            float value37 = Y5.b.a(value26);
            float value38 = Y5.b.a(value30);
            float value39 = Y5.b.a(value33);
            float value40 = (value22 - value7);
            float value41 = (value40 * value);
            float value42 = (value7 + value41);
            float value43 = (value37 - value34);
            float value44 = (value43 * value);
            float value45 = (value34 + value44);
            float value46 = (value38 - value35);
            float value47 = (value46 * value);
            float value48 = (value35 + value47);
            float value49 = (value39 - value36);
            float value50 = (value * value49);
            float value51 = (value36 + value50);
            float value52 = (value42 * 255.0f);
            float value53 = Y5.b.b(value45);
            float value54 = (value53 * 255.0f);
            float value55 = Y5.b.b(value48);
            float value56 = (value55 * 255.0f);
            float value57 = Y5.b.b(value51);
            float value58 = (value57 * 255.0f);
            int value59 = Math.round(value52);
            int value60 = (value59 << 24);
            int value61 = Math.round(value54);
            int value62 = (value61 << 16);
            int value63 = (value62 | value60);
            int value64 = Math.round(value56);
            int value65 = (value64 << 8);
            int value66 = (value63 | value65);
            int value67 = Math.round(value58);
            return (value66 | value67);
        }
        return value2;
    }
}
