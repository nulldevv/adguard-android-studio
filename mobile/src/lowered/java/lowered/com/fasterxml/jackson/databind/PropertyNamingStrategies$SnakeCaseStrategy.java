package lowered.com.fasterxml.jackson.databind;

/** com.fasterxml.jackson.databind.PropertyNamingStrategies$SnakeCaseStrategy */
public final class PropertyNamingStrategies$SnakeCaseStrategy {
    public static final long serialVersionUID = 2L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.PropertyNamingStrategies$NamingBase) self).$init();
        return;
    }

    /** translate(Ljava/lang/String;)Ljava/lang/String; */
    public static Object translate(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = i0 * 2;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 3:
                    if (i3 >= i0) { block = 15; continue; }
                case 4:
                    i6 = ((api.java.lang.String) arg1).charAt(i3);
                    i7 = 95;
                    if (i3 > 0) { block = 6; continue; }
                case 5:
                    if (i6 == i7) { block = 14; continue; }
                case 6:
                    i8 = api.java.lang.Character.isUpperCase(i6);
                    i9 = 1;
                    if (i8 == 0) { block = 12; continue; }
                case 7:
                    if (i5 != 0) { block = 11; continue; }
                case 8:
                    if (i4 <= 0) { block = 11; continue; }
                case 9:
                    i5 = i4 + -1;
                    i5 = ((api.java.lang.StringBuilder) o1).charAt(i5);
                    if (i5 == i7) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o1).append$3(i7);
                    i4 = i4 + 1;
                case 11:
                    i6 = api.java.lang.Character.toLowerCase(i6);
                    i5 = i9;
                    block = 13; continue;
                case 12:
                    i5 = i2;
                case 13:
                    ((api.java.lang.StringBuilder) o1).append$3(i6);
                    i4 = i4 + i9;
                case 14:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 15:
                    if (i4 <= 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 17:
                    return arg1;
            }
        }
    }
}
