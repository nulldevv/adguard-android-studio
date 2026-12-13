package p457u7;

import java.util.Collection;
import java.util.LinkedList;
import p000A.ExtensionMeta;
import p160R6.CallableDescriptor;
import p170S7.SmartSet;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u7.n, reason: use source file name */
/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class overridingUtils {

    /* JADX INFO: Add missing generic type declarations: [H] */
    /* JADX INFO: renamed from: u7.n$a */
    /* JADX INFO: compiled from: overridingUtils.kt */
    public static final class a<H> extends Lambda implements Function1<H, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SmartSet<H> f21046e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SmartSet<H> smartSet) {
            super(1);
            this.f21046e = smartSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(H h9) {
            SmartSet<H> smartSet = this.f21046e;
            Intrinsics.m19856c(h9);
            smartSet.add(h9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <H> Collection<H> m25401a(Collection<? extends H> collection, Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Intrinsics.m19859f(collection, "<this>");
        Intrinsics.m19859f(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetM6191a = SmartSet.f5378j.m6191a();
        while (!linkedList.isEmpty()) {
            Object objM21923m0 = _Collections.m21923m0(linkedList);
            SmartSet smartSetM6191a2 = SmartSet.f5378j.m6191a();
            Collection<ExtensionMeta> collectionM25371q = OverridingUtil.m25371q(objM21923m0, linkedList, descriptorByHandle, new a(smartSetM6191a2));
            Intrinsics.m19858e(collectionM25371q, "extractMembersOverridableInBothWays(...)");
            if (collectionM25371q.size() == 1 && smartSetM6191a2.isEmpty()) {
                Object objM21886L0 = _Collections.m21886L0(collectionM25371q);
                Intrinsics.m19858e(objM21886L0, "single(...)");
                smartSetM6191a.add(objM21886L0);
            } else {
                ExtensionMeta extensionMeta = (Object) OverridingUtil.m25356L(collectionM25371q, descriptorByHandle);
                Intrinsics.m19858e(extensionMeta, "selectMostSpecificMember(...)");
                CallableDescriptor callableDescriptorInvoke = descriptorByHandle.invoke(extensionMeta);
                for (ExtensionMeta extensionMeta2 : collectionM25371q) {
                    Intrinsics.m19856c(extensionMeta2);
                    if (!OverridingUtil.m25349B(callableDescriptorInvoke, descriptorByHandle.invoke(extensionMeta2))) {
                        smartSetM6191a2.add(extensionMeta2);
                    }
                }
                if (!smartSetM6191a2.isEmpty()) {
                    smartSetM6191a.addAll(smartSetM6191a2);
                }
                smartSetM6191a.add(extensionMeta);
            }
        }
        return smartSetM6191a;
    }
}
