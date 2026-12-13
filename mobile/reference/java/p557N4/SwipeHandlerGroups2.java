package p557N4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.k, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlerGroups.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LN4/k;", "LN4/b0;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "LN4/a0;", "Le7/E;", "action", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeHandlerGroups2 extends SwipeHandlerGroups {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeHandlerGroups2(Context context) {
        super(context);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m8798d(Function1<? super SwipeHandlers3, Unit> action) {
        Intrinsics3.m34267g(action, "action");
        Iterator<T> it = m8757b().iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }
}
