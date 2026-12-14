package com.google.android.material.transition.platform;

/** FadeModeEvaluators.java */
class FadeModeEvaluators {
    private static final com.google.android.material.transition.platform.FadeModeEvaluator CROSS;
    private static final com.google.android.material.transition.platform.FadeModeEvaluator IN;
    private static final com.google.android.material.transition.platform.FadeModeEvaluator OUT;
    private static final com.google.android.material.transition.platform.FadeModeEvaluator THROUGH;

    static {
        com.google.android.material.transition.platform.FadeModeEvaluators$1 item = new com.google.android.material.transition.platform.FadeModeEvaluators$1();
        IN = item;
        com.google.android.material.transition.platform.FadeModeEvaluators$2 item2 = new com.google.android.material.transition.platform.FadeModeEvaluators$2();
        OUT = item2;
        com.google.android.material.transition.platform.FadeModeEvaluators$3 item3 = new com.google.android.material.transition.platform.FadeModeEvaluators$3();
        CROSS = item3;
        com.google.android.material.transition.platform.FadeModeEvaluators$4 item4 = new com.google.android.material.transition.platform.FadeModeEvaluators$4();
        THROUGH = item4;
    }

    private FadeModeEvaluators() {}

    public static com.google.android.material.transition.platform.FadeModeEvaluator get(int value, boolean flag) {
        if (value == 0) {
            if (!flag) {
                return com.google.android.material.transition.platform.FadeModeEvaluators.OUT;
            }
            com.google.android.material.transition.platform.FadeModeEvaluator fadeModeEvaluator = com.google.android.material.transition.platform.FadeModeEvaluators.IN;
            return fadeModeEvaluator;
        }
        if (value == 1) {
            if (!flag) {
                return com.google.android.material.transition.platform.FadeModeEvaluators.IN;
            }
            com.google.android.material.transition.platform.FadeModeEvaluator fadeModeEvaluator2 = com.google.android.material.transition.platform.FadeModeEvaluators.OUT;
            return fadeModeEvaluator2;
        }
        if (value == 2) {
            return com.google.android.material.transition.platform.FadeModeEvaluators.CROSS;
        }
        if (value != 3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid fade mode: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return com.google.android.material.transition.platform.FadeModeEvaluators.THROUGH;
    }
}
