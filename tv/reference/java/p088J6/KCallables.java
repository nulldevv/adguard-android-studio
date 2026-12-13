package p088J6;

import java.util.ArrayList;
import java.util.List;
import p079I6.KCallable;
import p079I6.KParameter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J6.c, reason: use source file name */
/* JADX INFO: compiled from: KCallables.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\"$\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"$\u0010\t\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0005\u001a\u0004\b\u0007\u0010\u0003\"(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\n*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0005\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m19802d2 = {"LI6/c;", "LI6/j;", "b", "(LI6/c;)LI6/j;", "getInstanceParameter$annotations", "(LI6/c;)V", "instanceParameter", "a", "getExtensionReceiverParameter$annotations", "extensionReceiverParameter", "", "c", "(LI6/c;)Ljava/util/List;", "getValueParameters$annotations", "valueParameters", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KCallables {
    /* JADX INFO: renamed from: a */
    public static final KParameter m2948a(KCallable<?> kCallable) {
        Intrinsics.m19859f(kCallable, "<this>");
        Object obj = null;
        boolean z9 = false;
        Object obj2 = null;
        for (Object obj3 : kCallable.getParameters()) {
            if (((KParameter) obj3).mo2457j() == KParameter.a.EXTENSION_RECEIVER) {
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
    public static final KParameter m2949b(KCallable<?> kCallable) {
        Intrinsics.m19859f(kCallable, "<this>");
        Object obj = null;
        boolean z9 = false;
        Object obj2 = null;
        for (Object obj3 : kCallable.getParameters()) {
            if (((KParameter) obj3).mo2457j() == KParameter.a.INSTANCE) {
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
    public static final List<KParameter> m2950c(KCallable<?> kCallable) {
        Intrinsics.m19859f(kCallable, "<this>");
        List<KParameter> parameters = kCallable.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((KParameter) obj).mo2457j() == KParameter.a.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
