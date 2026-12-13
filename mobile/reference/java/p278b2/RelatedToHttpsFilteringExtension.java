package p278b2;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p090J.CheckHttpsCaEvent;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.v, reason: use source file name */
/* JADX INFO: compiled from: RelatedToHttpsFilteringExtension.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u0006\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001aI\u0010\u0011\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Landroidx/fragment/app/Fragment;", "Lb2/s;", "T", "", "requestCode", "resultCode", "", "a", "(Landroidx/fragment/app/Fragment;II)Z", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "sourceView", "Lkotlin/Function0;", "Le7/E;", "onShowAction", "onDismissAction", "b", "(Lb2/s;Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToHttpsFilteringExtension {

    /* JADX INFO: renamed from: b2.v$a */
    /* JADX INFO: compiled from: RelatedToHttpsFilteringExtension.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "c", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f13849e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f13850i;

        /* JADX INFO: renamed from: b2.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToHttpsFilteringExtension.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11039a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C11039a f13851e = new C11039a();

            /* JADX INFO: renamed from: b2.v$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToHttpsFilteringExtension.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "a", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11040a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11040a f13852e = new C11040a();

                public C11040a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15327a(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28725Eb);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m15327a(buttons2);
                    return Unit.f31232a;
                }
            }

            public C11039a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m15326a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(C11040a.f13852e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m15326a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
            super(1);
            this.f13849e = interfaceC10177a;
            this.f13850i = interfaceC10177a2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m15323d(InterfaceC10177a interfaceC10177a, Dialog it) {
            Intrinsics3.m34267g(it, "it");
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        /* JADX INFO: renamed from: e */
        public static final void m15324e(InterfaceC10177a interfaceC10177a, Dialog it) {
            Intrinsics3.m34267g(it, "it");
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m15325c(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            DefaultDialogPackager.m1295E(defaultDialog, C7991g.f28168F, null, 2, null);
            defaultDialog.getTitle().m29804h(C7996l.f28811Gb);
            defaultDialog.m1281o().m1315g(C7996l.f28768Fb);
            defaultDialog.m1296A(C11039a.f13851e);
            final InterfaceC10177a<Unit> interfaceC10177a = this.f13849e;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: b2.t
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    RelatedToHttpsFilteringExtension.a.m15323d(interfaceC10177a, (Dialog) dialogInterface);
                }
            });
            final InterfaceC10177a<Unit> interfaceC10177a2 = this.f13850i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: b2.u
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToHttpsFilteringExtension.a.m15324e(interfaceC10177a2, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m15325c(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T extends Fragment & RelatedToHttpsFiltering> boolean m15318a(T t10, int i10, int i11) {
        Intrinsics3.m34267g(t10, "<this>");
        if (i10 != 123 || i11 != -1) {
            return false;
        }
        ((Bus) DI.f41138a.m39276f(Reflection.m34216b(Bus.class), null)).mo35001a(Reflection.m34216b(CheckHttpsCaEvent.class), CheckHttpsCaEvent.f5536a);
        FragmentActivity activity = t10.getActivity();
        if (activity == null) {
            return true;
        }
        m15320c(t10, activity, null, null, null, 14, null);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m15319b(RelatedToHttpsFiltering relatedToHttpsFiltering, Activity activity, View view, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
        Intrinsics3.m34267g(relatedToHttpsFiltering, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        DefaultDialogPackager2.m1302b(activity, "HTTPS filtering is now active", null, view, new a(interfaceC10177a, interfaceC10177a2), 4, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m15320c(RelatedToHttpsFiltering relatedToHttpsFiltering, Activity activity, View view, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view = null;
        }
        if ((i10 & 4) != 0) {
            interfaceC10177a = null;
        }
        if ((i10 & 8) != 0) {
            interfaceC10177a2 = null;
        }
        m15319b(relatedToHttpsFiltering, activity, view, interfaceC10177a, interfaceC10177a2);
    }
}
