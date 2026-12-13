package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import p323e7.Result2;
import p323e7.Result3;
import p334f7.ArrayDeque;
import p334f7.MutableCollections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p569l3.C9487c;

/* JADX INFO: renamed from: m3.G */
/* JADX INFO: compiled from: ReportedFailures.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"", "failure", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "b", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "", "c", "(Ljava/lang/Throwable;)Z", "", "", "e", "(Ljava/lang/Throwable;)Ljava/util/List;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C9570G {
    /* JADX INFO: renamed from: b */
    public static final Throwable m34940b(Throwable failure) {
        Intrinsics3.m34267g(failure, "failure");
        return new C9568E(failure);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m34941c(Throwable th) {
        Object objM27668a;
        boolean z9;
        Intrinsics3.m34267g(th, "<this>");
        try {
            Result2.Companion companion = Result2.INSTANCE;
            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            while (true) {
                z9 = false;
                if (th != null && setNewSetFromMap.add(th)) {
                    Throwable[] suppressed = th.getSuppressed();
                    Intrinsics3.m34266f(suppressed, "getSuppressed(...)");
                    if (!(suppressed.length == 0)) {
                        break;
                    }
                    if (th instanceof C9568E) {
                        if (!((C9568E) th).m34936a()) {
                            z9 = true;
                            break;
                        }
                        break;
                    }
                    th = th.getCause();
                } else {
                    break;
                }
            }
            objM27668a = Result2.m27668a(Boolean.valueOf(z9));
        } catch (Throwable th2) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result2.m27670c(objM27668a)) {
            objM27668a = bool;
        }
        return ((Boolean) objM27668a).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final void m34942d(Throwable failure) {
        Intrinsics3.m34267g(failure, "failure");
        if (m34941c(failure)) {
            return;
        }
        C9487c.m34354d(failure);
    }

    /* JADX INFO: renamed from: e */
    public static final List<Integer> m34943e(Throwable th) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(th);
        while (!arrayDeque.isEmpty()) {
            Throwable th2 = (Throwable) arrayDeque.removeLast();
            if (setNewSetFromMap.add(th2)) {
                Throwable[] suppressed = th2.getSuppressed();
                arrayList.add(Integer.valueOf(suppressed.length));
                Throwable cause = th2.getCause();
                if (cause != null) {
                    arrayDeque.add(cause);
                }
                Intrinsics3.m34264d(suppressed);
                MutableCollections.m28641D(arrayDeque, suppressed);
            }
        }
        return arrayList;
    }
}
