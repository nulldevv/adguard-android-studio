package p570o2;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.SupportManager;
import java.util.List;
import p032D1.Links;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.Navigation2;
import p404m0.ImpExSettingsByLinkManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.L0, reason: use source file name */
/* JADX INFO: compiled from: SupportSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lo2/L0;", "Lo2/G0;", "LD1/h;", "links", "Lm0/b;", "impExSettingsByLinkManager", "<init>", "(LD1/h;Lm0/b;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "e", "LD1/h;", IntegerTokenConverter.CONVERTER_KEY, "Lm0/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SupportSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ImpExSettingsByLinkManager impExSettingsByLinkManager;

    /* JADX INFO: renamed from: o2.L0$a */
    /* JADX INFO: compiled from: SupportSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f37797e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(2);
            this.f37797e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m35585a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            Activity activityMo36149k = host.mo36149k();
            if (activityMo36149k == null) {
                return;
            }
            Navigation2.m29027F(Navigation2.f32346a, activityMo36149k, this.f37797e, sourceView, false, 8, null);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35585a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.L0$b */
    /* JADX INFO: compiled from: SupportSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f37799i;

        /* JADX INFO: renamed from: o2.L0$b$a */
        /* JADX INFO: compiled from: SupportSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SettingHost f37800e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f37801i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SettingHost settingHost, View view) {
                super(1);
                this.f37800e = settingHost;
                this.f37801i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m35587a(String it) {
                Intrinsics3.m34267g(it, "it");
                Activity activityMo36149k = this.f37800e.mo36149k();
                if (activityMo36149k == null) {
                    return;
                }
                Navigation2.m29027F(Navigation2.f32346a, activityMo36149k, it, this.f37801i, false, 8, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m35587a(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(2);
            this.f37799i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m35586a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            SupportSettingsCatalog.this.impExSettingsByLinkManager.mo34857a(this.f37799i, new a(host, sourceView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35586a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.L0$c */
    /* JADX INFO: compiled from: SupportSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f37802e = new c();

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35588a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putInt("feedback_type_key", SupportManager.FeedbackType.BugReport.getCode());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35588a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.L0$d */
    /* JADX INFO: compiled from: SupportSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f37803e = new d();

        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35589a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putInt("feedback_type_key", SupportManager.FeedbackType.FeatureRequest.getCode());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35589a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.L0$e */
    /* JADX INFO: compiled from: SupportSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f37804e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(2);
            this.f37804e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m35590a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            Activity activityMo36149k = host.mo36149k();
            if (activityMo36149k == null) {
                return;
            }
            Navigation2.m29027F(Navigation2.f32346a, activityMo36149k, this.f37804e, sourceView, false, 8, null);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35590a(settingHost, view);
            return Unit.f31232a;
        }
    }

    public SupportSettingsCatalog(Links links, ImpExSettingsByLinkManager impExSettingsByLinkManager) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(impExSettingsByLinkManager, "impExSettingsByLinkManager");
        this.links = links;
        this.impExSettingsByLinkManager = impExSettingsByLinkManager;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        String strMo1650g0 = this.links.mo1650g0();
        String strMo1664u = this.links.mo1664u();
        String strMo1642c0 = this.links.mo1642c0();
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.SupportFaq);
        SettingCategories settingCategories = SettingCategories.f38571a;
        return Collections4.m28627p(new SettingDescriptor(r10, settingCategories.m36173t(), new SettingText.Resource(C7996l.f30355qs, null, 2, null), new SettingText.Resource(C7996l.f30097ks, null, 2, null), null, Integer.valueOf(C7989e.f27547x1), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new a(strMo1650g0))), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.SupportReportIncorrectBlocking), settingCategories.m36173t(), new SettingText.Resource(C7996l.f30484ts, null, 2, null), new SettingText.Resource(C7996l.f30226ns, null, 2, null), null, Integer.valueOf(C7989e.f27455f), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new b(strMo1664u))), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.SupportReportBugs), settingCategories.m36173t(), new SettingText.Resource(C7996l.f30527us, null, 2, null), new SettingText.Resource(C7996l.f30269os, null, 2, null), null, Integer.valueOf(C7989e.f27511q0), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f28040r4, c.f37802e)), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.SupportFeatureRequest), settingCategories.m36173t(), new SettingText.Resource(C7996l.f30398rs, null, 2, null), new SettingText.Resource(C7996l.f30140ls, null, 2, null), null, Integer.valueOf(C7989e.f27513q2), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f28040r4, d.f37803e)), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.SupportRateApp), settingCategories.m36173t(), new SettingText.Resource(C7996l.f30441ss, null, 2, null), new SettingText.Resource(C7996l.f30183ms, null, 2, null), null, Integer.valueOf(C7989e.f27417W2), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new e(strMo1642c0))), null, false, 848, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }
}
