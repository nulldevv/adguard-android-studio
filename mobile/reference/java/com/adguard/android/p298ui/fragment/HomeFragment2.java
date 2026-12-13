package com.adguard.android.p298ui.fragment;

import androidx.p562lifecycle.Observer;
import com.adguard.android.model.Card;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.adguard.android.ui.fragment.b, reason: use source file name */
/* JADX INFO: compiled from: HomeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/model/Card;", "", "hidden", "Lz/d;", "a", "(Lcom/adguard/android/model/Card;Z)Lz/d;", "Lkotlin/Function2;", "Lz/e;", "Le7/E;", "sendPageView", "Lkotlin/Function0;", "b", "(Lkotlin/jvm/functions/Function2;)Lt7/a;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HomeFragment2 {

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.b$a */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref f17043e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2<EventRefererPage, EventRefererPage, Unit> f17044i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Ref ref, Function2<? super EventRefererPage, ? super EventRefererPage, Unit> function2) {
            super(0);
            this.f17043e = ref;
            this.f17044i = function2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f17043e.f36704e) {
                return;
            }
            this.f17044i.mo40893invoke(EventRefererPage.EnableNotificationsModal, EventRefererPage.HomeScreen);
            this.f17043e.f36704e = true;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.b$b */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17045a;

        public b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17045a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17045a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17045a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EventName2 m18121a(Card card, boolean z9) {
        Intrinsics3.m34267g(card, "<this>");
        if (card != Card.MorePrivacyTools) {
            return null;
        }
        return z9 ? EventName2.HideCrossPromoStoryClick : EventName2.CrossPromoStoryClick;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10177a<Unit> m18122b(Function2<? super EventRefererPage, ? super EventRefererPage, Unit> sendPageView) {
        Intrinsics3.m34267g(sendPageView, "sendPageView");
        return new a(new Ref(), sendPageView);
    }
}
