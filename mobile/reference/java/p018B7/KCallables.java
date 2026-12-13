package p018B7;

import java.util.ArrayList;
import java.util.List;
import p008A7.KCallable;
import p008A7.KParameter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B7.c, reason: use source file name */
/* JADX INFO: compiled from: KCallables.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\"$\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"$\u0010\t\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0005\u001a\u0004\b\u0007\u0010\u0003\"(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\n*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0005\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m34209d2 = {"LA7/c;", "LA7/j;", "b", "(LA7/c;)LA7/j;", "getInstanceParameter$annotations", "(LA7/c;)V", "instanceParameter", "a", "getExtensionReceiverParameter$annotations", "extensionReceiverParameter", "", "c", "(LA7/c;)Ljava/util/List;", "getValueParameters$annotations", "valueParameters", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KCallables {
    /* JADX INFO: renamed from: a */
    public static final KParameter m762a(KCallable<?> kCallable) {
        Intrinsics3.m34267g(kCallable, "<this>");
        Object obj = null;
        boolean z9 = false;
        Object obj2 = null;
        for (Object obj3 : kCallable.getParameters()) {
            if (((KParameter) obj3).mo225j() == KParameter.a.EXTENSION_RECEIVER) {
                if (z9) {
                    return (KParameter) obj;
                }
                z9 = true;
                obj2 = obj3;
            }
        }
        if (z9) {
            obj = obj2;
        }
        return (KParameter) obj;
    }

    /* JADX INFO: renamed from: b */
    public static final KParameter m763b(KCallable<?> kCallable) {
        Intrinsics3.m34267g(kCallable, "<this>");
        Object obj = null;
        boolean z9 = false;
        Object obj2 = null;
        for (Object obj3 : kCallable.getParameters()) {
            if (((KParameter) obj3).mo225j() == KParameter.a.INSTANCE) {
                if (z9) {
                    return (KParameter) obj;
                }
                z9 = true;
                obj2 = obj3;
            }
        }
        if (z9) {
            obj = obj2;
        }
        return (KParameter) obj;
    }

    /* JADX INFO: renamed from: c */
    public static final List<KParameter> m764c(KCallable<?> kCallable) {
        Intrinsics3.m34267g(kCallable, "<this>");
        List<KParameter> parameters = kCallable.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((KParameter) obj).mo225j() == KParameter.a.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
