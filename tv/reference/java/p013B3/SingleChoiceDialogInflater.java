package p013B3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p016B6.InterfaceC0107a;
import p362l2.C6505e;
import p362l2.C6506f;
import p376m6.Unit;
import p503z3.Dialog;
import p503z3.DialogType;
import p503z3.DialogViewExtensions;
import p511L3.LinearRecyclerPackager;
import p511L3.LinearRecyclerPackager2;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B3.u, reason: use source file name */
/* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0015\u001a\u00020\f\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m19802d2 = {"LB3/u;", "LB3/n;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Lz3/b;", "dialogInterface", "Lkotlin/Function0;", "Lm6/E;", "dismissWithAnimation", "dismissImmediately", "o", "(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V", "T", "LB3/s;", "", "containerId", "q", "(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V", "j", "I", "f", "()I", "layoutId", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SingleChoiceDialogInflater extends DialogInflater<Object> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: B3.u$a */
    /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C0091s<T> f263e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Dialog f264i;

        /* JADX INFO: renamed from: B3.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7653a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0091s<T> f265e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Dialog f266i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7653a(C0091s<T> c0091s, Dialog dialog) {
                super(1);
                this.f265e = c0091s;
                this.f266i = dialog;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                this.f265e.m339c();
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0091s<T> c0091s, Dialog dialog) {
            super(1);
            this.f263e = c0091s;
            this.f264i = dialog;
        }

        /* JADX INFO: renamed from: a */
        public final void m352a(LinearRecyclerPackager linearRecycler) {
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new C7653a(this.f263e, this.f264i));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m352a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: B3.u$b */
    /* JADX INFO: compiled from: SingleChoiceDialogInflater.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Landroidx/recyclerview/widget/RecyclerView;", "a", "()Landroidx/recyclerview/widget/RecyclerView;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<RecyclerView> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewGroup f267e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup viewGroup) {
            super(0);
            this.f267e = viewGroup;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RecyclerView invoke() {
            return new RecyclerView(this.f267e.getContext(), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChoiceDialogInflater(Context context) {
        super(DialogType.SingleChoice, context);
        Intrinsics.m19859f(context, "context");
        this.layoutId = C6506f.f17080h;
    }

    @Override // p013B3.DialogInflater
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // p013B3.DialogInflater
    /* JADX INFO: renamed from: o */
    public void mo309o(ViewGroup rootView, Dialog dialogInterface, InterfaceC0107a<Unit> dismissWithAnimation, InterfaceC0107a<Unit> dismissImmediately) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialogInterface, "dialogInterface");
        Intrinsics.m19859f(dismissWithAnimation, "dismissWithAnimation");
        Intrinsics.m19859f(dismissImmediately, "dismissImmediately");
        for (ViewContainers2 viewContainers2 : m323c()) {
            for (AbstractC0096x abstractC0096x : viewContainers2.m357b()) {
                if (abstractC0096x instanceof C0094v) {
                    m332n((C0094v) abstractC0096x, rootView, viewContainers2.getContainerId());
                } else if (abstractC0096x instanceof C0089q) {
                    m331m((C0089q) abstractC0096x, rootView, viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0096x instanceof C0091s) {
                    m351q((C0091s) abstractC0096x, rootView, viewContainers2.getContainerId(), dialogInterface);
                } else {
                    DialogInflater.m321e().warn("Unknown element type " + abstractC0096x.getType());
                }
            }
        }
        DialogViewExtensions.m26358m(rootView);
        DialogViewExtensions.m26348c(rootView, dismissImmediately);
        View viewFindViewById = rootView.findViewById(C6505e.f17058x);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        DialogViewExtensions.m26356k((ViewGroup) viewFindViewById, getRounded());
        ViewParent parent = rootView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            DialogViewExtensions.m26354i(viewGroup, getCancelableOnTouchOutside(), dismissWithAnimation);
        }
    }

    /* JADX INFO: renamed from: q */
    public final <T> void m351q(C0091s<T> c0091s, ViewGroup viewGroup, int i9, Dialog dialog) {
        RecyclerView recyclerView = (RecyclerView) DialogViewExtensions.m26351f(viewGroup, i9, new b(viewGroup));
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        DialogViewExtensions.m26352g(recyclerView, c0091s.getTopMargin());
        LinearRecyclerPackager2.m3555b(recyclerView, null, new a(c0091s, dialog), 2, null);
    }
}
