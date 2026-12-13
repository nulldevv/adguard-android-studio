package p209U8;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U8.p, reason: use source file name */
/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0005\u0010\u0007*\f\b\u0002\u0010\u000b\"\u00020\u00012\u00020\u0001¨\u0006\f"}, m34209d2 = {"", "LU8/q;", "Lkotlinx/coroutines/internal/Node;", "b", "(Ljava/lang/Object;)LU8/q;", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "getCONDITION_FALSE$annotations", "()V", "CONDITION_FALSE", "Node", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class LockFreeLinkedList2 {

    /* JADX INFO: renamed from: a */
    public static final Object f10529a = new Symbol("CONDITION_FALSE");

    /* JADX INFO: renamed from: a */
    public static final Object m11976a() {
        return f10529a;
    }

    /* JADX INFO: renamed from: b */
    public static final LockFreeLinkedList3 m11977b(Object obj) {
        LockFreeLinkedList3 lockFreeLinkedList3;
        LockFreeLinkedList4 lockFreeLinkedList4 = obj instanceof LockFreeLinkedList4 ? (LockFreeLinkedList4) obj : null;
        if (lockFreeLinkedList4 != null && (lockFreeLinkedList3 = lockFreeLinkedList4.ch.qos.logback.core.joran.action.ActionConst.REF_ATTRIBUTE java.lang.String) != null) {
            return lockFreeLinkedList3;
        }
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (LockFreeLinkedList3) obj;
    }
}
