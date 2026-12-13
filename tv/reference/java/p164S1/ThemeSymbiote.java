package p164S1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.color.DynamicColorsOptions;
import p016B6.InterfaceC0107a;
import p148Q3.Symbiote;
import p148Q3.SymbioticActivity;
import p402p2.Bus;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S1.f, reason: use source file name */
/* JADX INFO: compiled from: ThemeSymbiote.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f*\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LS1/f;", "LQ3/a;", "Lp2/e;", "bus", "LS1/a;", "themeResolver", "<init>", "(Lp2/e;LS1/a;)V", "LQ3/d;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "LQ3/a$b;", "e", "(LQ3/d;Landroid/os/Bundle;)LQ3/a$b;", "Lm6/E;", "g", "(LQ3/d;)V", "Landroid/app/Activity;", "", "themeId", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;I)V", "a", "Lp2/e;", "b", "LS1/a;", "c", "I", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ThemeSymbiote extends Symbiote {

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator f5208e = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(ThemeSymbiote.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AppThemeResolver themeResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @StyleRes
    public int themeId;

    /* JADX INFO: renamed from: S1.f$b */
    /* JADX INFO: compiled from: ThemeSymbiote.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f5212e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ThemeSymbiote f5213i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SymbioticActivity f5214j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i9, ThemeSymbiote themeSymbiote, SymbioticActivity symbioticActivity) {
            super(0);
            this.f5212e = i9;
            this.f5213i = themeSymbiote;
            this.f5214j = symbioticActivity;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Setting theme " + this.f5212e + " (current theme Id: " + this.f5213i.themeId + ") for activity " + this.f5214j + " and recreate it";
        }
    }

    /* JADX INFO: renamed from: S1.f$c */
    /* JADX INFO: compiled from: ThemeSymbiote.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final c f5215e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "No needs to set theme";
        }
    }

    public ThemeSymbiote(Bus bus, AppThemeResolver themeResolver) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(themeResolver, "themeResolver");
        this.bus = bus;
        this.themeResolver = themeResolver;
    }

    @Override // p148Q3.Symbiote
    /* JADX INFO: renamed from: e */
    public Symbiote.b mo5399e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics.m19859f(activity, "activity");
        ResolvedAppTheme resolvedAppThemeMo5965a = this.themeResolver.mo5965a();
        int themeId = resolvedAppThemeMo5965a.getThemeId();
        this.themeId = themeId;
        activity.setTheme(themeId);
        ThemeSymbiote2.m5971a(activity, resolvedAppThemeMo5965a.getThemeId());
        if (resolvedAppThemeMo5965a.getDynamicColorOverlayId() != null && DynamicColors.isDynamicColorAvailable()) {
            DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setThemeOverlay(resolvedAppThemeMo5965a.getDynamicColorOverlayId().intValue()).build();
            Intrinsics.m19858e(dynamicColorsOptionsBuild, "build(...)");
            DynamicColors.applyToActivityIfAvailable(activity, dynamicColorsOptionsBuild);
        }
        return Symbiote.b.C7714b.f4714a;
    }

    @Override // p148Q3.Symbiote
    /* JADX INFO: renamed from: g */
    public void mo5401g(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
        int themeId = this.themeResolver.mo5965a().getThemeId();
        if (themeId != this.themeId) {
            f5208e.m1503v(new b(themeId, this, activity));
            m5970i(activity, themeId);
        } else {
            f5208e.m1503v(c.f5215e);
        }
        Intent intent = activity.getIntent();
        if (intent == null || !intent.hasExtra("need_send_event")) {
            return;
        }
        this.bus.mo23020b(Reflection.m19809b(ThemeChangePhases3.class), ThemeChangePhases3.f5206a);
    }

    /* JADX INFO: renamed from: i */
    public final void m5970i(Activity activity, @StyleRes int i9) {
        ThemeSymbiote2.m5971a(activity, i9);
        activity.recreate();
    }
}
