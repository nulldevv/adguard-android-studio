package com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a, reason: use source file name */
/* JADX INFO: compiled from: RecyclerLayoutManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R>\u0010\u0010\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\t8&@&X¦\u000e¢\u0006\u0012\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR>\u0010\u0014\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\t8&@&X¦\u000e¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\r¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "", "Lkotlin/Function0;", "Le7/E;", "listener", "a", "(Lt7/a;)V", "b", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "setOnAttachedToWindowListeners", "(Ljava/util/ArrayList;)V", "getOnAttachedToWindowListeners$annotations", "()V", "onAttachedToWindowListeners", DateTokenConverter.CONVERTER_KEY, "setOnDetachedFromWindowListeners", "getOnDetachedFromWindowListeners$annotations", "onDetachedFromWindowListeners", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface RecyclerLayoutManager {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a$a */
    /* JADX INFO: compiled from: RecyclerLayoutManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m23956a(RecyclerLayoutManager recyclerLayoutManager, InterfaceC10177a<Unit> listener) {
            Intrinsics3.m34267g(listener, "listener");
            recyclerLayoutManager.mo23942c().add(listener);
        }

        /* JADX INFO: renamed from: b */
        public static void m23957b(RecyclerLayoutManager recyclerLayoutManager, InterfaceC10177a<Unit> listener) {
            Intrinsics3.m34267g(listener, "listener");
            recyclerLayoutManager.mo23943d().add(listener);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo23940a(InterfaceC10177a<Unit> listener);

    /* JADX INFO: renamed from: b */
    void mo23941b(InterfaceC10177a<Unit> listener);

    /* JADX INFO: renamed from: c */
    ArrayList<InterfaceC10177a<Unit>> mo23942c();

    /* JADX INFO: renamed from: d */
    ArrayList<InterfaceC10177a<Unit>> mo23943d();
}
