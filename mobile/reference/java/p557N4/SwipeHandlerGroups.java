package p557N4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.b0, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlerGroups.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0010\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00168\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LN4/b0;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "LN4/Z;", "direction", "Lkotlin/Function1;", "LN4/c0;", "Le7/E;", "setUpSwipeToEditHandler", "a", "(LN4/Z;Lkotlin/jvm/functions/Function1;)V", "LN4/d0;", "setUpSwipeToRemoveHandler", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/util/ArrayList;", "LN4/a0;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "swipeHandlers", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SwipeHandlerGroups {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ArrayList<SwipeHandlers3> swipeHandlers;

    public SwipeHandlerGroups(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.swipeHandlers = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m8756a(SwipeHandlers2 direction, Function1<? super SwipeHandlers4, Unit> setUpSwipeToEditHandler) {
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(setUpSwipeToEditHandler, "setUpSwipeToEditHandler");
        ArrayList<SwipeHandlers3> arrayList = this.swipeHandlers;
        SwipeHandlers7 swipeHandlers7 = new SwipeHandlers7(direction, this.context);
        setUpSwipeToEditHandler.invoke(swipeHandlers7);
        arrayList.add(swipeHandlers7);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<SwipeHandlers3> m8757b() {
        return this.swipeHandlers;
    }

    /* JADX INFO: renamed from: c */
    public final void m8758c(SwipeHandlers2 direction, Function1<? super SwipeHandlers5, Unit> setUpSwipeToRemoveHandler) {
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(setUpSwipeToRemoveHandler, "setUpSwipeToRemoveHandler");
        ArrayList<SwipeHandlers3> arrayList = this.swipeHandlers;
        SwipeHandlers8 swipeHandlers8 = new SwipeHandlers8(direction, this.context);
        setUpSwipeToRemoveHandler.invoke(swipeHandlers8);
        arrayList.add(swipeHandlers8);
    }
}
