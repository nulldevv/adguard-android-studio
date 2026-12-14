package androidx.appcompat.app;

/** TwilightCalculator.java */
class TwilightCalculator {
    private static final float ALTIDUTE_CORRECTION_CIVIL_TWILIGHT = -0.10471976f;
    private static final float C1 = 0.0334196f;
    private static final float C2 = 3.49066E-4f;
    private static final float C3 = 5.236E-6f;
    public static final int DAY = 0;
    private static final float DEGREES_TO_RADIANS = 0.017453292f;
    private static final float J0 = 9.0E-4f;
    public static final int NIGHT = 1;
    private static final float OBLIQUITY = 0.4092797f;
    private static final long UTC_2000 = 946728000000L;
    private static androidx.appcompat.app.TwilightCalculator sInstance;
    public int state;
    public long sunrise;
    public long sunset;

    public TwilightCalculator() {}

    public static androidx.appcompat.app.TwilightCalculator getInstance() {
        androidx.appcompat.app.TwilightCalculator twilightCalculator = androidx.appcompat.app.TwilightCalculator.sInstance;
        if (twilightCalculator != null) {
            return androidx.appcompat.app.TwilightCalculator.sInstance;
        }
        androidx.appcompat.app.TwilightCalculator twilightCalculator2 = new androidx.appcompat.app.TwilightCalculator();
        androidx.appcompat.app.TwilightCalculator.sInstance = twilightCalculator2;
        return androidx.appcompat.app.TwilightCalculator.sInstance;
    }

    public void calculateTwilight(long value, double value2, double value3) {
        long value4 = (value - 946728000000L);
        float value5 = (float) value4;
        float value6 = (value5 / 86400000.0f);
        float value7 = (0.017201969400048256f * value6);
        float value8 = (value7 + 6.240059852600098f);
        double value9 = (double) value8;
        double value10 = Math.sin(value9);
        double value11 = (value10 * 0.03341960161924362d);
        double value12 = (value11 + value9);
        float value13 = (2.0f * value8);
        double value14 = (double) value13;
        double value15 = Math.sin(value14);
        double value16 = (value15 * 0.00034906598739326d);
        double value17 = (value12 + value16);
        float value18 = (value8 * 3.0f);
        double value19 = (double) value18;
        double value20 = Math.sin(value19);
        double value21 = (value20 * 5.236000106378924e-06d);
        double value22 = (value17 + value21);
        double value23 = (value22 + 1.796593063d);
        double value24 = (value23 + 3.141592653589793d);
        double value25 = -value3;
        double value26 = (value25 / 360.0d);
        float value27 = (value6 - 0.0008999999845400453f);
        double value28 = (double) value27;
        double value29 = (value28 - value26);
        long value30 = Math.round(value29);
        float value31 = (float) value30;
        float value32 = (value31 + 0.0008999999845400453f);
        double value33 = (double) value32;
        double value34 = (value33 + value26);
        double value35 = Math.sin(value9);
        double value36 = (value35 * 0.0053d);
        double value37 = (value34 + value36);
        double value38 = (2.0d * value24);
        double value39 = Math.sin(value38);
        double value40 = (value39 * -0.0069d);
        double value41 = (value37 + value40);
        double value42 = Math.sin(value24);
        double value43 = Math.sin(0.4092797040939331d);
        double value44 = (value42 * value43);
        double value45 = Math.asin(value44);
        double value46 = (0.01745329238474369d * value2);
        double value47 = Math.sin(-0.10471975803375244d);
        double value48 = Math.sin(value46);
        double value49 = Math.sin(value45);
        double value50 = (value48 * value49);
        double value51 = (value47 - value50);
        double value52 = Math.cos(value46);
        double value53 = Math.cos(value45);
        double value54 = (value52 * value53);
        double value55 = (value51 / value54);
        int value56 = (value55 == 1.0d ? 0 : value55 > 1.0d ? 1 : -1);
        if (value56 < 0) {
            int value57 = (value55 == -1.0d ? 0 : value55 < -1.0d ? -1 : 1);
            if (value57 > 0) {
                double value58 = Math.acos(value55);
                double value59 = (value58 / 6.283185307179586d);
                float value60 = (float) value59;
                double value61 = (double) value60;
                double value62 = (value41 + value61);
                double value63 = (value62 * 86400000.0d);
                long value64 = Math.round(value63);
                long value65 = (value64 + 946728000000L);
                this.sunset = value65;
                double value66 = (value41 - value61);
                double value67 = (value66 * 86400000.0d);
                long value68 = Math.round(value67);
                long value69 = (value68 + 946728000000L);
                this.sunrise = value69;
                int value70 = Long.compare(value69, value);
                if (value70 >= 0) {
                    this.state = 1;
                    return;
                }
                long value71 = this.sunset;
                int value72 = Long.compare(value71, value);
                if (value72 <= 0) {
                    this.state = 1;
                    return;
                }
                this.state = 0;
                return;
            }
            this.state = 0;
            this.sunset = -1L;
            this.sunrise = -1L;
            return;
        }
        this.state = 1;
        this.sunset = -1L;
        this.sunrise = -1L;
    }
}
