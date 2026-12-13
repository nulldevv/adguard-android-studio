package p557N4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.H, reason: use source file name */
/* JADX INFO: compiled from: DividerHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u001c\u0010\b\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\n\u0010\u000bR:\u0010\u0011\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u000bR,\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\f\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"LN4/H;", "", "<init>", "()V", "Lkotlin/Function2;", "LN4/S;", "", "", "lambda", "Le7/E;", "e", "(Lkotlin/jvm/functions/Function2;)V", "a", "Lkotlin/jvm/functions/Function2;", "b", "()Lkotlin/jvm/functions/Function2;", "setHideIfLambda", "hideIfLambda", "LN4/d;", "LN4/d;", DateTokenConverter.CONVERTER_KEY, "()LN4/d;", "setHideUnderTypes", "(LN4/d;)V", "hideUnderTypes", "c", "setHideOnTypes", "hideOnTypes", "LN4/c;", "LN4/c;", "()LN4/c;", "setHideBetweenTypes", "(LN4/c;)V", "hideBetweenTypes", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DividerHandlers {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function2<? super AbstractC1350S<?>, ? super Integer, Boolean> hideIfLambda;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Holders2<AbstractC1350S<?>> hideUnderTypes = new Holders2<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Holders2<AbstractC1350S<?>> hideOnTypes = new Holders2<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Holders hideBetweenTypes = new Holders();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Holders getHideBetweenTypes() {
        return this.hideBetweenTypes;
    }

    /* JADX INFO: renamed from: b */
    public final Function2<AbstractC1350S<?>, Integer, Boolean> m8575b() {
        return this.hideIfLambda;
    }

    /* JADX INFO: renamed from: c */
    public final Holders2<AbstractC1350S<?>> m8576c() {
        return this.hideOnTypes;
    }

    /* JADX INFO: renamed from: d */
    public final Holders2<AbstractC1350S<?>> m8577d() {
        return this.hideUnderTypes;
    }

    /* JADX INFO: renamed from: e */
    public final void m8578e(Function2<? super AbstractC1350S<?>, ? super Integer, Boolean> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.hideIfLambda = lambda;
    }
}
