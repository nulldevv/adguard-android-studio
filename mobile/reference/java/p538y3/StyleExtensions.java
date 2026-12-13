package p538y3;

import android.content.Context;
import android.content.res.Configuration;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.l, reason: use source file name */
/* JADX INFO: compiled from: StyleExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\u0004\"0\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00000\tj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0000`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, m34209d2 = {"Landroid/content/Context;", "", "styleAttr", "c", "(Landroid/content/Context;I)Landroid/content/Context;", "a", CoreConstants.CONTEXT_SCOPE_VALUE, "style", "b", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "contexts", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StyleExtensions {

    /* JADX INFO: renamed from: a */
    public static final HashMap<Integer, Context> f42051a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static final Context m40393a(Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return new ContextThemeWrapper(context, typedValue.data);
        }
        Context contextM40362a = ApplicationExtensions.m40362a(context);
        return (contextM40362a == null || !contextM40362a.getTheme().resolveAttribute(i10, typedValue, true)) ? context : new ContextThemeWrapper(contextM40362a, typedValue.data);
    }

    /* JADX INFO: renamed from: b */
    public static final Context m40394b(Context context, @StyleRes int i10) {
        HashMap<Integer, Context> map = f42051a;
        Context context2 = map.get(Integer.valueOf(i10));
        if (context2 != null) {
            return context2;
        }
        try {
            Context contextCreateConfigurationContext = context.createConfigurationContext(new Configuration(context.getResources().getConfiguration()));
            contextCreateConfigurationContext.setTheme(i10);
            Integer numValueOf = Integer.valueOf(i10);
            Intrinsics3.m34264d(contextCreateConfigurationContext);
            map.put(numValueOf, contextCreateConfigurationContext);
            return contextCreateConfigurationContext;
        } catch (Exception e10) {
            Commons5.m40369a().error("The error occurred while creating and configuring a new style context with " + i10 + " style ID", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Context m40395c(Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        Context context2 = f42051a.get(Integer.valueOf(i10));
        if (context2 != null) {
            return context2;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            Context contextM40394b = m40394b(context, typedValue.data);
            return contextM40394b == null ? context : contextM40394b;
        }
        Context contextM40362a = ApplicationExtensions.m40362a(context);
        if (contextM40362a == null || !contextM40362a.getTheme().resolveAttribute(i10, typedValue, true)) {
            return context;
        }
        Context contextM40394b2 = m40394b(contextM40362a, typedValue.data);
        return contextM40394b2 == null ? contextM40362a : contextM40394b2;
    }
}
