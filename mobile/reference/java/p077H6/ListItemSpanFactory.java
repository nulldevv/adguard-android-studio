package p077H6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p057F6.MarkwonConfiguration;
import p057F6.RenderProps;
import p057F6.SpanFactory2;
import p067G6.CoreProps;
import p087I6.BulletListItemSpan;
import p087I6.OrderedListItemSpan;

/* JADX INFO: renamed from: H6.g, reason: use source file name */
/* JADX INFO: compiled from: ListItemSpanFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class ListItemSpanFactory implements SpanFactory2 {
    @Override // p057F6.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo3276a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        if (CoreProps.a.BULLET == CoreProps.f2628a.m3270c(renderProps)) {
            return new BulletListItemSpan(markwonConfiguration.m3220e(), CoreProps.f2629b.m3270c(renderProps).intValue());
        }
        return new OrderedListItemSpan(markwonConfiguration.m3220e(), String.valueOf(CoreProps.f2630c.m3270c(renderProps)) + ". ");
    }
}
