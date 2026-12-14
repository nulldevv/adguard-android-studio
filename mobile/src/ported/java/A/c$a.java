package A;

/** EventInfoProperties.kt */
public final class c$a implements X3.a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.c item2 = this.b(item);
        return item2;
    }

    public A.c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("app_locale");
        if (text != null) {
            String text2 = view.p("system_locale");
            if (text2 != null) {
                String text3 = view.p("license_status");
                String text4 = view.p("subscription_duration");
                String text5 = view.p("theme");
                String text6 = view.p("retention_cohort");
                String text7 = view.p("experiment_1");
                String text8 = view.p("experiment_2");
                String text9 = view.p("experiment_3");
                A.c item = new A.c(text, text2, text3, text4, text5, text6, text7, text8, text9);
                return item;
            }
            String text10 = view.p("license_status");
            String text11 = view.p("subscription_duration");
            String text12 = view.p("theme");
            String text13 = view.p("retention_cohort");
            String text14 = view.p("experiment_1");
            String text15 = view.p("experiment_2");
            String text16 = view.p("experiment_3");
            A.c item2 = new A.c(text, "", text10, text11, text12, text13, text14, text15, text16);
            return item2;
        }
        String text17 = view.p("system_locale");
        if (text17 != null) {
            String text18 = view.p("license_status");
            String text19 = view.p("subscription_duration");
            String text20 = view.p("theme");
            String text21 = view.p("retention_cohort");
            String text22 = view.p("experiment_1");
            String text23 = view.p("experiment_2");
            String text24 = view.p("experiment_3");
            A.c item3 = new A.c("", text17, text18, text19, text20, text21, text22, text23, text24);
            return item3;
        }
        String text25 = view.p("license_status");
        String text26 = view.p("subscription_duration");
        String text27 = view.p("theme");
        String text28 = view.p("retention_cohort");
        String text29 = view.p("experiment_1");
        String text30 = view.p("experiment_2");
        String text31 = view.p("experiment_3");
        A.c item4 = new A.c("", "", text25, text26, text27, text28, text29, text30, text31);
        return item4;
    }
}
