package M2;

/** HomeCardsComposer.kt */
public final class a$c {
    public final java.util.List a;
    public final java.util.List b;
    public final java.util.Set c;

    public a$c(java.util.List configurations, java.util.List updatedHiddenCards, java.util.Set applicableCardIds) {
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        kotlin.jvm.internal.p.g((Object) updatedHiddenCards, "updatedHiddenCards");
        kotlin.jvm.internal.p.g((Object) applicableCardIds, "applicableCardIds");
        this.a = configurations;
        this.b = updatedHiddenCards;
        this.c = applicableCardIds;
    }

    public final java.util.Set a() {
        return this.c;
    }

    public final java.util.List b() {
        return this.a;
    }

    public final java.util.List c() {
        return this.b;
    }
}
