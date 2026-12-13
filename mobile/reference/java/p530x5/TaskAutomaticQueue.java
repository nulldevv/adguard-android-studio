package p530x5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.List;
import p323e7.Unit;
import p334f7.MutableCollections;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: x5.t, reason: use source file name */
/* JADX INFO: compiled from: TaskAutomaticQueue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R.\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00040\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"Lx5/t;", "", "<init>", "()V", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "element", "c", "(Lkotlin/jvm/functions/Function1;)V", DateTokenConverter.CONVERTER_KEY, "b", "", "a", "Ljava/util/List;", "taskQueue", "", "Z", "inProgress", "Ljava/lang/Object;", "lock", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TaskAutomaticQueue {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean inProgress;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List<Function1<InterfaceC10177a<Unit>, Unit>> taskQueue = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object lock = new Object();

    /* JADX INFO: renamed from: x5.t$a */
    /* JADX INFO: compiled from: TaskAutomaticQueue.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TaskAutomaticQueue.this.m39954b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m39954b() {
        Function1 function1;
        synchronized (this.lock) {
            function1 = (Function1) MutableCollections.m28648K(this.taskQueue);
            if (function1 == null) {
                this.inProgress = false;
                function1 = null;
            }
        }
        if (function1 != null) {
            function1.invoke(new a());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m39955c(Function1<? super InterfaceC10177a<Unit>, Unit> element) {
        boolean z9;
        Intrinsics3.m34267g(element, "element");
        synchronized (this.lock) {
            this.taskQueue.add(element);
            if (this.inProgress) {
                z9 = false;
            } else {
                z9 = true;
                this.inProgress = true;
            }
        }
        if (z9) {
            m39954b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m39956d() {
        synchronized (this.lock) {
            this.taskQueue.clear();
            Unit unit = Unit.f31232a;
        }
    }
}
