package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p129M8.Sequence2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.view.ViewGroupKt$descendants$1$1, reason: use source file name */
/* JADX INFO: compiled from: ViewGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "Landroid/view/View;", "child", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class ViewGroup4 extends Lambda implements Function1<View, Iterator<? extends View>> {
    public static final ViewGroup4 INSTANCE = new ViewGroup4();

    public ViewGroup4() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Iterator<View> invoke(View view) {
        Sequence2<View> children;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null || (children = ViewGroup2.getChildren(viewGroup)) == null) {
            return null;
        }
        return children.iterator();
    }
}
