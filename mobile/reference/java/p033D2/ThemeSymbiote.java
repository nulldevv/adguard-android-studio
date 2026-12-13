package p033D2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.color.DynamicColorsOptions;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p195T4.Symbiote;
import p195T4.SymbioticActivity;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D2.j, reason: use source file name */
/* JADX INFO: compiled from: ThemeSymbiote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f*\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LD2/j;", "LT4/a;", "Lm3/e;", "bus", "LD2/a;", "themeResolver", "<init>", "(Lm3/e;LD2/a;)V", "LT4/d;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "LT4/a$b;", "e", "(LT4/d;Landroid/os/Bundle;)LT4/a$b;", "Le7/E;", "g", "(LT4/d;)V", "Landroid/app/Activity;", "", "themeId", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;I)V", "a", "Lm3/e;", "b", "LD2/a;", "c", "I", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ThemeSymbiote extends Symbiote {

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator f1014e = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(ThemeSymbiote.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AppThemeResolver themeResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @StyleRes
    public int themeId;

    /* JADX INFO: renamed from: D2.j$b */
    /* JADX INFO: compiled from: ThemeSymbiote.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f1018e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ThemeSymbiote f1019i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SymbioticActivity f1020j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, ThemeSymbiote themeSymbiote, SymbioticActivity symbioticActivity) {
            super(0);
            this.f1018e = i10;
            this.f1019i = themeSymbiote;
            this.f1020j = symbioticActivity;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Setting theme " + this.f1018e + " (current theme Id: " + this.f1019i.themeId + ") for activity " + this.f1020j + " and recreate it";
        }
    }

    /* JADX INFO: renamed from: D2.j$c */
    /* JADX INFO: compiled from: ThemeSymbiote.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final c f1021e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "No needs to set theme";
        }
    }

    public ThemeSymbiote(Bus bus, AppThemeResolver themeResolver) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(themeResolver, "themeResolver");
        this.bus = bus;
        this.themeResolver = themeResolver;
    }

    @Override // p195T4.Symbiote
    /* JADX INFO: renamed from: e */
    public Symbiote.b mo1111e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics3.m34267g(activity, "activity");
        ResolvedAppTheme resolvedAppThemeMo1676a = this.themeResolver.mo1676a();
        int themeId = resolvedAppThemeMo1676a.getThemeId();
        this.themeId = themeId;
        activity.setTheme(themeId);
        ThemeSymbiote2.m1691a(activity, resolvedAppThemeMo1676a.getThemeId());
        if (resolvedAppThemeMo1676a.getDynamicColorOverlayId() != null && DynamicColors.isDynamicColorAvailable()) {
            DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setThemeOverlay(resolvedAppThemeMo1676a.getDynamicColorOverlayId().intValue()).build();
            Intrinsics3.m34266f(dynamicColorsOptionsBuild, "build(...)");
            DynamicColors.applyToActivityIfAvailable(activity, dynamicColorsOptionsBuild);
        }
        return Symbiote.b.C10986b.f9987a;
    }

    @Override // p195T4.Symbiote
    /* JADX INFO: renamed from: g */
    public void mo1109g(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        int themeId = this.themeResolver.mo1676a().getThemeId();
        if (themeId != this.themeId) {
            f1014e.mo1131o(new b(themeId, this, activity));
            m1690i(activity, themeId);
        } else {
            f1014e.mo1131o(c.f1021e);
        }
        Intent intent = activity.getIntent();
        if (intent == null || !intent.hasExtra("need_send_event")) {
            return;
        }
        this.bus.mo35001a(Reflection.m34216b(ThemeChangePhases3.class), ThemeChangePhases3.f1012a);
    }

    /* JADX INFO: renamed from: i */
    public final void m1690i(Activity activity, @StyleRes int i10) {
        ThemeSymbiote2.m1691a(activity, i10);
        activity.recreate();
    }
}
