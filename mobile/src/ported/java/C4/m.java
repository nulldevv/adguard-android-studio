package C4;

/** SettingsBundle.kt */
public final class m extends C4.j {
    public final D4.p j;

    public m(y4.d$f item, y4.d$d item2, y4.d$c item3, y4.d$a item4, y4.d$e item5, i5.d title, C4.e item6, boolean flag, boolean flag2, boolean flag3, D4.p recyclerConfig) {
        super(item, item2, item3, item4, item5, title, item6, flag, flag2, flag3);
        kotlin.jvm.internal.p.g((Object) title, "title");
        kotlin.jvm.internal.p.g((Object) recyclerConfig, "recyclerConfig");
        this.j = recyclerConfig;
    }

    public final D4.p k() {
        return this.j;
    }
}
