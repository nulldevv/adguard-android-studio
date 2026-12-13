.class public final Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;
.super Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;
.source "ConstructITT.kt"

# interfaces
.implements Lo5/a;
.implements Lp5/j;
.implements Lp5/l;
.implements Lp5/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B1\u0008\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u0012\u0008\u0008\u0003\u0010\u000c\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00112\u0008\u0008\u0001\u0010\u001f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008 \u0010\u0017J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\"\u0010\u0017J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0019\u0010(\u001a\u00020\u00112\u0008\u0010\'\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008(\u0010\u0013J\u0019\u0010(\u001a\u00020\u00112\u0008\u0010\'\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0015J\u0019\u0010(\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008(\u0010\u0017J\u0019\u0010)\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008)\u0010\u0017J\u0019\u0010*\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008*\u0010\u0017J\u0019\u0010+\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008+\u0010\u0017J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008,\u0010\u001eJ\u0017\u0010-\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008-\u0010\u0017J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008.\u0010&J\u0019\u00100\u001a\u00020\u00112\u0008\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u00080\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00080\u0010\u0017J\u0019\u00100\u001a\u00020\u00112\u0008\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u00080\u0010\u0015J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00081\u0010\u0017J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00082\u0010\u0017J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00083\u0010\u0017J\u0019\u00105\u001a\u00020\u00112\u0008\u0008\u0001\u00104\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00085\u0010\u0017J\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u00086\u0010\u001eJ\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00087\u0010\u0017J\u0017\u00108\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00088\u0010\u0017J\u0017\u00109\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u00089\u0010&J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008;\u0010\u0017J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008@\u0010?J!\u0010B\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u001f\u001a\u00020\n2\u0006\u0010A\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ!\u0010F\u001a\u00020\u00112\u0008\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u0019\u0010I\u001a\u00020\u00112\u0008\u0008\u0001\u0010H\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008I\u0010\u0017J\u0017\u0010J\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008J\u0010\u0017J\u0017\u0010K\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008K\u0010\u0017J\u0019\u0010K\u001a\u00020\u00112\u0008\u0010L\u001a\u0004\u0018\u00010DH\u0016\u00a2\u0006\u0004\u0008K\u0010MJ\u0019\u0010O\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008O\u0010PJ\u0017\u0010S\u001a\u00020\u00112\u0006\u0010R\u001a\u00020QH\u0016\u00a2\u0006\u0004\u0008S\u0010TJ\u001d\u0010W\u001a\u00020\u00112\u000c\u0010V\u001a\u0008\u0012\u0004\u0012\u00020\u00110UH\u0016\u00a2\u0006\u0004\u0008W\u0010XJ\u0019\u0010Z\u001a\u00020\u00112\u0008\u0010Y\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008Z\u0010\u0013J\u0017\u0010Z\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008Z\u0010\u0017J#\u0010[\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\'\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008[\u0010\\J\u0019\u0010]\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008]\u0010\u0013J\u0019\u0010]\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008]\u0010\u0015J\u0019\u0010]\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008]\u0010\u0017J\u0019\u0010^\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008^\u0010\u0017J\u0019\u0010_\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008_\u0010\u0017J\u0017\u0010`\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008`\u0010\u001eJ\u0019\u0010a\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u001f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008a\u0010\u0017J\u0017\u0010b\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008b\u0010\u0017J\u0017\u0010c\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008c\u0010&J\u0017\u0010d\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008d\u0010\u0017J\u0019\u0010e\u001a\u00020\u00112\u0008\u0010\'\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008e\u0010\u0013J\u0019\u0010e\u001a\u00020\u00112\u0008\u0010\'\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008e\u0010\u0015J\u0019\u0010e\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008e\u0010\u0017J\u0019\u0010f\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008f\u0010\u0017J\u0019\u0010g\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0018\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008g\u0010\u0017J\u0017\u0010h\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008h\u0010\u001eJ\u0017\u0010i\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008i\u0010\u0017J\u0017\u0010j\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008j\u0010&J\u0019\u0010k\u001a\u00020\u00112\u0008\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008k\u0010\u0013J\u0019\u0010k\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008k\u0010\u0017J\u0017\u0010l\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008l\u0010\u0017J\u0017\u0010m\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008m\u0010&J\u0017\u0010n\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008n\u0010\u0017J\u0017\u0010o\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008o\u0010?J\u0017\u0010p\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008p\u0010?J\u0019\u0010q\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008q\u0010PJ\u0019\u0010r\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008r\u0010PJ\u0019\u0010s\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008s\u0010PJ\u0017\u0010u\u001a\u00020\u00112\u0006\u0010t\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008u\u0010?J\u0017\u0010v\u001a\u00020\u00112\u0006\u0010t\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008v\u0010?J\u0017\u0010w\u001a\u00020\u00112\u0006\u0010t\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008w\u0010?J\u000f\u0010x\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008x\u0010yJ\u0019\u0010z\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008z\u0010PJ\u0019\u0010{\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008{\u0010PJ\u0019\u0010|\u001a\u00020\u00112\u0008\u0010N\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008|\u0010PJ\u0017\u0010}\u001a\u00020\u00112\u0006\u0010N\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008}\u0010?J&\u0010\u0082\u0001\u001a\u00020\u00112\u0008\u0010\u007f\u001a\u0004\u0018\u00010~2\u0008\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0014\u00a2\u0006\u0006\u0008\u0082\u0001\u0010\u0083\u0001J1\u0010\u0085\u0001\u001a\u00020\u00112\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0001\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\nH\u0014\u00a2\u0006\u0006\u0008\u0085\u0001\u0010\u0086\u0001J0\u0010\u008b\u0001\u001a\u00020\u00112\u0007\u0010\u0087\u0001\u001a\u00020<2\u0007\u0010\u0088\u0001\u001a\u00020\n2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0014\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008x\u0010\u0092\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001\u00a8\u0006\u0098\u0001"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;",
        "Lo5/a;",
        "Lp5/j;",
        "Lp5/l;",
        "Lp5/e;",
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
        "Le7/E;",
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
        "b",
        "(IZ)V",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "g",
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
        "LX4/a;",
        "colorStrategy",
        "setStartIconTintByColorStrategy",
        "(LX4/a;)V",
        "Lkotlin/Function0;",
        "listener",
        "setStartIconClickListener",
        "(Lt7/a;)V",
        "text",
        "setStartIconTalkback",
        "d",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "setEndTitle",
        "setEndTitleColor",
        "setEndTitleColorByAttr",
        "setEndTitleMovementMethod",
        "setEndTitleCompoundEndIcon",
        "setEndTitleMaxLines",
        "setEndTitleEllipsize",
        "setEndTitleVisibility",
        "setEndSummary",
        "setEndSummaryColor",
        "setEndSummaryColorByAttr",
        "setEndSummaryMovementMethod",
        "setEndSummaryMaxLines",
        "setEndSummaryEllipsize",
        "setEndNote",
        "setEndNoteMaxLines",
        "setEndNoteEllipsize",
        "setEndSummaryVisibility",
        "setEndTitleSingleLine",
        "setEndSummarySingleLine",
        "setEndTitleCustomEnabled",
        "setEndSummaryCustomEnabled",
        "setEndNoteCustomEnabled",
        "allCaps",
        "setMiddleTitleAllCaps",
        "setMiddleSummaryAllCaps",
        "setMiddleNoteAllCaps",
        "l",
        "()V",
        "setMiddleTitleCustomEnabled",
        "setMiddleSummaryCustomEnabled",
        "setMiddleNoteCustomEnabled",
        "setEnabled",
        "Landroid/view/View$OnClickListener;",
        "onClickListener",
        "Landroid/view/View;",
        "v",
        "q",
        "(Landroid/view/View$OnClickListener;Landroid/view/View;)V",
        "set",
        "p",
        "(Landroid/util/AttributeSet;II)V",
        "gainFocus",
        "direction",
        "Landroid/graphics/Rect;",
        "previouslyFocusedRect",
        "onFocusChanged",
        "(ZILandroid/graphics/Rect;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;",
        "k",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;",
        "middleTextBlockWrapper",
        "Lu5/p;",
        "Lu5/p;",
        "startImageViewWrapper",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;",
        "m",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;",
        "endTextBlockWrapper",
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
.field public k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

