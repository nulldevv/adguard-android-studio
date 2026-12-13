package p005A4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p025C4.SettingsBundle3;
import p323e7.Unit;
import p334f7.Iterables2;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8500g;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p539y4.Dialog;
import p539y4.DialogType;
import p539y4.DialogViewExtensions;
import p557N4.AbstractC1350S;
import p557N4.C1337E;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A4.C, reason: use source file name */
/* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\f2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0016\u0010\u0012J7\u0010\u001b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0017*\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m34209d2 = {"LA4/C;", "LA4/u;", "LC4/m;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Ly4/b;", "dialogInterface", "Lkotlin/Function0;", "Le7/E;", "dismissWithAnimation", "dismissImmediately", "t", "(Landroid/view/ViewGroup;Ly4/b;Lt7/a;Lt7/a;)V", "b", "()V", "settingsBundle", "z", "(LC4/m;)V", "c", "T", "LA4/z;", "", "containerId", "y", "(LA4/z;Landroid/view/ViewGroup;ILy4/b;)V", "p", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "layoutId", "q", "LA4/z;", "recyclerViewInfo", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SingleChoiceDialogInflater extends DialogInflater<SettingsBundle3<?>> {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public C0055z<?> recyclerViewInfo;

    /* JADX INFO: renamed from: A4.C$a */
    /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C0055z<T> f160e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Dialog f161i;

        /* JADX INFO: renamed from: A4.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10831a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0055z<T> f162e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Dialog f163i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10831a(C0055z<T> c0055z, Dialog dialog) {
                super(1);
                this.f162e = c0055z;
                this.f163i = dialog;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                List listM1792c = this.f162e.m211d().m1792c();
                C0055z<T> c0055z = this.f162e;
                Dialog dialog = this.f163i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM1792c, 10));
                Iterator it = listM1792c.iterator();
                while (it.hasNext()) {
                    arrayList.add(new b(c0055z, dialog, it.next()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: A4.C$a$b */
        /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
        @Metadata(m34208d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"A4/C$a$b", "LN4/E;", "value", "<init>", "(LA4/z;Ly4/b;Ljava/lang/Object;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends C1337E {

            /* JADX INFO: renamed from: A4.C$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
            @Metadata(m34208d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\u00060\u0001R\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0007\u001a\u00060\u0005R\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"T", "LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10832a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C0055z<T> f164e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ T f165i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Dialog f166j;

                /* JADX INFO: renamed from: A4.C$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C10833a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C0055z<T> f167e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ T f168i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ RecyclerAdapter.b f169j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Dialog f170k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C10833a(C0055z<T> c0055z, T t10, RecyclerAdapter.b bVar, Dialog dialog) {
                        super(1);
                        this.f167e = c0055z;
                        this.f168i = t10;
                        this.f169j = bVar;
                        this.f170k = dialog;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m144a(boolean z9) {
                        this.f167e.m211d().m1795f(this.f168i);
                        this.f169j.m8644q();
                        this.f167e.m211d().m1794e().mo40893invoke(this.f168i, this.f170k);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m144a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10832a(C0055z<T> c0055z, T t10, Dialog dialog) {
                    super(3);
                    this.f164e = c0055z;
                    this.f165i = t10;
                    this.f166j = dialog;
                }

                /* JADX INFO: renamed from: a */
                public final void m143a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b assistant) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(assistant, "assistant");
                    this.f164e.m211d().m1790a().mo40893invoke(view, this.f165i);
                    view.m24380v(Intrinsics3.m34262b(this.f165i, this.f164e.m211d().m1793d()), new C10833a(this.f164e, this.f165i, assistant, this.f166j));
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                    m143a(aVar, constructRTI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C0055z<T> this_inflate, Dialog dialogInterface, T t10) {
                super(this_inflate.m211d().getHolderLayout(), new C10832a(this_inflate, t10, dialogInterface), null, null, null, false, 60, null);
                Intrinsics3.m34267g(this_inflate, "$this_inflate");
                Intrinsics3.m34267g(dialogInterface, "$dialogInterface");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0055z<T> c0055z, Dialog dialog) {
            super(1);
            this.f160e = c0055z;
            this.f161i = dialog;
        }

        /* JADX INFO: renamed from: a */
        public final void m142a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new C10831a(this.f160e, this.f161i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m142a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: A4.C$b */
    /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Landroidx/recyclerview/widget/RecyclerView;", "a", "()Landroidx/recyclerview/widget/RecyclerView;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<RecyclerView> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewGroup f171e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup viewGroup) {
            super(0);
            this.f171e = viewGroup;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RecyclerView invoke() {
            return new RecyclerView(this.f171e.getContext(), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChoiceDialogInflater(Context context) {
        super(DialogType.SingleChoice, context);
        Intrinsics3.m34267g(context, "context");
        this.layoutId = C8500g.f33297w;
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: b */
    public void mo135b() {
        if (getTitleInfo() != null) {
            m205x(getMessageInfo(), getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33059B0);
            m205x(this.recyclerViewInfo, getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33063D0);
        } else if (getMessageInfo() != null) {
            m205x(this.recyclerViewInfo, getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33063D0);
        }
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: c */
    public void mo136c() {
        m190e().add(new ViewContainers(getTitleInfo(), getMessageInfo(), this.recyclerViewInfo));
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: t */
    public void mo138t(ViewGroup rootView, Dialog dialogInterface, InterfaceC10177a<Unit> dismissWithAnimation, InterfaceC10177a<Unit> dismissImmediately) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialogInterface, "dialogInterface");
        Intrinsics3.m34267g(dismissWithAnimation, "dismissWithAnimation");
        Intrinsics3.m34267g(dismissImmediately, "dismissImmediately");
        for (ViewContainers2 viewContainers2 : m190e()) {
            for (AbstractC0029F abstractC0029F : viewContainers2.m149b()) {
                if (abstractC0029F instanceof C0027D) {
                    m202s((C0027D) abstractC0029F, rootView, viewContainers2.getContainerId());
                } else if (abstractC0029F instanceof C0053x) {
                    m201r((C0053x) abstractC0029F, rootView, viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0029F instanceof C0055z) {
                    m140y((C0055z) abstractC0029F, rootView, viewContainers2.getContainerId(), dialogInterface);
                } else {
                    DialogInflater.m188h().warn("Unknown element type " + abstractC0029F.getType());
                }
            }
        }
        DialogViewExtensions.m40412m(rootView);
        DialogViewExtensions.m40402c(rootView, dismissImmediately);
        View viewFindViewById = rootView.findViewById(C8499f.f33244x);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        DialogViewExtensions.m40410k((ViewGroup) viewFindViewById, getRounded());
        ViewParent parent = rootView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            DialogViewExtensions.m40408i(viewGroup, getCancelableOnTouchOutside(), dismissWithAnimation);
        }
    }

    /* JADX INFO: renamed from: y */
    public final <T> void m140y(C0055z<T> c0055z, ViewGroup viewGroup, int i10, Dialog dialog) {
        RecyclerView recyclerView = (RecyclerView) DialogViewExtensions.m40405f(viewGroup, i10, new b(viewGroup));
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        DialogViewExtensions.m40406g(recyclerView, c0055z.getTopMargin());
        LinearRecyclerPackager2.m8586d(recyclerView, null, new a(c0055z, dialog), 2, null);
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo139v(SettingsBundle3<?> settingsBundle) {
        Intrinsics3.m34267g(settingsBundle, "settingsBundle");
        this.recyclerViewInfo = new C0055z<>(settingsBundle.m1360k());
    }
}
