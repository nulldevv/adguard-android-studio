package y;

/** EventInfoProperties.kt */
public final class c$a implements a3.a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.c item2 = this.b(item);
        return item2;
    }

    public y.c b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("app_locale");
        if (text != null) {
            String text2 = view.o("system_locale");
            if (text2 != null) {
                String text3 = view.o("license_status");
                String text4 = view.o("subscription_duration");
                String text5 = view.o("theme");
                String text6 = view.o("retention_cohort");
                String text7 = view.o("experiment_1");
                String text8 = view.o("experiment_2");
                String text9 = view.o("experiment_3");
                y.c item = new y.c(text, text2, text3, text4, text5, text6, text7, text8, text9);
                return item;
            }
            String text10 = view.o("license_status");
            String text11 = view.o("subscription_duration");
            String text12 = view.o("theme");
            String text13 = view.o("retention_cohort");
            String text14 = view.o("experiment_1");
            String text15 = view.o("experiment_2");
            String text16 = view.o("experiment_3");
            y.c item2 = new y.c(text, "", text10, text11, text12, text13, text14, text15, text16);
            return item2;
        }
        String text17 = view.o("system_locale");
        if (text17 != null) {
            String text18 = view.o("license_status");
            String text19 = view.o("subscription_duration");
            String text20 = view.o("theme");
            String text21 = view.o("retention_cohort");
            String text22 = view.o("experiment_1");
            String text23 = view.o("experiment_2");
            String text24 = view.o("experiment_3");
            y.c item3 = new y.c("", text17, text18, text19, text20, text21, text22, text23, text24);
            return item3;
        }
        String text25 = view.o("license_status");
        String text26 = view.o("subscription_duration");
        String text27 = view.o("theme");
        String text28 = view.o("retention_cohort");
        String text29 = view.o("experiment_1");
        String text30 = view.o("experiment_2");
        String text31 = view.o("experiment_3");
        y.c item4 = new y.c("", "", text25, text26, text27, text28, text29, text30, text31);
        return item4;
    }
}
