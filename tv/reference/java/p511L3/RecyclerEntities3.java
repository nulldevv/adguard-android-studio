package p511L3;

import android.view.View;
import androidx.annotation.LayoutRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p376m6.Unit;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L3.p, reason: use source file name */
/* JADX INFO: compiled from: RecyclerEntities.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0085\u0001\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012&\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R7\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001a\u0010\"R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u0016\u0010\"R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m19802d2 = {"LL3/p;", "T", "", "", "itemLayoutId", "Lkotlin/Function3;", "LL3/v$a;", "LL3/v;", "Landroid/view/View;", "LL3/n$b;", "LL3/n;", "Lm6/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "isVisibleForTalkBack", "<init>", "(ILB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "a", "I", "e", "()I", "b", "LB6/o;", "c", "()LB6/o;", "LB6/a;", DateTokenConverter.CONVERTER_KEY, "()LB6/a;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "f", "Z", "()Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class RecyclerEntities3<T extends RecyclerEntities3<T>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int itemLayoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> bindViewHolder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<T> copy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<T, Boolean> areItemsTheSame;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<T, Boolean> areContentsTheSame;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isVisibleForTalkBack;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerEntities3(@LayoutRes int i9, InterfaceC0121o<? super UniversalViewHolder.a, ? super View, ? super RecyclerAdapter.b, Unit> bindViewHolder, InterfaceC0107a<? extends T> interfaceC0107a, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function2, boolean z9) {
        Intrinsics.m19859f(bindViewHolder, "bindViewHolder");
        this.itemLayoutId = i9;
        this.bindViewHolder = bindViewHolder;
        this.copy = interfaceC0107a;
        this.areItemsTheSame = function1;
        this.areContentsTheSame = function2;
        this.isVisibleForTalkBack = z9;
    }

    /* JADX INFO: renamed from: a */
    public final Function1<T, Boolean> m3583a() {
        return this.areContentsTheSame;
    }

    /* JADX INFO: renamed from: b */
    public final Function1<T, Boolean> m3584b() {
        return this.areItemsTheSame;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> m3585c() {
        return this.bindViewHolder;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC0107a<T> m3586d() {
        return this.copy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getItemLayoutId() {
        return this.itemLayoutId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsVisibleForTalkBack() {
        return this.isVisibleForTalkBack;
    }

    public /* synthetic */ RecyclerEntities3(int i9, InterfaceC0121o interfaceC0121o, InterfaceC0107a interfaceC0107a, Function1 function1, Function1 function2, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, interfaceC0121o, (i10 & 4) != 0 ? null : interfaceC0107a, (i10 & 8) != 0 ? null : function1, (i10 & 16) != 0 ? null : function2, (i10 & 32) != 0 ? true : z9);
    }
}
