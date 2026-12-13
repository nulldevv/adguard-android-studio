package p570o2;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p032D1.Links;
import p262a1.SettingsManager;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.Navigation2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.a, reason: use source file name */
/* JADX INFO: compiled from: AboutAppSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lo2/a;", "Lo2/G0;", "LD1/h;", "links", "La1/a;", "settingsManager", "<init>", "(LD1/h;La1/a;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "Lo2/K0;", "id", "", "titleResId", "", "link", "c", "(Lo2/K0;ILjava/lang/String;)Lo2/y0;", "e", "LD1/h;", IntegerTokenConverter.CONVERTER_KEY, "La1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AboutAppSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: o2.a$a */
    /* JADX INFO: compiled from: AboutAppSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(2);
            this.f38017e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m35720a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            Activity activityMo36149k = host.mo36149k();
            if (activityMo36149k == null) {
                return;
            }
            Navigation2.m29027F(Navigation2.f32346a, activityMo36149k, this.f38017e, sourceView, false, 8, null);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35720a(settingHost, view);
            return Unit.f31232a;
        }
    }

    public AboutAppSettingsCatalog(Links links, SettingsManager settingsManager) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        this.links = links;
        this.settingsManager = settingsManager;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        return Collections4.m28627p(m35719c(StaticSettingId.AboutPrivacyPolicy, C7996l.f29296Ry, this.links.mo1656m("about")), m35719c(StaticSettingId.AboutLicenseAgreement, C7996l.f29212Py, this.links.mo1648f0("about")), m35719c(StaticSettingId.AboutAcknowledgements, C7996l.f29128Ny, this.links.mo1657n()), m35719c(StaticSettingId.AboutVersionHistory, C7996l.f29422Uy, this.links.mo1633W("about", this.settingsManager.mo14280k2().getChannelName())), m35719c(StaticSettingId.AboutOfficialWebsite, C7996l.f29254Qy, this.links.mo1642c0()));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: c */
    public final SettingDescriptor m35719c(StaticSettingId id, int titleResId, String link) {
        return new SettingDescriptor(new SettingKey.Static(id), SettingCategories.f38571a.m36154a(), new SettingText.Resource(titleResId, null, 2, null), null, null, null, null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new a(link))), null, false, 888, null);
    }
}
