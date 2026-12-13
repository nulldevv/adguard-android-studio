package p023C2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p033D2.AppThemeResolver;
import p033D2.ThemeSymbiote;
import p061G0.NotificationManager;
import p070H.FirewallManager;
import p195T4.SymbioteCommander2;
import p195T4.SymbioticConfiguration2;
import p407m3.Bus;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C2.f, reason: use source file name */
/* JADX INFO: compiled from: SymbioteCommander.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"LC2/f;", "LT4/b;", "LG0/c;", "notificationManager", "LH/x;", "firewallManager", "LC2/c;", "localeAssistant", "Lm3/e;", "bus", "LD2/a;", "themeResolver", "<init>", "(LG0/c;LH/x;LC2/c;Lm3/e;LD2/a;)V", "LT4/f;", "Lcom/adguard/android/ui/symbiote/DefaultConfiguration;", "configuration", "l", "(LT4/f;)LC2/f;", "LC2/g;", "Le7/E;", "k", "(LC2/g;)V", "LD2/j;", "c", "LD2/j;", "themeSymbiote", "LC2/d;", DateTokenConverter.CONVERTER_KEY, "LC2/d;", "localeSymbiote", "LC2/e;", "e", "LC2/e;", "notificationSupportSymbiote", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SymbioteCommander extends SymbioteCommander2 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ThemeSymbiote themeSymbiote;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LocaleSymbiote localeSymbiote;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final NotificationSupportSymbiote notificationSupportSymbiote;

    public SymbioteCommander(NotificationManager notificationManager, FirewallManager firewallManager, LocaleSwitchAssistant3 localeAssistant, Bus bus, AppThemeResolver themeResolver) {
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(localeAssistant, "localeAssistant");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(themeResolver, "themeResolver");
        this.themeSymbiote = new ThemeSymbiote(bus, themeResolver);
        this.localeSymbiote = new LocaleSymbiote(localeAssistant);
        this.notificationSupportSymbiote = new NotificationSupportSymbiote(notificationManager, firewallManager);
        m1113k(new SymbioticConfiguration(false, false, false, 7, null));
    }

    /* JADX INFO: renamed from: k */
    public final void m1113k(SymbioticConfiguration configuration) {
        m11504h(configuration);
        ArrayList arrayList = new ArrayList();
        if (configuration.getUseThemeSymbiote()) {
            arrayList.add(this.themeSymbiote);
        }
        if (configuration.getUseLocaleSymbiote()) {
            arrayList.add(this.localeSymbiote);
        }
        if (configuration.getUseNotificationSupportSymbiote()) {
            arrayList.add(this.notificationSupportSymbiote);
        }
        m11505i(arrayList);
    }

    @Override // p195T4.SymbioteCommander2
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public SymbioteCommander mo1112j(SymbioticConfiguration2 configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        SymbioticConfiguration symbioticConfiguration = configuration instanceof SymbioticConfiguration ? (SymbioticConfiguration) configuration : null;
        if (symbioticConfiguration != null) {
            super.mo1112j(configuration);
            m1113k(symbioticConfiguration);
        }
        return this;
    }
}
