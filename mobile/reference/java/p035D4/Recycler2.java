package p035D4;

import androidx.annotation.LayoutRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.List;
import p323e7.Unit;
import p539y4.Dialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D4.p, reason: use source file name */
/* JADX INFO: compiled from: Recycler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B]\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R,\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018R,\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R$\u0010\r\u001a\u0004\u0018\u00018\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"LD4/p;", "T", "", "", "holderLayout", "", "list", "Lkotlin/Function2;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "Le7/E;", "binder", "Ly4/b;", "selector", "selected", "<init>", "(ILjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V", "a", "I", "b", "()I", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/lang/Object;", "()Ljava/lang/Object;", "f", "(Ljava/lang/Object;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Recycler2<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int holderLayout;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<T> list;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function2<ConstructRTI, T, Unit> binder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function2<T, Dialog, Unit> selector;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public T selected;

    /* JADX WARN: Multi-variable type inference failed */
    public Recycler2(@LayoutRes int i10, List<? extends T> list, Function2<? super ConstructRTI, ? super T, Unit> binder, Function2<? super T, ? super Dialog, Unit> selector, T t10) {
        Intrinsics3.m34267g(list, "list");
        Intrinsics3.m34267g(binder, "binder");
        Intrinsics3.m34267g(selector, "selector");
        this.holderLayout = i10;
        this.list = list;
        this.binder = binder;
        this.selector = selector;
        this.selected = t10;
    }

    /* JADX INFO: renamed from: a */
    public final Function2<ConstructRTI, T, Unit> m1790a() {
        return this.binder;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHolderLayout() {
        return this.holderLayout;
    }

    /* JADX INFO: renamed from: c */
    public final List<T> m1792c() {
        return this.list;
    }

    /* JADX INFO: renamed from: d */
    public final T m1793d() {
        return this.selected;
    }

    /* JADX INFO: renamed from: e */
    public final Function2<T, Dialog, Unit> m1794e() {
        return this.selector;
    }

    /* JADX INFO: renamed from: f */
    public final void m1795f(T t10) {
        this.selected = t10;
    }
}
