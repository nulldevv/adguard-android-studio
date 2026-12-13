package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import p376m6.Result2;
import p376m6.Result3;
import p386n6.ArrayDeque;
import p386n6.MutableCollections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p523o2.C6785c;

/* JADX INFO: renamed from: p2.F */
/* JADX INFO: compiled from: ReportedFailures.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"", "failure", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "b", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "", "c", "(Ljava/lang/Throwable;)Z", "", "", "e", "(Ljava/lang/Throwable;)Ljava/util/List;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C6849F {
    /* JADX INFO: renamed from: b */
    public static final Throwable m22959b(Throwable failure) {
        Intrinsics.m19859f(failure, "failure");
        return new C6847D(failure);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m22960c(Throwable th) {
        Object objM21612a;
        boolean z9;
        Intrinsics.m19859f(th, "<this>");
        try {
            Result2.Companion companion = Result2.INSTANCE;
            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            while (true) {
                z9 = false;
                if (th != null && setNewSetFromMap.add(th)) {
                    Throwable[] suppressed = th.getSuppressed();
                    Intrinsics.m19858e(suppressed, "getSuppressed(...)");
                    if (!(suppressed.length == 0)) {
                        break;
                    }
                    if (th instanceof C6847D) {
                        if (!((C6847D) th).m22955a()) {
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
            objM21612a = Result2.m21612a(Boolean.valueOf(z9));
        } catch (Throwable th2) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result2.m21614c(objM21612a)) {
            objM21612a = bool;
        }
        return ((Boolean) objM21612a).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final void m22961d(Throwable failure) {
        Intrinsics.m19859f(failure, "failure");
        if (m22960c(failure)) {
            return;
        }
        C6785c.m22533d(failure);
    }

    /* JADX INFO: renamed from: e */
    public static final List<Integer> m22962e(Throwable th) {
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
                Intrinsics.m19856c(suppressed);
                MutableCollections.m22342D(arrayDeque, suppressed);
            }
        }
        return arrayList;
    }
}
