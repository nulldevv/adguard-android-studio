package androidx.work;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.NoOpInputMergerFactory, reason: use source file name */
/* JADX INFO: compiled from: InputMergerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m19802d2 = {"Landroidx/work/NoOpInputMergerFactory;", "Landroidx/work/InputMergerFactory;", "()V", "createInputMerger", "", "className", "", "work-runtime_release"}, m19803k = 1, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class InputMergerFactory2 extends InputMergerFactory {
    public static final InputMergerFactory2 INSTANCE = new InputMergerFactory2();

    private InputMergerFactory2() {
    }

    /* JADX INFO: renamed from: createInputMerger, reason: collision with other method in class */
    public Void m26453createInputMerger(String className) {
        Intrinsics.m19859f(className, "className");
        return null;
    }

    @Override // androidx.work.InputMergerFactory
    public /* bridge */ /* synthetic */ InputMerger createInputMerger(String str) {
        return (InputMerger) m26453createInputMerger(str);
    }
}
