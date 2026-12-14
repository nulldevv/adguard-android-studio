package m9;

/** Evaluator.java */
public abstract class d$c extends m9.d {
    public String a;
    public String b;

    public d$c(String text, String text2) {
        this(text, text2, true);
    }

    public d$c(String text, String text2, boolean flag) {
        super();
        j9.d.h(text);
        j9.d.h(text2);
        String text3 = k9.b.b(text);
        this.a = text3;
        boolean flag2 = text2.startsWith("\'");
        if (!flag2) {
            boolean flag3 = text2.startsWith("\"");
            if (!flag3) {
                if (0 == 0) {
                    if (!flag) {
                        String text4 = k9.b.c(text2, false);
                        this.b = text4;
                        return;
                    }
                    String text5 = k9.b.b(text2);
                    this.b = text5;
                    return;
                }
                int value = text2.length();
                int value2 = (value - 1);
                String text6 = text2.substring(1, value2);
                if (!flag) {
                    String text7 = k9.b.c(text6, false);
                    this.b = text7;
                    return;
                }
                String text8 = k9.b.b(text6);
                this.b = text8;
                return;
            }
            boolean flag4 = text2.endsWith("\"");
            if (!flag4) {
                if (0 == 0) {
                    if (!flag) {
                        String text9 = k9.b.c(text2, false);
                        this.b = text9;
                        return;
                    }
                    String text10 = k9.b.b(text2);
                    this.b = text10;
                    return;
                }
                int value3 = text2.length();
                int value4 = (value3 - 1);
                String text11 = text2.substring(1, value4);
                if (!flag) {
                    String text12 = k9.b.c(text11, false);
                    this.b = text12;
                    return;
                }
                String text13 = k9.b.b(text11);
                this.b = text13;
                return;
            }
            if (1 == 0) {
                if (!flag) {
                    String text14 = k9.b.c(text2, true);
                    this.b = text14;
                    return;
                }
                String text15 = k9.b.b(text2);
                this.b = text15;
                return;
            }
            int value5 = text2.length();
            int value6 = (value5 - 1);
            String text16 = text2.substring(1, value6);
            if (!flag) {
                String text17 = k9.b.c(text16, true);
                this.b = text17;
                return;
            }
            String text18 = k9.b.b(text16);
            this.b = text18;
            return;
        }
        boolean flag5 = text2.endsWith("\'");
        if (flag5) {
            if (1 == 0) {
                if (!flag) {
                    String text19 = k9.b.c(text2, true);
                    this.b = text19;
                    return;
                }
                String text20 = k9.b.b(text2);
                this.b = text20;
                return;
            }
            int value7 = text2.length();
            int value8 = (value7 - 1);
            String text21 = text2.substring(1, value8);
            if (!flag) {
                String text22 = k9.b.c(text21, true);
                this.b = text22;
                return;
            }
            String text23 = k9.b.b(text21);
            this.b = text23;
            return;
        }
        boolean flag6 = text2.startsWith("\"");
        if (!flag6) {
            if (0 == 0) {
                if (!flag) {
                    String text24 = k9.b.c(text2, false);
                    this.b = text24;
                    return;
                }
                String text25 = k9.b.b(text2);
                this.b = text25;
                return;
            }
            int value9 = text2.length();
            int value10 = (value9 - 1);
            String text26 = text2.substring(1, value10);
            if (!flag) {
                String text27 = k9.b.c(text26, false);
                this.b = text27;
                return;
            }
            String text28 = k9.b.b(text26);
            this.b = text28;
            return;
        }
        boolean flag7 = text2.endsWith("\"");
        if (!flag7) {
            if (0 == 0) {
                if (!flag) {
                    String text29 = k9.b.c(text2, false);
                    this.b = text29;
                    return;
                }
                String text30 = k9.b.b(text2);
                this.b = text30;
                return;
            }
            int value11 = text2.length();
            int value12 = (value11 - 1);
            String text31 = text2.substring(1, value12);
            if (!flag) {
                String text32 = k9.b.c(text31, false);
                this.b = text32;
                return;
            }
            String text33 = k9.b.b(text31);
            this.b = text33;
            return;
        }
        if (1 == 0) {
            if (!flag) {
                String text34 = k9.b.c(text2, true);
                this.b = text34;
                return;
            }
            String text35 = k9.b.b(text2);
            this.b = text35;
            return;
        }
        int value13 = text2.length();
        int value14 = (value13 - 1);
        String text36 = text2.substring(1, value14);
        if (!flag) {
            String text37 = k9.b.c(text36, true);
            this.b = text37;
            return;
        }
        String text38 = k9.b.b(text36);
        this.b = text38;
    }
}
