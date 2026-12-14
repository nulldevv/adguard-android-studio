package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$Api26Impl {
    private AppCompatDelegateImpl$Api26Impl() {}

    public static void generateConfigDelta_colorMode(android.content.res.Configuration configuration, android.content.res.Configuration configuration2, android.content.res.Configuration configuration3) {
        int value = configuration.colorMode;
        int value2 = (value & 3);
        int value3 = configuration2.colorMode;
        int value4 = (value3 & 3);
        if (value2 == value4) {
            int value5 = configuration.colorMode;
            int value6 = (value5 & 12);
            int value7 = configuration2.colorMode;
            int value8 = (value7 & 12);
            if (value6 == value8) {
                return;
            }
            int value9 = configuration3.colorMode;
            int value10 = (value7 & 12);
            int value11 = (value9 | value10);
            configuration3.colorMode = value11;
            return;
        }
        int value12 = configuration3.colorMode;
        int value13 = (value3 & 3);
        int value14 = (value12 | value13);
        configuration3.colorMode = value14;
        int value15 = configuration.colorMode;
        int value16 = (value15 & 12);
        int value17 = configuration2.colorMode;
        int value18 = (value17 & 12);
        if (value16 == value18) {
            return;
        }
        int value19 = configuration3.colorMode;
        int value20 = (value17 & 12);
        int value21 = (value19 | value20);
        configuration3.colorMode = value21;
    }
}
