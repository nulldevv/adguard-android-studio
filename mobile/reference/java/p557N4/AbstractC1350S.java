package p557N4;

import android.view.View;
import androidx.annotation.LayoutRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.S */
/* JADX INFO: compiled from: RecyclerEntities.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0085\u0001\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012&\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R7\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001e\u0010$R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m34209d2 = {"LN4/S;", "T", "", "", "itemLayoutId", "Lkotlin/Function3;", "LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "LN4/P$b;", "LN4/P;", "Le7/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "isVisibleForTalkBack", "<init>", "(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "a", "I", "g", "()I", "b", "Lt7/o;", "e", "()Lt7/o;", "c", "Lt7/a;", "f", "()Lt7/a;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Z", "h", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC1350S<T extends AbstractC1350S<T>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int itemLayoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> bindViewHolder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<T> copy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<T, Boolean> areItemsTheSame;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<T, Boolean> areContentsTheSame;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isVisibleForTalkBack;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1350S(@LayoutRes int i10, InterfaceC10191o<? super UniversalViewHolder.a, ? super View, ? super RecyclerAdapter.b, Unit> bindViewHolder, InterfaceC10177a<? extends T> interfaceC10177a, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function2, boolean z9) {
        Intrinsics3.m34267g(bindViewHolder, "bindViewHolder");
        this.itemLayoutId = i10;
        this.bindViewHolder = bindViewHolder;
        this.copy = interfaceC10177a;
        this.areItemsTheSame = function1;
        this.areContentsTheSame = function2;
        this.isVisibleForTalkBack = z9;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<T, Boolean> m8659c() {
        return this.areContentsTheSame;
    }

    /* JADX INFO: renamed from: d */
    public final Function1<T, Boolean> m8660d() {
        return this.areItemsTheSame;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> m8661e() {
        return this.bindViewHolder;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC10177a<T> m8662f() {
        return this.copy;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getItemLayoutId() {
        return this.itemLayoutId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsVisibleForTalkBack() {
        return this.isVisibleForTalkBack;
    }

    public /* synthetic */ AbstractC1350S(int i10, InterfaceC10191o interfaceC10191o, InterfaceC10177a interfaceC10177a, Function1 function1, Function1 function2, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, interfaceC10191o, (i11 & 4) != 0 ? null : interfaceC10177a, (i11 & 8) != 0 ? null : function1, (i11 & 16) != 0 ? null : function2, (i11 & 32) != 0 ? true : z9);
    }
}
