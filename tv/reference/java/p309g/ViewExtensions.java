package p309g;

import android.view.View;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: g.l, reason: use source file name */
/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Landroid/view/View;", "", "clickLimit", "Lkotlin/Function0;", "Lm6/E;", "payload", "b", "(Landroid/view/View;ILB6/a;)V", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ViewExtensions {
    /* JADX INFO: renamed from: b */
    public static final void m15011b(View view, final int i9, final InterfaceC0107a<Unit> payload) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(payload, "payload");
        final Ref2 ref2 = new Ref2();
        view.setOnClickListener(new View.OnClickListener() { // from class: g.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewExtensions.m15013d(ref2, i9, payload, view2);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m15012c(View view, int i9, InterfaceC0107a interfaceC0107a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = 7;
        }
        m15011b(view, i9, interfaceC0107a);
    }

    /* JADX INFO: renamed from: d */
    public static final void m15013d(Ref2 counter, int i9, InterfaceC0107a payload, View view) {
        Intrinsics.m19859f(counter, "$counter");
        Intrinsics.m19859f(payload, "$payload");
        int i10 = counter.f16744e + 1;
        counter.f16744e = i10;
        if (i10 >= i9) {
            payload.invoke();
            counter.f16744e = 0;
        }
    }
}
