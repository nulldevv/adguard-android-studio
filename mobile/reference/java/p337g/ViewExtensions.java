package p337g;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import p266a5.Snack;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: g.t, reason: use source file name */
/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Landroid/view/View;", "", "messageId", "actionId", "errorId", "Le7/E;", "e", "(Landroid/view/View;III)V", "clickLimit", "Lkotlin/Function0;", "payload", "b", "(Landroid/view/View;ILt7/a;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ViewExtensions {

    /* JADX INFO: renamed from: g.t$a */
    /* JADX INFO: compiled from: ViewExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f32025e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f32026i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, int i10) {
            super(1);
            this.f32025e = view;
            this.f32026i = i10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m28770a(View it) {
            Intrinsics3.m34267g(it, "it");
            try {
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = this.f32025e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                navigation2.m29057z(context);
            } catch (ActivityNotFoundException unused) {
                ((Snack) new Snack(this.f32025e).m14362r(this.f32026i)).m14369y();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m28770a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m28766b(View view, final int i10, final InterfaceC10177a<Unit> payload) {
        Intrinsics3.m34267g(view, "<this>");
        Intrinsics3.m34267g(payload, "payload");
        final Ref2 ref2 = new Ref2();
        view.setOnClickListener(new View.OnClickListener() { // from class: g.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewExtensions.m28768d(ref2, i10, payload, view2);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m28767c(View view, int i10, InterfaceC10177a interfaceC10177a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 7;
        }
        m28766b(view, i10, interfaceC10177a);
    }

    /* JADX INFO: renamed from: d */
    public static final void m28768d(Ref2 counter, int i10, InterfaceC10177a payload, View view) {
        Intrinsics3.m34267g(counter, "$counter");
        Intrinsics3.m34267g(payload, "$payload");
        int i11 = counter.f36705e + 1;
        counter.f36705e = i11;
        if (i11 >= i10) {
            payload.invoke();
            counter.f36705e = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final void m28769e(View view, @StringRes int i10, @StringRes int i11, @StringRes int i12) {
        Intrinsics3.m34267g(view, "<this>");
        ((Snack) new Snack(view).m14362r(i10)).m14378D(i11, new a(view, i12)).m14369y();
    }
}
