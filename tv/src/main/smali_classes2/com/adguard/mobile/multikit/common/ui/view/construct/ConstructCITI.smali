.class public final Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;
.super Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;
.source "ConstructCITI.kt"

# interfaces
.implements Li4/a;
.implements Lj4/c;
.implements Landroid/widget/Checkable;
.implements Lj4/e;
.implements Lj4/d;
.implements Lj4/b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B1\u0008\u0007\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0008\u0003\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0016J\u0019\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00122\u0008\u0008\u0001\u0010 \u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008!\u0010\u0018J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008#\u0010\u0018J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010)\u001a\u00020\u00122\u0008\u0010(\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008)\u0010\u0014J\u0019\u0010)\u001a\u00020\u00122\u0008\u0010(\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008)\u0010\u0016J\u0019\u0010)\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008)\u0010\u0018J\u0019\u0010*\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008*\u0010\u0018J\u0019\u0010+\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008+\u0010\u0018J\u0019\u0010,\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008,\u0010\u0018J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008-\u0010\u001fJ\u0017\u0010.\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008.\u0010\u0018J\u0017\u0010/\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008/\u0010\'J\u0019\u00101\u001a\u00020\u00122\u0008\u00100\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u00081\u0010\u0016J\u0017\u00102\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00082\u0010\u0018J\u0017\u00103\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00083\u0010\u0018J\u0017\u00104\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00084\u0010\u0018J\u0019\u00106\u001a\u00020\u00122\u0008\u0008\u0001\u00105\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00086\u0010\u0018J\u0017\u00107\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u00087\u0010\u001fJ\u0017\u00108\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00088\u0010\u0018J\u0019\u00101\u001a\u00020\u00122\u0008\u00100\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u00081\u0010\u0014J\u0019\u00101\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00081\u0010\u0018J\u0017\u00109\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00089\u0010\u0018J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008:\u0010\'J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008<\u0010\u0018J\u0017\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008A\u0010@J!\u0010C\u001a\u00020\u00122\u0008\u0008\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008C\u0010DJ!\u0010G\u001a\u00020\u00122\u0008\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010J\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008J\u0010\u0018J\u0017\u0010K\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008K\u0010\u0018J\u0017\u0010L\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008L\u0010\u0018J\u0019\u0010L\u001a\u00020\u00122\u0008\u0010M\u001a\u0004\u0018\u00010EH\u0016\u00a2\u0006\u0004\u0008L\u0010NJ\u0019\u0010P\u001a\u00020\u00122\u0008\u0010O\u001a\u0004\u0018\u00010=H\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020RH\u0016\u00a2\u0006\u0004\u0008T\u0010UJ\u001d\u0010X\u001a\u00020\u00122\u000c\u0010W\u001a\u0008\u0012\u0004\u0012\u00020\u00120VH\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0019\u0010[\u001a\u00020\u00122\u0008\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008[\u0010\u0014J\u0017\u0010[\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008[\u0010\u0018J!\u0010\\\u001a\u00020\u00122\u0008\u0008\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008\\\u0010DJ!\u0010]\u001a\u00020\u00122\u0008\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008]\u0010HJ\u0017\u0010^\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008^\u0010\u0018J\u001d\u0010_\u001a\u00020\u00122\u000c\u0010W\u001a\u0008\u0012\u0004\u0012\u00020\u00120VH\u0016\u00a2\u0006\u0004\u0008_\u0010YJ\u0017\u0010`\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008`\u0010\u0018J\u0019\u0010`\u001a\u00020\u00122\u0008\u0010M\u001a\u0004\u0018\u00010EH\u0016\u00a2\u0006\u0004\u0008`\u0010NJ\u0019\u0010a\u001a\u00020\u00122\u0008\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008a\u0010\u0014J\u0017\u0010a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008a\u0010\u0018J\u0019\u0010b\u001a\u00020\u00122\u0008\u0010O\u001a\u0004\u0018\u00010=H\u0016\u00a2\u0006\u0004\u0008b\u0010QJ\u0017\u0010c\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008c\u0010@J\u0017\u0010d\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008d\u0010@J\u0017\u0010e\u001a\u00020\u00122\u0006\u0010S\u001a\u00020RH\u0016\u00a2\u0006\u0004\u0008e\u0010UJ\u0017\u0010g\u001a\u00020\u00122\u0006\u0010f\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008g\u0010@J\u0019\u0010i\u001a\u00020\u00122\u0008\u0010W\u001a\u0004\u0018\u00010hH\u0016\u00a2\u0006\u0004\u0008i\u0010jJ\u0019\u0010k\u001a\u00020\u00122\u0008\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008k\u0010\u0014J\u0017\u0010k\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008k\u0010\u0018J\u001d\u0010l\u001a\u00020\u00122\u000c\u0010W\u001a\u0008\u0012\u0004\u0012\u00020\u00120VH\u0016\u00a2\u0006\u0004\u0008l\u0010YJ\u0017\u0010m\u001a\u00020\u00122\u0006\u0010f\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008m\u0010@J\u000f\u0010n\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008n\u0010oJ\u000f\u0010p\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008p\u0010qJ\u0019\u0010t\u001a\u00020\u00122\u0008\u0010s\u001a\u0004\u0018\u00010rH\u0016\u00a2\u0006\u0004\u0008t\u0010uJ\u0019\u0010v\u001a\u00020\u00122\u0008\u0010O\u001a\u0004\u0018\u00010=H\u0016\u00a2\u0006\u0004\u0008v\u0010QJ\u0017\u0010x\u001a\u00020\u00122\u0006\u0010w\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008x\u0010@J\u0017\u0010y\u001a\u00020\u00122\u0006\u0010w\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008y\u0010@J\u0017\u0010z\u001a\u00020\u00122\u0006\u0010w\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008z\u0010@J\u000f\u0010{\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008{\u0010qJ\u0019\u0010|\u001a\u00020\u00122\u0008\u0010O\u001a\u0004\u0018\u00010=H\u0016\u00a2\u0006\u0004\u0008|\u0010QJ\u0019\u0010}\u001a\u00020\u00122\u0008\u0010O\u001a\u0004\u0018\u00010=H\u0016\u00a2\u0006\u0004\u0008}\u0010QJ\u0019\u0010~\u001a\u00020\u00122\u0008\u0010O\u001a\u0004\u0018\u00010=H\u0016\u00a2\u0006\u0004\u0008~\u0010QJ\u0017\u0010\u007f\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008\u007f\u0010@J(\u0010\u0084\u0001\u001a\u00020\u00122\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\u0008\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0014\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J-\u0010\u0087\u0001\u001a\u00020\u00122\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001J0\u0010\u008d\u0001\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020=2\u0007\u0010\u008a\u0001\u001a\u00020\u000b2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0014\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001\u00a8\u0006\u009f\u0001"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;",
        "Li4/a;",
        "Lj4/c;",
        "",
        "Lj4/d;",
        "Lj4/b;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "defStyleRes",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;II)V",
        "",
        "title",
        "Lm6/E;",
        "setMiddleTitle",
        "(Ljava/lang/String;)V",
        "",
        "(Ljava/lang/CharSequence;)V",
        "resId",
        "(I)V",
        "color",
        "setMiddleTitleColor",
        "setMiddleTitleColorByAttr",
        "Landroid/text/method/MovementMethod;",
        "method",
        "setMiddleTitleMovementMethod",
        "(Landroid/text/method/MovementMethod;)V",
        "drawableId",
        "setMiddleTitleCompoundEndIcon",
        "maxLines",
        "setMiddleTitleMaxLines",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
        "ellipsize",
        "setMiddleTitleEllipsize",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V",
        "summary",
        "setMiddleSummary",
        "setMiddleSummaryColor",
        "setMiddleSummaryColorByAttr",
        "setMiddleSummaryLinkColorByAttr",
        "setMiddleSummaryMovementMethod",
        "setMiddleSummaryMaxLines",
        "setMiddleSummaryEllipsize",
        "noteText",
        "setMiddleNote",
        "setMiddleNoteColor",
        "setMiddleNoteColorByAttr",
        "setMiddleNoteLinkColor",
        "colorAttr",
        "setMiddleNoteLinkColorByAttr",
        "setMiddleNoteMovementMethod",
        "setMiddleNoteCompoundStartIcon",
        "setMiddleNoteMaxLines",
        "setMiddleNoteEllipsize",
        "visibility",
        "setMiddleSummaryVisibility",
        "",
        "state",
        "setMiddleTitleSingleLine",
        "(Z)V",
        "setMiddleSummarySingleLine",
        "startAnimation",
        "a",
        "(IZ)V",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "b",
        "(Landroid/graphics/drawable/Drawable;Z)V",
        "size",
        "setStartIconSize",
        "setStartIconVisibility",
        "setStartIconBackground",
        "iconBackground",
        "(Landroid/graphics/drawable/Drawable;)V",
        "enabled",
        "setStartIconCustomEnabled",
        "(Ljava/lang/Boolean;)V",
        "LU3/a;",
        "colorStrategy",
        "setStartIconTintByColorStrategy",
        "(LU3/a;)V",
        "Lkotlin/Function0;",
        "listener",
        "setStartIconClickListener",
        "(LB6/a;)V",
        "text",
        "setStartIconTalkback",
        "e",
        "d",
        "setEndIconVisibility",
        "setEndIconClickListener",
        "setEndIconBackground",
        "setEndImageTalkback",
        "setEndIconCustomEnabled",
        "setEndIconFocusable",
        "setEndIconFocusableInTouchMode",
        "setEndIconTintByColorStrategy",
        "checked",
        "setCheckedQuietly",
        "Landroid/widget/CompoundButton$OnCheckedChangeListener;",
        "setOnCheckedChangeListener",
        "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V",
        "setCompoundButtonTalkback",
        "setOnToggleListener",
        "setChecked",
        "isChecked",
        "()Z",
        "toggle",
        "()V",
        "Landroid/graphics/ColorFilter;",
        "colorFilter",
        "setCompoundButtonDrawableColorFilter",
        "(Landroid/graphics/ColorFilter;)V",
        "setCompoundButtonCustomEnabled",
        "allCaps",
        "setMiddleTitleAllCaps",
        "setMiddleSummaryAllCaps",
        "setMiddleNoteAllCaps",
        "f",
        "setMiddleTitleCustomEnabled",
        "setMiddleSummaryCustomEnabled",
        "setMiddleNoteCustomEnabled",
        "setEnabled",
        "Landroid/view/View$OnClickListener;",
        "onClickListener",
        "Landroid/view/View;",
        "v",
        "j",
        "(Landroid/view/View$OnClickListener;Landroid/view/View;)V",
        "set",
        "i",
        "(Landroid/util/AttributeSet;II)V",
        "gainFocus",
        "direction",
        "Landroid/graphics/Rect;",
        "previouslyFocusedRect",
        "onFocusChanged",
        "(ZILandroid/graphics/Rect;)V",
        "Lo4/a;",
        "k",
        "Lo4/a;",
        "checkBoxWrapper",
        "Lp4/p;",
        "l",
        "Lp4/p;",
        "startImageViewWrapper",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;",
        "m",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;",
        "textBlockWrapper",
        "Lp4/g;",
        "n",
        "Lp4/g;",
        "endImageViewWrapper",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public k:Lo4/a;

