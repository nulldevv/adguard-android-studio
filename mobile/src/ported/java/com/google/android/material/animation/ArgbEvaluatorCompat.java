package com.google.android.material.animation;

/** ArgbEvaluatorCompat.java */
public class ArgbEvaluatorCompat implements android.animation.TypeEvaluator {
    private static final com.google.android.material.animation.ArgbEvaluatorCompat instance;

    static {
        com.google.android.material.animation.ArgbEvaluatorCompat argbEvaluatorCompat = new com.google.android.material.animation.ArgbEvaluatorCompat();
        instance = argbEvaluatorCompat;
    }

    public ArgbEvaluatorCompat() {}

    public static com.google.android.material.animation.ArgbEvaluatorCompat getInstance() {
        return com.google.android.material.animation.ArgbEvaluatorCompat.instance;
    }

    public Integer evaluate(float value, Integer integer, Integer integer2) {
        int value2 = integer.intValue();
        int value3 = (value2 >> 24);
        int value4 = (value3 & 255);
        float value5 = (float) value4;
        float value6 = (value5 / 255.0f);
        int value7 = (value2 >> 16);
        int value8 = (value7 & 255);
        float value9 = (float) value8;
        float value10 = (value9 / 255.0f);
        int value11 = (value2 >> 8);
        int value12 = (value11 & 255);
        float value13 = (float) value12;
        float value14 = (value13 / 255.0f);
        int value15 = (value2 & 255);
        float value16 = (float) value15;
        float value17 = (value16 / 255.0f);
        int value18 = integer2.intValue();
        int value19 = (value18 >> 24);
        int value20 = (value19 & 255);
        float value21 = (float) value20;
        float value22 = (value21 / 255.0f);
        int value23 = (value18 >> 16);
        int value24 = (value23 & 255);
        float value25 = (float) value24;
        float value26 = (value25 / 255.0f);
        int value27 = (value18 >> 8);
        int value28 = (value27 & 255);
        float value29 = (float) value28;
        float value30 = (value29 / 255.0f);
        int value31 = (value18 & 255);
        float value32 = (float) value31;
        float value33 = (value32 / 255.0f);
        double value34 = (double) value10;
        double value35 = Math.pow(value34, 2.2d);
        float value36 = (float) value35;
        double value37 = (double) value14;
        double value38 = Math.pow(value37, 2.2d);
        float value39 = (float) value38;
        double value40 = (double) value17;
        double value41 = Math.pow(value40, 2.2d);
        float value42 = (float) value41;
        double value43 = (double) value26;
        double value44 = Math.pow(value43, 2.2d);
        float value45 = (float) value44;
        double value46 = (double) value30;
        double value47 = Math.pow(value46, 2.2d);
        float value48 = (float) value47;
        double value49 = (double) value33;
        double value50 = Math.pow(value49, 2.2d);
        float value51 = (float) value50;
        float value52 = (value22 - value6);
        float value53 = (value52 * value);
        float value54 = (value6 + value53);
        float value55 = (value45 - value36);
        float value56 = (value55 * value);
        float value57 = (value36 + value56);
        float value58 = (value48 - value39);
        float value59 = (value58 * value);
        float value60 = (value39 + value59);
        float value61 = (value51 - value42);
        float value62 = (value * value61);
        float value63 = (value42 + value62);
        float value64 = (value54 * 255.0f);
        double value65 = (double) value57;
        double value66 = Math.pow(value65, 0.45454545454545453d);
        float value67 = (float) value66;
        float value68 = (value67 * 255.0f);
        double value69 = (double) value60;
        double value70 = Math.pow(value69, 0.45454545454545453d);
        float value71 = (float) value70;
        float value72 = (value71 * 255.0f);
        double value73 = (double) value63;
        double value74 = Math.pow(value73, 0.45454545454545453d);
        float value75 = (float) value74;
        float value76 = (value75 * 255.0f);
        int value77 = Math.round(value64);
        int value78 = (value77 << 24);
        int value79 = Math.round(value68);
        int value80 = (value79 << 16);
        int value81 = (value80 | value78);
        int value82 = Math.round(value72);
        int value83 = (value82 << 8);
        int value84 = (value81 | value83);
        int value85 = Math.round(value76);
        int value86 = (value84 | value85);
        return Integer.valueOf(value86);
    }

    public Object evaluate(float value, Object object, Object object2) {
        Integer integer = (Integer) object;
        Integer integer2 = (Integer) object2;
        Integer integer3 = this.evaluate(value, integer, integer2);
        return integer3;
    }
}
