package androidx.p516lifecycle.viewmodel;

import androidx.p516lifecycle.ViewModel;
import androidx.p516lifecycle.ViewModelProvider;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: androidx.lifecycle.viewmodel.InitializerViewModelFactoryKt, reason: use source file name */
/* JADX INFO: compiled from: InitializerViewModelFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\n\u001a\u00020\u0002\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0007*\u00020\u00012\u0014\b\b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, m19802d2 = {"Lkotlin/Function1;", "Landroidx/lifecycle/viewmodel/InitializerViewModelFactoryBuilder;", "Lm6/E;", "builder", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "(Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "initializer", "(Landroidx/lifecycle/viewmodel/InitializerViewModelFactoryBuilder;Lkotlin/jvm/functions/Function1;)V", "lifecycle-viewmodel_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class InitializerViewModelFactory3 {
    public static final /* synthetic */ <VM extends ViewModel> void initializer(InitializerViewModelFactory2 initializerViewModelFactory2, Function1<? super CreationExtras, ? extends VM> initializer) {
        Intrinsics.m19859f(initializerViewModelFactory2, "<this>");
        Intrinsics.m19859f(initializer, "initializer");
        Intrinsics.m19865l(4, "VM");
        initializerViewModelFactory2.addInitializer(Reflection.m19809b(ViewModel.class), initializer);
    }

    public static final ViewModelProvider.Factory viewModelFactory(Function1<? super InitializerViewModelFactory2, Unit> builder) {
        Intrinsics.m19859f(builder, "builder");
        InitializerViewModelFactory2 initializerViewModelFactory2 = new InitializerViewModelFactory2();
        builder.invoke(initializerViewModelFactory2);
        return initializerViewModelFactory2.build();
    }
}