.field public l:Lp4/p;

.field public m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

.field public n:Lp4/g;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget v2, Ll2/f;->r:I

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;-><init>(ILandroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    new-instance p1, Li4/c;

    invoke-direct {p1, p0}, Li4/c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;)V

    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    .line 2
    sget p3, Ll2/b;->c:I

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static synthetic k(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final l(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->toggle()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(IZ)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lp4/p;->a(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public b(Landroid/graphics/drawable/Drawable;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lp4/p;->b(Landroid/graphics/drawable/Drawable;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public d(Landroid/graphics/drawable/Drawable;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lp4/g;->d(Landroid/graphics/drawable/Drawable;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public e(IZ)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lp4/g;->e(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public i(Landroid/util/AttributeSet;II)V
    .locals 10

    .line 1
    new-instance v8, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$e;

    .line 2
    .line 3
    invoke-direct {v8, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v9, "getContext(...)"

    .line 11
    .line 12
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Ll2/i;->v:[I

    .line 16
    .line 17
    const-string v0, "ConstructCITI"

    .line 18
    .line 19
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sget v6, Ll2/i;->w:I

    .line 23
    .line 24
    sget v7, Ll2/b;->b:I

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    move-object v2, p1

    .line 28
    move v4, p2

    .line 29
    move v5, p3

    .line 30
    invoke-static/range {v0 .. v7}, Li4/e;->a(Li4/a;Landroid/content/Context;Landroid/util/AttributeSet;[IIIII)I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    sget-object v0, Lo4/a;->z:Lo4/a$a;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$a;

    .line 44
    .line 45
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$a;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move v3, v7

    .line 49
    move v4, p3

    .line 50
    move-object v6, v8

    .line 51
    invoke-virtual/range {v0 .. v6}, Lo4/a$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lo4/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 56
    .line 57
    sget-object v0, Lp4/p;->x:Lp4/p$a;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$b;

    .line 67
    .line 68
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$b;-><init>(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual/range {v0 .. v6}, Lp4/p$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lp4/p;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 76
    .line 77
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->g0:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$c;

    .line 87
    .line 88
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$c;-><init>(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual/range {v0 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 96
    .line 97
    sget-object v0, Lp4/g;->x:Lp4/g$a;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$d;

    .line 107
    .line 108
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI$d;-><init>(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual/range {v0 .. v6}, Lp4/g$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lp4/g;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 116
    .line 117
    return-void
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lo4/f;->isChecked()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public j(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    invoke-virtual {p2, p1, p3}, Lo4/f;->h(ZZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    invoke-virtual {p2, p1, p3}, Lp4/d;->f(ZZ)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    invoke-virtual {p2, p1, p3}, Lq4/a;->a(ZZ)V

    .line 35
    .line 36
    .line 37
    :cond_2
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 38
    .line 39
    if-eqz p2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    invoke-virtual {p2, p1, p3}, Lp4/d;->f(ZZ)V

    .line 46
    .line 47
    .line 48
    :cond_3
    return-void
.end method

.method public setChecked(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lo4/f;->setChecked(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setCheckedQuietly(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lo4/f;->n(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setCompoundButtonCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lo4/f;->p(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setCompoundButtonDrawableColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lo4/f;->q(Landroid/graphics/ColorFilter;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setCompoundButtonTalkback(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lo4/f;->r(I)V

    :cond_0
    return-void
.end method

.method public setCompoundButtonTalkback(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lo4/f;->s(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setEnabled(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lq4/a;->i(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lp4/d;->q(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lp4/d;->q(Z)V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lo4/f;->t(Z)V

    .line 30
    .line 31
    .line 32
    :cond_3
    return-void
.end method

.method public setEndIconBackground(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/g;->F(I)V

    :cond_0
    return-void
.end method

.method public setEndIconBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/g;->G(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method

.method public setEndIconClickListener(LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lp4/g;->H(LB6/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndIconCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/g;->J(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndIconFocusable(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/g;->K(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndIconFocusableInTouchMode(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/g;->L(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndIconTintByColorStrategy(LU3/a;)V
    .locals 1

    .line 1
    const-string v0, "colorStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lp4/g;->M(LU3/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndIconVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/g;->N(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndImageTalkback(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/g;->O(I)V

    :cond_0
    return-void
.end method

.method public setEndImageTalkback(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->n:Lp4/g;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/g;->P(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleNote(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->a0(I)V

    :cond_0
    return-void
.end method

.method public setMiddleNote(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->b0(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setMiddleNote(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->c0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleNoteAllCaps(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->d0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteColor(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->e0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteColorByAttr(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->f0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteCompoundStartIcon(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->g0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->h0(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V
    .locals 1

    .line 1
    const-string v0, "ellipsize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->i0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleNoteLinkColor(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->j0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteLinkColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->k0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->l0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->m0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleSummary(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->n0(I)V

    :cond_0
    return-void
.end method

.method public setMiddleSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->o0(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setMiddleSummary(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->p0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleSummaryAllCaps(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->q0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/ColorRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->r0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->s0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->t0(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V
    .locals 1

    .line 1
    const-string v0, "ellipsize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->u0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleSummaryLinkColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->v0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->w0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryMovementMethod(Landroid/text/method/MovementMethod;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->x0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleSummarySingleLine(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->y0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->z0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitle(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->A0(I)V

    :cond_0
    return-void
.end method

.method public setMiddleTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitle(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setMiddleTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->B0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleTitleAllCaps(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitleAllCaps(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitleColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/ColorRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitleColor(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitleColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->C0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitleCompoundEndIcon(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->D0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->E0(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitleEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V
    .locals 1

    .line 1
    const-string v0, "ellipsize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->F0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleTitleMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitleMaxLines(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleTitleMovementMethod(Landroid/text/method/MovementMethod;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->G0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleTitleSingleLine(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->H0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lo4/f;->u(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOnToggleListener(LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lo4/f;->setOnToggleListener(LB6/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setStartIconBackground(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/p;->E(I)V

    :cond_0
    return-void
.end method

.method public setStartIconBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/p;->F(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method

.method public setStartIconClickListener(LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lp4/p;->G(LB6/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setStartIconCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/p;->H(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setStartIconSize(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/p;->I(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setStartIconTalkback(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/p;->J(I)V

    :cond_0
    return-void
.end method

.method public setStartIconTalkback(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp4/p;->K(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setStartIconTintByColorStrategy(LU3/a;)V
    .locals 1

    .line 1
    const-string v0, "colorStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lp4/p;->L(LU3/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setStartIconVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->l:Lp4/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp4/p;->M(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public toggle()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;->k:Lo4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lo4/f;->toggle()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
