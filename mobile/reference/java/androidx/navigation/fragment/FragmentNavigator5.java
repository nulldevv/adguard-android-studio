package androidx.navigation.fragment;

import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavigator$popBackStack$1$1, reason: use source file name */
/* JADX INFO: compiled from: FragmentNavigator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Le7/n;", "", "", "it", "invoke", "(Le7/n;)Ljava/lang/String;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
public final class FragmentNavigator5 extends Lambda implements Function1<Tuples<? extends String, ? extends Boolean>, String> {
    public static final FragmentNavigator5 INSTANCE = new FragmentNavigator5();

    public FragmentNavigator5() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Tuples<? extends String, ? extends Boolean> tuples) {
        return invoke2((Tuples<String, Boolean>) tuples);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final String invoke2(Tuples<String, Boolean> it) {
        Intrinsics3.m34267g(it, "it");
        return it.m27666c();
    }
}
