package com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a, reason: use source file name */
/* JADX INFO: compiled from: RecyclerLayoutManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R>\u0010\u0010\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\t8&@&X¦\u000e¢\u0006\u0012\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR>\u0010\u0014\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\t8&@&X¦\u000e¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\r¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "", "Lkotlin/Function0;", "Lm6/E;", "listener", "a", "(LB6/a;)V", "b", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "setOnAttachedToWindowListeners", "(Ljava/util/ArrayList;)V", "getOnAttachedToWindowListeners$annotations", "()V", "onAttachedToWindowListeners", DateTokenConverter.CONVERTER_KEY, "setOnDetachedFromWindowListeners", "getOnDetachedFromWindowListeners$annotations", "onDetachedFromWindowListeners", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface RecyclerLayoutManager {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a$a */
    /* JADX INFO: compiled from: RecyclerLayoutManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m12021a(RecyclerLayoutManager recyclerLayoutManager, InterfaceC0107a<Unit> listener) {
            Intrinsics.m19859f(listener, "listener");
            recyclerLayoutManager.mo12007c().add(listener);
        }

        /* JADX INFO: renamed from: b */
        public static void m12022b(RecyclerLayoutManager recyclerLayoutManager, InterfaceC0107a<Unit> listener) {
            Intrinsics.m19859f(listener, "listener");
            recyclerLayoutManager.mo12008d().add(listener);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo12005a(InterfaceC0107a<Unit> listener);

    /* JADX INFO: renamed from: b */
    void mo12006b(InterfaceC0107a<Unit> listener);

    /* JADX INFO: renamed from: c */
    ArrayList<InterfaceC0107a<Unit>> mo12007c();

    /* JADX INFO: renamed from: d */
    ArrayList<InterfaceC0107a<Unit>> mo12008d();
}
