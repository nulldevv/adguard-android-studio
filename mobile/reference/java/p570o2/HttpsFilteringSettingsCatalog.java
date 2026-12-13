package p570o2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p086I5.Scp343;
import p090J.HttpsFilteringManager;
import p090J.MagiskHelper;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7996l;
import p334f7.Collections4;
import p334f7.SetsJVM;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.L, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lo2/L;", "Lo2/G0;", "LJ/i;", "httpsFilteringManager", "LJ/n;", "magiskHelper", "<init>", "(LJ/i;LJ/n;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "e", "LJ/i;", IntegerTokenConverter.CONVERTER_KEY, "LJ/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteringSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MagiskHelper magiskHelper;

    /* JADX INFO: renamed from: o2.L$a */
    /* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(HttpsFilteringSettingsCatalog.this.httpsFilteringManager.mo6546B4().m6684e());
        }
    }

    /* JADX INFO: renamed from: o2.L$b */
    /* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: o2.L$b$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringSettingsCatalog f37791e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f37792i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsFilteringSettingsCatalog httpsFilteringSettingsCatalog, boolean z9) {
                super(0);
                this.f37791e = httpsFilteringSettingsCatalog;
                this.f37792i = z9;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                this.f37791e.httpsFilteringManager.mo6563R7(this.f37792i);
                return !this.f37791e.httpsFilteringManager.mo6546B4().m6683d() ? new ToggleOutcome.AppliedWithRequest(SettingConfirmationRequest.d.f38628a) : ToggleOutcome.a.f37822a;
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35580a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(HttpsFilteringSettingsCatalog.this, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35580a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.L$c */
    /* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CertificateRowTexts f37793e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CertificateRowTexts certificateRowTexts) {
            super(0);
            this.f37793e = certificateRowTexts;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return this.f37793e.getSummary();
        }
    }

    /* JADX INFO: renamed from: o2.L$d */
    /* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CertificateRowTexts f37794e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CertificateRowTexts certificateRowTexts) {
            super(0);
            this.f37794e = certificateRowTexts;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return this.f37794e.getNote();
        }
    }

    public HttpsFilteringSettingsCatalog(HttpsFilteringManager httpsFilteringManager, MagiskHelper magiskHelper) {
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(magiskHelper, "magiskHelper");
        this.httpsFilteringManager = httpsFilteringManager;
        this.magiskHelper = magiskHelper;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        CertificateRowTexts certificateRowTextsM35592b = HttpsFilteringSettingsCatalog2.m35592b(this.httpsFilteringManager.mo6546B4(), Scp343.f5406a.m6357f(), this.magiskHelper.mo6688b());
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.HttpsFilteringEnabled);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36162i = settingCategories.m36162i();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f30649xl, null, 2, null);
        int i10 = C7989e.f27349H1;
        int i11 = C7989e.f27354I1;
        RowDynamic rowDynamic = new RowDynamic(null, null, null, null, null, SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.NetworkHttpsFiltering)), SetsJVM.m28320c(StorageKey2.HttpsFilteringEnabled), null, 159, null);
        return Collections4.m28627p(new SettingDescriptor(r10, settingCategoryM36162i, resource, null, null, Integer.valueOf(i10), Integer.valueOf(i11), new SettingBehavior.Toggle(new SettingBehavior.Switch(new a(), new b())), rowDynamic, false, 24, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.HttpsSecurityCertificate), settingCategories.m36162i(), new SettingText.Resource(C7996l.f28563Al, null, 2, null), null, null, null, null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27752R4, null, 2, null)), new RowDynamic(new c(certificateRowTextsM35592b), new d(certificateRowTextsM35592b), null, null, null, null, null, null, 252, null), false, 632, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.HttpsFilteredApps), settingCategories.m36162i(), new SettingText.Resource(C7996l.f30692yl, null, 2, null), new SettingText.Resource(C7996l.f30563vl, null, 2, null), null, null, null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27774T4, null, 2, null)), null, false, 880, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.HttpsFilteredWebsites), settingCategories.m36162i(), new SettingText.Resource(C7996l.f30735zl, null, 2, null), new SettingText.Resource(C7996l.f30606wl, null, 2, null), null, null, null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27785U4, null, 2, null)), null, false, 880, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }
}
