package M6;

/** AnnotationConstructorCaller.kt */
public final class c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final M6.c$b$a e;

    static {
        M6.c$b$a item = new M6.c$b$a();
        e = item;
    }

    public c$b$a() {
        super(1);
    }

    public final CharSequence a(java.util.Map.Entry entry) {
        kotlin.jvm.internal.p.f((Object) entry, "entry");
        Object object = entry.getKey();
        String text = (String) object;
        Object object2 = entry.getValue();
        boolean flag = object2 instanceof boolean[];
        if (!flag) {
            boolean flag2 = object2 instanceof char[];
            if (!flag2) {
                boolean flag3 = object2 instanceof byte[];
                if (!flag3) {
                    boolean flag4 = object2 instanceof short[];
                    if (!flag4) {
                        boolean flag5 = object2 instanceof int[];
                        if (!flag5) {
                            boolean flag6 = object2 instanceof float[];
                            if (!flag6) {
                                boolean flag7 = object2 instanceof long[];
                                if (!flag7) {
                                    boolean flag8 = object2 instanceof double[];
                                    if (!flag8) {
                                        boolean flag9 = object2 instanceof Object[];
                                        if (!flag9) {
                                            String text2 = object2.toString();
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append(text);
                                            stringBuilder.append((char) 61);
                                            stringBuilder.append(text2);
                                            String text3 = stringBuilder.toString();
                                            return text3;
                                        }
                                        Object[] array = (Object[]) object2;
                                        String text4 = java.util.Arrays.toString(array);
                                        kotlin.jvm.internal.p.e((Object) text4, "toString(...)");
                                        StringBuilder stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append(text);
                                        stringBuilder2.append((char) 61);
                                        stringBuilder2.append(text4);
                                        String text5 = stringBuilder2.toString();
                                        return text5;
                                    }
                                    double[] array2 = (double[]) object2;
                                    String text6 = java.util.Arrays.toString(array2);
                                    kotlin.jvm.internal.p.e((Object) text6, "toString(...)");
                                    StringBuilder stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append(text);
                                    stringBuilder3.append((char) 61);
                                    stringBuilder3.append(text6);
                                    String text7 = stringBuilder3.toString();
                                    return text7;
                                }
                                long[] array3 = (long[]) object2;
                                String text8 = java.util.Arrays.toString(array3);
                                kotlin.jvm.internal.p.e((Object) text8, "toString(...)");
                                StringBuilder stringBuilder4 = new StringBuilder();
                                stringBuilder4.append(text);
                                stringBuilder4.append((char) 61);
                                stringBuilder4.append(text8);
                                String text9 = stringBuilder4.toString();
                                return text9;
                            }
                            float[] array4 = (float[]) object2;
                            String text10 = java.util.Arrays.toString(array4);
                            kotlin.jvm.internal.p.e((Object) text10, "toString(...)");
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append(text);
                            stringBuilder5.append((char) 61);
                            stringBuilder5.append(text10);
                            String text11 = stringBuilder5.toString();
                            return text11;
                        }
                        int[] array5 = (int[]) object2;
                        String text12 = java.util.Arrays.toString(array5);
                        kotlin.jvm.internal.p.e((Object) text12, "toString(...)");
                        StringBuilder stringBuilder6 = new StringBuilder();
                        stringBuilder6.append(text);
                        stringBuilder6.append((char) 61);
                        stringBuilder6.append(text12);
                        String text13 = stringBuilder6.toString();
                        return text13;
                    }
                    short[] array6 = (short[]) object2;
                    String text14 = java.util.Arrays.toString(array6);
                    kotlin.jvm.internal.p.e((Object) text14, "toString(...)");
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append(text);
                    stringBuilder7.append((char) 61);
                    stringBuilder7.append(text14);
                    String text15 = stringBuilder7.toString();
                    return text15;
                }
                byte[] array7 = (byte[]) object2;
                String text16 = java.util.Arrays.toString(array7);
                kotlin.jvm.internal.p.e((Object) text16, "toString(...)");
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append(text);
                stringBuilder8.append((char) 61);
                stringBuilder8.append(text16);
                String text17 = stringBuilder8.toString();
                return text17;
            }
            char[] array8 = (char[]) object2;
            String text18 = java.util.Arrays.toString(array8);
            kotlin.jvm.internal.p.e((Object) text18, "toString(...)");
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append(text);
            stringBuilder9.append((char) 61);
            stringBuilder9.append(text18);
            String text19 = stringBuilder9.toString();
            return text19;
        }
        boolean[] array9 = (boolean[]) object2;
        String text20 = java.util.Arrays.toString(array9);
        kotlin.jvm.internal.p.e((Object) text20, "toString(...)");
        StringBuilder stringBuilder10 = new StringBuilder();
        stringBuilder10.append(text);
        stringBuilder10.append((char) 61);
        stringBuilder10.append(text20);
        String text21 = stringBuilder10.toString();
        return text21;
    }

    public Object invoke(Object object) {
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        CharSequence charSequence = this.a(entry);
        return charSequence;
    }
}
