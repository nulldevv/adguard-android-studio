package p278b2;

import android.content.Context;
import android.view.View;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import p315e.C7989e;
import p323e7.Unit;
import p343g5.Navigation2;
import p442p5.EndImage;
import p488t7.InterfaceC10191o;
import p557N4.C1384v;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.n, reason: use source file name */
/* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lb2/n;", "LN4/v;", "", "title", "description", "homePageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RelatedToImportExportSettingsExtensions3 extends C1384v<RelatedToImportExportSettingsExtensions3> {

    /* JADX INFO: renamed from: b2.n$a */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f13813e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f13814i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f13815j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(3);
            this.f13813e = str;
            this.f13814i = str2;
            this.f13815j = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m15294c(ConstructITI view, String homePageUrl, View view2) {
            Intrinsics3.m34267g(view, "$view");
            Intrinsics3.m34267g(homePageUrl, "$homePageUrl");
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, homePageUrl, null, false, 12, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m15295b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            view.setMiddleTitle(this.f13813e);
            view.setMiddleSummary(this.f13814i);
            EndImage.a.m37252a(view, C7989e.f27334E1, false, 2, null);
            final String str = this.f13815j;
            view.setOnClickListener(new View.OnClickListener() { // from class: b2.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RelatedToImportExportSettingsExtensions3.a.m15294c(view, str, view2);
                }
            });
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
            m15295b(aVar, constructITI, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.n$b */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lb2/n;", "it", "", "a", "(Lb2/n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<RelatedToImportExportSettingsExtensions3, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f13816e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RelatedToImportExportSettingsExtensions3 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: b2.n$c */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lb2/n;", "it", "", "a", "(Lb2/n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RelatedToImportExportSettingsExtensions3, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f13817e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RelatedToImportExportSettingsExtensions3 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedToImportExportSettingsExtensions3(String str, String str2, String homePageUrl) {
        super(new a(str, str2, homePageUrl), null, b.f13816e, c.f13817e, false, 18, null);
        Intrinsics3.m34267g(homePageUrl, "homePageUrl");
    }
}
