package com.google.android.material.color.utilities;

/** DislikeAnalyzer.java */
public final class DislikeAnalyzer {
    private DislikeAnalyzer() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public static com.google.android.material.color.utilities.Hct fixIfDisliked(com.google.android.material.color.utilities.Hct hct) {
        boolean flag = com.google.android.material.color.utilities.DislikeAnalyzer.isDisliked(hct);
        if (!flag) {
            return hct;
        }
        double value = hct.getHue();
        double value2 = hct.getChroma();
        return com.google.android.material.color.utilities.Hct.from(value, value2, 70.0d);
    }

    public static boolean isDisliked(com.google.android.material.color.utilities.Hct hct) {
        double value = hct.getHue();
        long value2 = Math.round(value);
        double value3 = (double) value2;
        int value4 = (value3 == 90.0d ? 0 : value3 > 90.0d ? 1 : -1);
        if (value4 < 0) {
            double value5 = hct.getChroma();
            long value6 = Math.round(value5);
            double value7 = (double) value6;
            int value8 = (value7 == 16.0d ? 0 : value7 > 16.0d ? 1 : -1);
            if (value8 <= 0) {
                double value9 = hct.getTone();
                long value10 = Math.round(value9);
                double value11 = (double) value10;
                int value12 = (value11 == 70.0d ? 0 : value11 < 70.0d ? -1 : 1);
                if (value12 >= 0) {
                    if (0 == 0) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    return true;
                }
                if (0 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                return true;
            }
            double value13 = hct.getTone();
            long value14 = Math.round(value13);
            double value15 = (double) value14;
            int value16 = (value15 == 70.0d ? 0 : value15 < 70.0d ? -1 : 1);
            if (value16 >= 0) {
                if (0 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                return true;
            }
            if (0 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            return true;
        }
        double value17 = hct.getHue();
        long value18 = Math.round(value17);
        double value19 = (double) value18;
        int value20 = (value19 == 111.0d ? 0 : value19 < 111.0d ? -1 : 1);
        if (value20 > 0) {
            double value21 = hct.getChroma();
            long value22 = Math.round(value21);
            double value23 = (double) value22;
            int value24 = (value23 == 16.0d ? 0 : value23 > 16.0d ? 1 : -1);
            if (value24 <= 0) {
                double value25 = hct.getTone();
                long value26 = Math.round(value25);
                double value27 = (double) value26;
                int value28 = (value27 == 70.0d ? 0 : value27 < 70.0d ? -1 : 1);
                if (value28 >= 0) {
                    if (0 == 0) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    return true;
                }
                if (0 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                return true;
            }
            double value29 = hct.getTone();
            long value30 = Math.round(value29);
            double value31 = (double) value30;
            int value32 = (value31 == 70.0d ? 0 : value31 < 70.0d ? -1 : 1);
            if (value32 >= 0) {
                if (0 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                return true;
            }
            if (0 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            return true;
        }
        double value33 = hct.getChroma();
        long value34 = Math.round(value33);
        double value35 = (double) value34;
        int value36 = (value35 == 16.0d ? 0 : value35 > 16.0d ? 1 : -1);
        if (value36 <= 0) {
            double value37 = hct.getTone();
            long value38 = Math.round(value37);
            double value39 = (double) value38;
            int value40 = (value39 == 70.0d ? 0 : value39 < 70.0d ? -1 : 1);
            if (value40 >= 0) {
                if (1 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                return true;
            }
            if (1 == 0) {
                return false;
            }
            if (0 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            return true;
        }
        double value41 = hct.getTone();
        long value42 = Math.round(value41);
        double value43 = (double) value42;
        int value44 = (value43 == 70.0d ? 0 : value43 < 70.0d ? -1 : 1);
        if (value44 >= 0) {
            if (1 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            if (0 == 0) {
                return false;
            }
            return true;
        }
        if (1 == 0) {
            return false;
        }
        if (1 == 0) {
            return false;
        }
        if (1 == 0) {
            return false;
        }
        return true;
    }
}
