package androidx.core.view.inputmethod;

/** EditorInfoCompat.java */
public final class EditorInfoCompat {
    private static final String CONTENT_MIME_TYPES_INTEROP_KEY = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    private static final String CONTENT_MIME_TYPES_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    private static final String CONTENT_SELECTION_END_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END";
    private static final String CONTENT_SELECTION_HEAD_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD";
    private static final String CONTENT_SURROUNDING_TEXT_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT";
    private static final String[] EMPTY_STRING_ARRAY;
    public static final int IME_FLAG_FORCE_ASCII = -2147483648;
    public static final int IME_FLAG_NO_PERSONALIZED_LEARNING = 0x1000000;
    static final int MAX_INITIAL_SELECTION_LENGTH = 1024;
    static final int MEMORY_EFFICIENT_TEXT_LENGTH = 2048;
    private static final String STYLUS_HANDWRITING_ENABLED_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED";

    static {
        String[] array = new String[0];
        EMPTY_STRING_ARRAY = array;
    }

    public EditorInfoCompat() {}

    public static String[] getContentMimeTypes(android.view.inputmethod.EditorInfo editorInfo) {
        String[] array = editorInfo.contentMimeTypes;
        if (array == null) {
            return androidx.core.view.inputmethod.EditorInfoCompat.EMPTY_STRING_ARRAY;
        }
        return array;
    }