.field public l:Lu5/p;

.field public m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget v2, Li3/g;->X:I

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;-><init>(ILandroid/content/Context;Landroid/util/AttributeSet;II)V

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
    sget p3, Li3/b;->I:I

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public b(IZ)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lu5/p;->b(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public g(Landroid/graphics/drawable/Drawable;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lu5/p;->g(Landroid/graphics/drawable/Drawable;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->l()V

    .line 6
    .line 7
    .line 8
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
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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
    invoke-virtual {p2, p1, p3}, Lv5/a;->a(ZZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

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
    invoke-virtual {p2, p1, p3}, Lu5/d;->k(ZZ)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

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
    invoke-virtual {p2, p1, p3}, Lv5/a;->a(ZZ)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public p(Landroid/util/AttributeSet;II)V
    .locals 10
    .param p2    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    .line 1
    new-instance v8, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$d;

    .line 2
    .line 3
    invoke-direct {v8, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;)V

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
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Li3/j;->t0:[I

    .line 16
    .line 17
    const-string v0, "ConstructITT"

    .line 18
    .line 19
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sget v6, Li3/j;->u0:I

    .line 23
    .line 24
    sget v7, Li3/b;->H:I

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
    invoke-static/range {v0 .. v7}, Lo5/e;->a(Lo5/a;Landroid/content/Context;Landroid/util/AttributeSet;[IIIII)I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->g0:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a$b;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$a;

    .line 44
    .line 45
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$a;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move v3, v7

    .line 49
    move v4, p3

    .line 50
    move-object v6, v8

    .line 51
    invoke-virtual/range {v0 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a$b;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 56
    .line 57
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->g0:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$b;

    .line 67
    .line 68
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$b;-><init>(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual/range {v0 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 76
    .line 77
    sget-object v0, Lu5/p;->x:Lu5/p$a;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$c;

    .line 87
    .line 88
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT$c;-><init>(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual/range {v0 .. v6}, Lu5/p$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lu5/p;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 96
    .line 97
    return-void
.end method

.method public q(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public setEnabled(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv5/a;->i(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lv5/a;->i(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lu5/d;->w(Z)V

    .line 23
    .line 24
    .line 25
    :cond_2
    return-void
.end method

.method public setEndNote(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->c0(I)V

    :cond_0
    return-void
.end method

.method public setEndNote(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->d0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setEndNoteCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->e0(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndNoteEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V
    .locals 1

    .line 1
    const-string v0, "ellipsize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->f0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndNoteMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->g0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndSummary(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->h0(I)V

    :cond_0
    return-void
.end method

.method public setEndSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->i0(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setEndSummary(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->j0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setEndSummaryColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/ColorRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->k0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndSummaryColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->l0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndSummaryCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->m0(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V
    .locals 1

    .line 1
    const-string v0, "ellipsize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->n0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndSummaryMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->o0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndSummaryMovementMethod(Landroid/text/method/MovementMethod;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->p0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndSummarySingleLine(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->q0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndSummaryVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->r0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitle(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->s0(I)V

    :cond_0
    return-void
.end method

.method public setEndTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->t0(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setEndTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->u0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setEndTitleColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/ColorRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->v0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitleColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->w0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitleCompoundEndIcon(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->x0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitleCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->y0(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitleEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V
    .locals 1

    .line 1
    const-string v0, "ellipsize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->z0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndTitleMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->A0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitleMovementMethod(Landroid/text/method/MovementMethod;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->B0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setEndTitleSingleLine(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->C0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEndTitleVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;->D0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNote(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->d0(I)V

    :cond_0
    return-void
.end method

.method public setMiddleNote(Ljava/lang/CharSequence;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleNote(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setMiddleNote(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->e0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleNoteAllCaps(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->f0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteColor(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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

.method public setMiddleNoteColorByAttr(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleNoteColorByAttr(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteCompoundStartIcon(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->h0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleNoteCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->i0(Ljava/lang/Boolean;)V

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->j0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleNoteLinkColor(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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

.method public setMiddleNoteLinkColorByAttr(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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

.method public setMiddleNoteMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->m0(I)V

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->n0(I)V

    :cond_0
    return-void
.end method

.method public setMiddleSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleSummary(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setMiddleSummary(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->o0(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleSummaryAllCaps(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->p0(Z)V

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->q0(I)V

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleSummaryColorByAttr(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->r0(Ljava/lang/Boolean;)V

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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

.method public setMiddleSummaryMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleSummaryMaxLines(I)V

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->t0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleSummarySingleLine(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->u0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setMiddleSummaryVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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

.method public setMiddleTitle(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitle(I)V

    :cond_0
    return-void
.end method

.method public setMiddleTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitle(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setMiddleTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->setMiddleTitle(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setMiddleTitleAllCaps(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->y0(I)V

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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

.method public setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->A0(Ljava/lang/Boolean;)V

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->B0(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleTitleMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->C0(Landroid/text/method/MovementMethod;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setMiddleTitleSingleLine(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;->D0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setStartIconBackground(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lu5/p;->K(I)V

    :cond_0
    return-void
.end method

.method public setStartIconBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lu5/p;->L(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method

.method public setStartIconClickListener(Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lu5/p;->M(Lt7/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setStartIconCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lu5/p;->N(Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setStartIconSize(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/Px;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lu5/p;->O(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setStartIconTalkback(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lu5/p;->P(I)V

    :cond_0
    return-void
.end method

.method public setStartIconTalkback(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lu5/p;->Q(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setStartIconTintByColorStrategy(LX4/a;)V
    .locals 1

    .line 1
    const-string v0, "colorStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lu5/p;->setStartIconTintByColorStrategy(LX4/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setStartIconVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->l:Lu5/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lu5/p;->setStartIconVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
