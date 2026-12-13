package p155R1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p010B0.NotificationManager;
import p045F.FirewallManager;
import p148Q3.SymbioteCommander;
import p148Q3.SymbioticConfiguration;
import p164S1.AppThemeResolver;
import p164S1.ThemeSymbiote;
import p402p2.Bus;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R1.e, reason: use source file name */
/* JADX INFO: compiled from: SymbioteCommander.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m19802d2 = {"LR1/e;", "LQ3/b;", "LB0/c;", "notificationManager", "LF/x;", "firewallManager", "LR1/b;", "localeAssistant", "Lp2/e;", "bus", "LS1/a;", "themeResolver", "<init>", "(LB0/c;LF/x;LR1/b;Lp2/e;LS1/a;)V", "LQ3/f;", "Lcom/adguard/android/ui/symbiote/DefaultConfiguration;", "configuration", "l", "(LQ3/f;)LR1/e;", "LR1/f;", "Lm6/E;", "k", "(LR1/f;)V", "LS1/f;", "c", "LS1/f;", "themeSymbiote", "LR1/c;", DateTokenConverter.CONVERTER_KEY, "LR1/c;", "localeSymbiote", "LR1/d;", "e", "LR1/d;", "notificationSupportSymbiote", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SymbioteCommander2 extends SymbioteCommander {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ThemeSymbiote themeSymbiote;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LocaleSymbiote localeSymbiote;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final NotificationSupportSymbiote notificationSupportSymbiote;

    public SymbioteCommander2(NotificationManager notificationManager, FirewallManager firewallManager, LocaleSwitchAssistant2 localeAssistant, Bus bus, AppThemeResolver themeResolver) {
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(localeAssistant, "localeAssistant");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(themeResolver, "themeResolver");
        this.themeSymbiote = new ThemeSymbiote(bus, themeResolver);
        this.localeSymbiote = new LocaleSymbiote(localeAssistant);
        this.notificationSupportSymbiote = new NotificationSupportSymbiote(notificationManager, firewallManager);
        m5717k(new SymbioticConfiguration2(false, false, false, 7, null));
    }

    /* JADX INFO: renamed from: k */
    public final void m5717k(SymbioticConfiguration2 configuration) {
        m5412h(configuration);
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
        m5413i(arrayList);
    }

    @Override // p148Q3.SymbioteCommander
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public SymbioteCommander2 mo5414j(SymbioticConfiguration configuration) {
        Intrinsics.m19859f(configuration, "configuration");
        SymbioticConfiguration2 symbioticConfiguration2 = configuration instanceof SymbioticConfiguration2 ? (SymbioticConfiguration2) configuration : null;
        if (symbioticConfiguration2 != null) {
            super.mo5414j(configuration);
            m5717k(symbioticConfiguration2);
        }
        return this;
    }
}
