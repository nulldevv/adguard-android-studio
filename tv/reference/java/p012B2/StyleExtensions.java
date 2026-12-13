package p012B2;

import android.content.Context;
import android.content.res.Configuration;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.l, reason: use source file name */
/* JADX INFO: compiled from: StyleExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\u0004\"0\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00000\tj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0000`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, m19802d2 = {"Landroid/content/Context;", "", "styleAttr", "c", "(Landroid/content/Context;I)Landroid/content/Context;", "a", CoreConstants.CONTEXT_SCOPE_VALUE, "style", "b", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "contexts", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class StyleExtensions {

    /* JADX INFO: renamed from: a */
    public static final HashMap<Integer, Context> f225a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static final Context m295a(Context context, @AttrRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return new ContextThemeWrapper(context, typedValue.data);
        }
        Context contextM272a = ApplicationExtensions.m272a(context);
        return (contextM272a == null || !contextM272a.getTheme().resolveAttribute(i9, typedValue, true)) ? context : new ContextThemeWrapper(contextM272a, typedValue.data);
    }

    /* JADX INFO: renamed from: b */
    public static final Context m296b(Context context, @StyleRes int i9) {
        HashMap<Integer, Context> map = f225a;
        Context context2 = map.get(Integer.valueOf(i9));
        if (context2 != null) {
            return context2;
        }
        try {
            Context contextCreateConfigurationContext = context.createConfigurationContext(new Configuration(context.getResources().getConfiguration()));
            contextCreateConfigurationContext.setTheme(i9);
            Integer numValueOf = Integer.valueOf(i9);
            Intrinsics.m19856c(contextCreateConfigurationContext);
            map.put(numValueOf, contextCreateConfigurationContext);
            return contextCreateConfigurationContext;
        } catch (Exception e9) {
            Commons2.m279a().error("The error occurred while creating and configuring a new style context with " + i9 + " style ID", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Context m297c(Context context, @AttrRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        Context context2 = f225a.get(Integer.valueOf(i9));
        if (context2 != null) {
            return context2;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            Context contextM296b = m296b(context, typedValue.data);
            return contextM296b == null ? context : contextM296b;
        }
        Context contextM272a = ApplicationExtensions.m272a(context);
        if (contextM272a == null || !contextM272a.getTheme().resolveAttribute(i9, typedValue, true)) {
            return context;
        }
        Context contextM296b2 = m296b(contextM272a, typedValue.data);
        return contextM296b2 == null ? contextM272a : contextM296b2;
    }
}
