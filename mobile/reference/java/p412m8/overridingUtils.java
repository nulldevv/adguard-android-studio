package p412m8;

import java.util.Collection;
import java.util.LinkedList;
import p000A.EventUserAgent;
import p098J7.CallableDescriptor;
import p109K8.SmartSet;
import p323e7.Unit;
import p334f7._Collections;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m8.n, reason: use source file name */
/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class overridingUtils {

    /* JADX INFO: Add missing generic type declarations: [H] */
    /* JADX INFO: renamed from: m8.n$a */
    /* JADX INFO: compiled from: overridingUtils.kt */
    public static final class a<H> extends Lambda implements Function1<H, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SmartSet<H> f37472e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SmartSet<H> smartSet) {
            super(1);
            this.f37472e = smartSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(H h10) {
            SmartSet<H> smartSet = this.f37472e;
            Intrinsics3.m34264d(h10);
            smartSet.add(h10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <H> Collection<H> m35274a(Collection<? extends H> collection, Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Intrinsics3.m34267g(collection, "<this>");
        Intrinsics3.m34267g(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetM7265a = SmartSet.f6169j.m7265a();
        while (!linkedList.isEmpty()) {
            Object objM28214l0 = _Collections.m28214l0(linkedList);
            SmartSet smartSetM7265a2 = SmartSet.f6169j.m7265a();
            Collection<EventUserAgent> collectionM35244q = OverridingUtil.m35244q(objM28214l0, linkedList, descriptorByHandle, new a(smartSetM7265a2));
            Intrinsics3.m34266f(collectionM35244q, "extractMembersOverridableInBothWays(...)");
            if (collectionM35244q.size() == 1 && smartSetM7265a2.isEmpty()) {
                Object objM28178L0 = _Collections.m28178L0(collectionM35244q);
                Intrinsics3.m34266f(objM28178L0, "single(...)");
                smartSetM7265a.add(objM28178L0);
            } else {
                EventUserAgent eventUserAgent = (Object) OverridingUtil.m35229L(collectionM35244q, descriptorByHandle);
                Intrinsics3.m34266f(eventUserAgent, "selectMostSpecificMember(...)");
                CallableDescriptor callableDescriptorInvoke = descriptorByHandle.invoke(eventUserAgent);
                for (EventUserAgent eventUserAgent2 : collectionM35244q) {
                    Intrinsics3.m34264d(eventUserAgent2);
                    if (!OverridingUtil.m35222B(callableDescriptorInvoke, descriptorByHandle.invoke(eventUserAgent2))) {
                        smartSetM7265a2.add(eventUserAgent2);
                    }
                }
                if (!smartSetM7265a2.isEmpty()) {
                    smartSetM7265a.addAll(smartSetM7265a2);
                }
                smartSetM7265a.add(eventUserAgent);
            }
        }
        return smartSetM7265a;
    }
}