    public static CharSequence getInitialSelectedText(android.view.inputmethod.EditorInfo editorInfo, int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 30) {
            android.os.Bundle bundle = editorInfo.extras;
            if (bundle != null) {
                int value3 = editorInfo.initialSelStart;
                int value4 = editorInfo.initialSelEnd;
                int value5 = Math.min(value3, value4);
                int value6 = editorInfo.initialSelStart;
                int value7 = editorInfo.initialSelEnd;
                int value8 = Math.max(value6, value7);
                android.os.Bundle bundle2 = editorInfo.extras;
                int value9 = ((android.os.BaseBundle) bundle2).getInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD");
                android.os.Bundle bundle3 = editorInfo.extras;
                int value10 = ((android.os.BaseBundle) bundle3).getInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END");
                int value11 = (value8 - value5);
                int value12 = editorInfo.initialSelStart;
                if (value12 < 0) {
                    return null;
                }
                int value13 = editorInfo.initialSelEnd;
                if (value13 < 0) {
                    return null;
                }
                int value14 = (value10 - value9);
                if (value14 == value11) {
                    android.os.Bundle bundle4 = editorInfo.extras;
                    CharSequence charSequence = bundle4.getCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT");
                    if (charSequence != null) {
                        int value15 = (value & 1);
                        if (value15 == 0) {
                            String text = android.text.TextUtils.substring(charSequence, value9, value10);
                            return text;
                        }
                        CharSequence charSequence2 = charSequence.subSequence(value9, value10);
                        return charSequence2;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return androidx.core.view.inputmethod.EditorInfoCompat$Api30Impl.getInitialSelectedText(editorInfo, value);
    }

    public static CharSequence getInitialTextAfterCursor(android.view.inputmethod.EditorInfo editorInfo, int value, int value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 30) {
            android.os.Bundle bundle = editorInfo.extras;
            if (bundle != null) {
                CharSequence charSequence = bundle.getCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT");
                if (charSequence != null) {
                    android.os.Bundle bundle2 = editorInfo.extras;
                    int value4 = ((android.os.BaseBundle) bundle2).getInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END");
                    int value5 = charSequence.length();
                    int value6 = (value5 - value4);
                    int value7 = Math.min(value, value6);
                    int value8 = (value2 & 1);
                    if (value8 == 0) {
                        int value9 = (value7 + value4);
                        String text = android.text.TextUtils.substring(charSequence, value4, value9);
                        return text;
                    }
                    int value10 = (value7 + value4);
                    CharSequence charSequence2 = charSequence.subSequence(value4, value10);
                    return charSequence2;
                }
                return null;
            }
            return null;
        }
        return androidx.core.view.inputmethod.EditorInfoCompat$Api30Impl.getInitialTextAfterCursor(editorInfo, value, value2);
    }

    public static CharSequence getInitialTextBeforeCursor(android.view.inputmethod.EditorInfo editorInfo, int value, int value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 30) {
            android.os.Bundle bundle = editorInfo.extras;
            if (bundle != null) {
                CharSequence charSequence = bundle.getCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT");
                if (charSequence != null) {
                    android.os.Bundle bundle2 = editorInfo.extras;
                    int value4 = ((android.os.BaseBundle) bundle2).getInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD");
                    int value5 = Math.min(value, value4);
                    int value6 = (value2 & 1);
                    if (value6 == 0) {
                        int value7 = (value4 - value5);
                        String text = android.text.TextUtils.substring(charSequence, value7, value4);
                        return text;
                    }
                    int value8 = (value4 - value5);
                    CharSequence charSequence2 = charSequence.subSequence(value8, value4);
                    return charSequence2;
                }
                return null;
            }
            return null;
        }
        return androidx.core.view.inputmethod.EditorInfoCompat$Api30Impl.getInitialTextBeforeCursor(editorInfo, value, value2);
    }

    public static int getProtocol(android.view.inputmethod.EditorInfo editorInfo) {
        return 1;
    }

    private static boolean isCutOnSurrogate(CharSequence charSequence, int value, int value2) {
        if (value2 == 0) {
            char value3 = charSequence.charAt(value);
            return Character.isLowSurrogate(value3);
        }
        if (value2 == 1) {
            char value4 = charSequence.charAt(value);
            return Character.isHighSurrogate(value4);
        }
        return false;
    }

    private static boolean isPasswordInputType(int value) {
        int value2 = (value & 4095);
        if (value2 == 129) {
            return true;
        }
        if (value2 == 225) {
            return true;
        }
        if (value2 != 18) {
            return false;
        }
        return true;
    }

    public static boolean isStylusHandwritingEnabled(android.view.inputmethod.EditorInfo editorInfo) {
        android.os.Bundle bundle = editorInfo.extras;
        if (bundle != null) {
            return ((android.os.BaseBundle) bundle).getBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED");
        }
        return false;
    }

    public static void setContentMimeTypes(android.view.inputmethod.EditorInfo editorInfo, String[] array) {
        editorInfo.contentMimeTypes = array;
    }

    public static void setInitialSurroundingSubText(android.view.inputmethod.EditorInfo editorInfo, CharSequence charSequence, int value) {
        androidx.core.util.Preconditions.checkNotNull((Object) charSequence);
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 30) {
            int value3 = editorInfo.initialSelStart;
            int value4 = editorInfo.initialSelEnd;
            if (value3 <= value4) {
                int value5 = (value3 - value);
                if (value3 <= value4) {
                    int value6 = (value4 - value);
                    int value7 = charSequence.length();
                    if (value < 0) {
                        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                        return;
                    }
                    if (value5 < 0) {
                        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                        return;
                    }
                    if (value6 <= value7) {
                        int value8 = editorInfo.inputType;
                        boolean flag = androidx.core.view.inputmethod.EditorInfoCompat.isPasswordInputType(value8);
                        if (!flag) {
                            if (value7 > 2048) {
                                androidx.core.view.inputmethod.EditorInfoCompat.trimLongSurroundingText(editorInfo, charSequence, value5, value6);
                                return;
                            }
                            androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence, value5, value6);
                            return;
                        }
                        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                        return;
                    }
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                int value9 = (value3 - value);
                int value10 = charSequence.length();
                if (value < 0) {
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                if (value5 < 0) {
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                if (value9 <= value10) {
                    int value11 = editorInfo.inputType;
                    boolean flag2 = androidx.core.view.inputmethod.EditorInfoCompat.isPasswordInputType(value11);
                    if (!flag2) {
                        if (value10 > 2048) {
                            androidx.core.view.inputmethod.EditorInfoCompat.trimLongSurroundingText(editorInfo, charSequence, value5, value9);
                            return;
                        }
                        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence, value5, value9);
                        return;
                    }
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                return;
            }
            int value12 = (value4 - value);
            if (value3 <= value4) {
                int value13 = (value4 - value);
                int value14 = charSequence.length();
                if (value < 0) {
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                if (value12 < 0) {
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                if (value13 <= value14) {
                    int value15 = editorInfo.inputType;
                    boolean flag3 = androidx.core.view.inputmethod.EditorInfoCompat.isPasswordInputType(value15);
                    if (!flag3) {
                        if (value14 > 2048) {
                            androidx.core.view.inputmethod.EditorInfoCompat.trimLongSurroundingText(editorInfo, charSequence, value12, value13);
                            return;
                        }
                        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence, value12, value13);
                        return;
                    }
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                    return;
                }
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                return;
            }
            int value16 = (value3 - value);
            int value17 = charSequence.length();
            if (value < 0) {
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                return;
            }
            if (value12 < 0) {
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                return;
            }
            if (value16 <= value17) {
                int value18 = editorInfo.inputType;
                boolean flag4 = androidx.core.view.inputmethod.EditorInfoCompat.isPasswordInputType(value18);
                if (!flag4) {
                    if (value17 > 2048) {
                        androidx.core.view.inputmethod.EditorInfoCompat.trimLongSurroundingText(editorInfo, charSequence, value12, value16);
                        return;
                    }
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence, value12, value16);
                    return;
                }
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
                return;
            }
            androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, (CharSequence) null, 0, 0);
            return;
        }
        androidx.core.view.inputmethod.EditorInfoCompat$Api30Impl.setInitialSurroundingSubText(editorInfo, charSequence, value);
    }

    public static void setInitialSurroundingText(android.view.inputmethod.EditorInfo editorInfo, CharSequence charSequence) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            androidx.core.view.inputmethod.EditorInfoCompat.setInitialSurroundingSubText(editorInfo, charSequence, 0);
            return;
        }
        androidx.core.view.inputmethod.EditorInfoCompat$Api30Impl.setInitialSurroundingSubText(editorInfo, charSequence, 0);
    }

    public static void setStylusHandwritingEnabled(android.view.inputmethod.EditorInfo editorInfo, boolean flag) {
        android.os.Bundle bundle = editorInfo.extras;
        if (bundle != null) {
            android.os.Bundle bundle2 = editorInfo.extras;
            ((android.os.BaseBundle) bundle2).putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", flag);
            return;
        }
        android.os.Bundle bundle3 = new android.os.Bundle();
        editorInfo.extras = bundle3;
        android.os.Bundle bundle4 = editorInfo.extras;
        ((android.os.BaseBundle) bundle4).putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", flag);
    }

    private static void setSurroundingText(android.view.inputmethod.EditorInfo editorInfo, CharSequence charSequence, int value, int value2) {
        android.os.Bundle bundle = editorInfo.extras;
        if (bundle != null) {
            if (charSequence == null) {
                android.os.Bundle bundle2 = editorInfo.extras;
                bundle2.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", (CharSequence) null);
                android.os.Bundle bundle3 = editorInfo.extras;
                ((android.os.BaseBundle) bundle3).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", value);
                android.os.Bundle bundle4 = editorInfo.extras;
                ((android.os.BaseBundle) bundle4).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", value2);
                return;
            }
            android.text.SpannableStringBuilder spannableStringBuilder = new android.text.SpannableStringBuilder(charSequence);
            android.os.Bundle bundle5 = editorInfo.extras;
            bundle5.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", (CharSequence) spannableStringBuilder);
            android.os.Bundle bundle6 = editorInfo.extras;
            ((android.os.BaseBundle) bundle6).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", value);
            android.os.Bundle bundle7 = editorInfo.extras;
            ((android.os.BaseBundle) bundle7).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", value2);
            return;
        }
        android.os.Bundle bundle8 = new android.os.Bundle();
        editorInfo.extras = bundle8;
        if (charSequence == null) {
            android.os.Bundle bundle9 = editorInfo.extras;
            bundle9.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", (CharSequence) null);
            android.os.Bundle bundle10 = editorInfo.extras;
            ((android.os.BaseBundle) bundle10).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", value);
            android.os.Bundle bundle11 = editorInfo.extras;
            ((android.os.BaseBundle) bundle11).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", value2);
            return;
        }
        android.text.SpannableStringBuilder spannableStringBuilder2 = new android.text.SpannableStringBuilder(charSequence);
        android.os.Bundle bundle12 = editorInfo.extras;
        bundle12.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", (CharSequence) spannableStringBuilder2);
        android.os.Bundle bundle13 = editorInfo.extras;
        ((android.os.BaseBundle) bundle13).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", value);
        android.os.Bundle bundle14 = editorInfo.extras;
        ((android.os.BaseBundle) bundle14).putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", value2);
    }

    private static void trimLongSurroundingText(android.view.inputmethod.EditorInfo editorInfo, CharSequence charSequence, int value, int value2) {
        int value3 = (value2 - value);
        if (value3 <= 1024) {
            int value4 = charSequence.length();
            int value5 = (value4 - value2);
            int value6 = (2048 - value3);
            double value7 = (double) value6;
            double value8 = (value7 * 0.8d);
            int value9 = (int) value8;
            int value10 = Math.min(value, value9);
            int value11 = (value6 - value10);
            int value12 = Math.min(value5, value11);
            int value13 = (value6 - value12);
            int value14 = Math.min(value, value13);
            int value15 = (value - value14);
            boolean flag = androidx.core.view.inputmethod.EditorInfoCompat.isCutOnSurrogate(charSequence, value15, 0);
            if (!flag) {
                int value16 = (value2 + value12);
                int value17 = (value16 - 1);
                boolean flag2 = androidx.core.view.inputmethod.EditorInfoCompat.isCutOnSurrogate(charSequence, value17, 1);
                if (!flag2) {
                    int value18 = (value14 + value3);
                    int value19 = (value18 + value12);
                    if (value3 == value3) {
                        int value20 = (value19 + value15);
                        CharSequence charSequence2 = charSequence.subSequence(value15, value20);
                        int value21 = (value3 + value14);
                        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence2, value14, value21);
                        return;
                    }
                    int value22 = (value15 + value14);
                    CharSequence charSequence3 = charSequence.subSequence(value15, value22);
                    int value23 = (value12 + value2);
                    CharSequence charSequence4 = charSequence.subSequence(value2, value23);
                    CharSequence[] array = new CharSequence[2];
                    array[0] = charSequence3;
                    array[1] = charSequence4;
                    CharSequence charSequence5 = android.text.TextUtils.concat(array);
                    int value24 = (value3 + value14);
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence5, value14, value24);
                    return;
                }
                int value25 = (value12 - 1);
                int value26 = (value14 + value3);
                int value27 = (value26 + value25);
                if (value3 == value3) {
                    int value28 = (value27 + value15);
                    CharSequence charSequence6 = charSequence.subSequence(value15, value28);
                    int value29 = (value3 + value14);
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence6, value14, value29);
                    return;
                }
                int value30 = (value15 + value14);
                CharSequence charSequence7 = charSequence.subSequence(value15, value30);
                int value31 = (value25 + value2);
                CharSequence charSequence8 = charSequence.subSequence(value2, value31);
                CharSequence[] array2 = new CharSequence[2];
                array2[0] = charSequence7;
                array2[1] = charSequence8;
                CharSequence charSequence9 = android.text.TextUtils.concat(array2);
                int value32 = (value3 + value14);
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence9, value14, value32);
                return;
            }
            int value33 = (value15 + 1);
            int value34 = (value14 - 1);
            int value35 = (value2 + value12);
            int value36 = (value35 - 1);
            boolean flag3 = androidx.core.view.inputmethod.EditorInfoCompat.isCutOnSurrogate(charSequence, value36, 1);
            if (!flag3) {
                int value37 = (value34 + value3);
                int value38 = (value37 + value12);
                if (value3 == value3) {
                    int value39 = (value38 + value33);
                    CharSequence charSequence10 = charSequence.subSequence(value33, value39);
                    int value40 = (value3 + value34);
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence10, value34, value40);
                    return;
                }
                int value41 = (value33 + value34);
                CharSequence charSequence11 = charSequence.subSequence(value33, value41);
                int value42 = (value12 + value2);
                CharSequence charSequence12 = charSequence.subSequence(value2, value42);
                CharSequence[] array3 = new CharSequence[2];
                array3[0] = charSequence11;
                array3[1] = charSequence12;
                CharSequence charSequence13 = android.text.TextUtils.concat(array3);
                int value43 = (value3 + value34);
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence13, value34, value43);
                return;
            }
            int value44 = (value12 - 1);
            int value45 = (value34 + value3);
            int value46 = (value45 + value44);
            if (value3 == value3) {
                int value47 = (value46 + value33);
                CharSequence charSequence14 = charSequence.subSequence(value33, value47);
                int value48 = (value3 + value34);
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence14, value34, value48);
                return;
            }
            int value49 = (value33 + value34);
            CharSequence charSequence15 = charSequence.subSequence(value33, value49);
            int value50 = (value44 + value2);
            CharSequence charSequence16 = charSequence.subSequence(value2, value50);
            CharSequence[] array4 = new CharSequence[2];
            array4[0] = charSequence15;
            array4[1] = charSequence16;
            CharSequence charSequence17 = android.text.TextUtils.concat(array4);
            int value51 = (value3 + value34);
            androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence17, value34, value51);
            return;
        }
        int value52 = charSequence.length();
        int value53 = (value52 - value2);
        int value54 = (2048 - 0);
        double value55 = (double) value54;
        double value56 = (value55 * 0.8d);
        int value57 = (int) value56;
        int value58 = Math.min(value, value57);
        int value59 = (value54 - value58);
        int value60 = Math.min(value53, value59);
        int value61 = (value54 - value60);
        int value62 = Math.min(value, value61);
        int value63 = (value - value62);
        boolean flag4 = androidx.core.view.inputmethod.EditorInfoCompat.isCutOnSurrogate(charSequence, value63, 0);
        if (!flag4) {
            int value64 = (value2 + value60);
            int value65 = (value64 - 1);
            boolean flag5 = androidx.core.view.inputmethod.EditorInfoCompat.isCutOnSurrogate(charSequence, value65, 1);
            if (!flag5) {
                int value66 = (value62 + 0);
                int value67 = (value66 + value60);
                if (0 == value3) {
                    int value68 = (value67 + value63);
                    CharSequence charSequence18 = charSequence.subSequence(value63, value68);
                    int value69 = (0 + value62);
                    androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence18, value62, value69);
                    return;
                }
                int value70 = (value63 + value62);
                CharSequence charSequence19 = charSequence.subSequence(value63, value70);
                int value71 = (value60 + value2);
                CharSequence charSequence20 = charSequence.subSequence(value2, value71);
                CharSequence[] array5 = new CharSequence[2];
                array5[0] = charSequence19;
                array5[1] = charSequence20;
                CharSequence charSequence21 = android.text.TextUtils.concat(array5);
                int value72 = (0 + value62);
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence21, value62, value72);
                return;
            }
            int value73 = (value60 - 1);
            int value74 = (value62 + 0);
            int value75 = (value74 + value73);
            if (0 == value3) {
                int value76 = (value75 + value63);
                CharSequence charSequence22 = charSequence.subSequence(value63, value76);
                int value77 = (0 + value62);
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence22, value62, value77);
                return;
            }
            int value78 = (value63 + value62);
            CharSequence charSequence23 = charSequence.subSequence(value63, value78);
            int value79 = (value73 + value2);
            CharSequence charSequence24 = charSequence.subSequence(value2, value79);
            CharSequence[] array6 = new CharSequence[2];
            array6[0] = charSequence23;
            array6[1] = charSequence24;
            CharSequence charSequence25 = android.text.TextUtils.concat(array6);
            int value80 = (0 + value62);
            androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence25, value62, value80);
            return;
        }
        int value81 = (value63 + 1);
        int value82 = (value62 - 1);
        int value83 = (value2 + value60);
        int value84 = (value83 - 1);
        boolean flag6 = androidx.core.view.inputmethod.EditorInfoCompat.isCutOnSurrogate(charSequence, value84, 1);
        if (!flag6) {
            int value85 = (value82 + 0);
            int value86 = (value85 + value60);
            if (0 == value3) {
                int value87 = (value86 + value81);
                CharSequence charSequence26 = charSequence.subSequence(value81, value87);
                int value88 = (0 + value82);
                androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence26, value82, value88);
                return;
            }
            int value89 = (value81 + value82);
            CharSequence charSequence27 = charSequence.subSequence(value81, value89);
            int value90 = (value60 + value2);
            CharSequence charSequence28 = charSequence.subSequence(value2, value90);
            CharSequence[] array7 = new CharSequence[2];
            array7[0] = charSequence27;
            array7[1] = charSequence28;
            CharSequence charSequence29 = android.text.TextUtils.concat(array7);
            int value91 = (0 + value82);
            androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence29, value82, value91);
            return;
        }
        int value92 = (value60 - 1);
        int value93 = (value82 + 0);
        int value94 = (value93 + value92);
        if (0 == value3) {
            int value95 = (value94 + value81);
            CharSequence charSequence30 = charSequence.subSequence(value81, value95);
            int value96 = (0 + value82);
            androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence30, value82, value96);
            return;
        }
        int value97 = (value81 + value82);
        CharSequence charSequence31 = charSequence.subSequence(value81, value97);
        int value98 = (value92 + value2);
        CharSequence charSequence32 = charSequence.subSequence(value2, value98);
        CharSequence[] array8 = new CharSequence[2];
        array8[0] = charSequence31;
        array8[1] = charSequence32;
        CharSequence charSequence33 = android.text.TextUtils.concat(array8);
        int value99 = (0 + value82);
        androidx.core.view.inputmethod.EditorInfoCompat.setSurroundingText(editorInfo, charSequence33, value82, value99);
    }
}
