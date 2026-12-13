package androidx.navigation;

import ch.qos.logback.core.joran.action.Action;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.NamedNavArgumentKt, reason: use source file name */
/* JADX INFO: compiled from: NamedNavArgument.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"", Action.NAME_ATTRIBUTE, "Lkotlin/Function1;", "Landroidx/navigation/NavArgumentBuilder;", "Le7/E;", "builder", "Landroidx/navigation/NamedNavArgument;", "navArgument", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/NamedNavArgument;", "navigation-common_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class NamedNavArgument2 {
    public static final NamedNavArgument navArgument(String name, Function1<? super NavDestinationBuilder3, Unit> builder) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(builder, "builder");
        NavDestinationBuilder3 navDestinationBuilder3 = new NavDestinationBuilder3();
        builder.invoke(navDestinationBuilder3);
        return new NamedNavArgument(name, navDestinationBuilder3.build());
    }
}
