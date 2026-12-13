.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;
.super LM5/a;
.source "BrowserViewModel.kt"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "StaticFieldLeak"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$d;,
        Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;,
        Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00fa\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\t\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u008f\u00022\u00020\u0001:\u0004\u00b4\u0001\u00b6\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008%\u0010$J\u000f\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u00101\u001a\u00020\"2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00105\u001a\u00020\"2\u0006\u00104\u001a\u000203H\u0002\u00a2\u0006\u0004\u00085\u00106J\u0017\u00108\u001a\u00020\"2\u0006\u0010*\u001a\u000207H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010:\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008:\u0010,J\u001f\u0010=\u001a\u00020\"2\u0006\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008=\u00102J\u000f\u0010>\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008>\u0010$J\u000f\u0010?\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008?\u0010$J%\u0010E\u001a\u0004\u0018\u00010D2\u0008\u0010A\u001a\u0004\u0018\u00010@2\u0008\u0010C\u001a\u0004\u0018\u00010BH\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\u0017\u0010H\u001a\u00020\"2\u0006\u0010G\u001a\u00020-H\u0002\u00a2\u0006\u0004\u0008H\u0010IJ\u001b\u0010K\u001a\u00020\"2\n\u0008\u0002\u0010J\u001a\u0004\u0018\u00010-H\u0002\u00a2\u0006\u0004\u0008K\u0010IJ\u000f\u0010L\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008L\u0010$J\u0017\u0010M\u001a\u00020&2\u0006\u0010G\u001a\u00020-H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010O\u001a\u00020&2\u0006\u0010G\u001a\u00020-H\u0002\u00a2\u0006\u0004\u0008O\u0010NJ\u0017\u0010P\u001a\u00020&2\u0006\u0010G\u001a\u00020-H\u0002\u00a2\u0006\u0004\u0008P\u0010NJ\u0019\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010G\u001a\u00020-H\u0002\u00a2\u0006\u0004\u0008R\u0010SJ\u000f\u0010T\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008T\u0010$J\u000f\u0010U\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008U\u0010$J\u000f\u0010V\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008V\u0010$J!\u0010W\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0008\u0010J\u001a\u0004\u0018\u00010-H\u0002\u00a2\u0006\u0004\u0008W\u0010XJ\u0017\u0010Z\u001a\u00020\"2\u0006\u0010Y\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008Z\u0010[J\u000f\u0010\\\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008\\\u0010$J\u0019\u0010^\u001a\u00020]2\u0008\u0010A\u001a\u0004\u0018\u00010@H\u0002\u00a2\u0006\u0004\u0008^\u0010_J\u000f\u0010`\u001a\u00020]H\u0002\u00a2\u0006\u0004\u0008`\u0010aJ\u0017\u0010d\u001a\u00020c2\u0006\u0010b\u001a\u00020]H\u0002\u00a2\u0006\u0004\u0008d\u0010eJ\u0017\u0010f\u001a\u00020c2\u0006\u0010b\u001a\u00020]H\u0002\u00a2\u0006\u0004\u0008f\u0010eJ\u0015\u0010g\u001a\u00020&*\u0004\u0018\u00010@H\u0002\u00a2\u0006\u0004\u0008g\u0010hJ\u0013\u0010i\u001a\u00020\"*\u00020]H\u0002\u00a2\u0006\u0004\u0008i\u0010jJ7\u0010q\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010l\u001a\u00020k2\u0018\u0010p\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020o0n\u0012\u0004\u0012\u00020\"0m\u00a2\u0006\u0004\u0008q\u0010rJ\r\u0010s\u001a\u00020\"\u00a2\u0006\u0004\u0008s\u0010$J\u0017\u0010t\u001a\u0004\u0018\u00010Q2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0004\u0008t\u0010SJ\r\u0010v\u001a\u00020u\u00a2\u0006\u0004\u0008v\u0010wJ\u0015\u0010x\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0004\u0008x\u0010IJ\u001f\u0010{\u001a\u00020\"2\u0006\u0010y\u001a\u00020-2\u0008\u0008\u0002\u0010z\u001a\u00020&\u00a2\u0006\u0004\u0008{\u0010|J\r\u0010}\u001a\u00020\"\u00a2\u0006\u0004\u0008}\u0010$J\r\u0010~\u001a\u00020&\u00a2\u0006\u0004\u0008~\u0010(J\r\u0010\u007f\u001a\u00020\"\u00a2\u0006\u0004\u0008\u007f\u0010$J\u0017\u0010\u0080\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0005\u0008\u0080\u0001\u0010IJ+\u0010\u0084\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0008\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0083\u0001\u001a\u00020&\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u001f\u0010\u0086\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010y\u001a\u00020-\u00a2\u0006\u0005\u0008\u0086\u0001\u0010XJ\u0017\u0010\u0087\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0005\u0008\u0087\u0001\u0010IJ<\u0010\u008c\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0016\u0010\u0089\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020&\u0018\u00010m2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001\u00a2\u0006\u0006\u0008\u008c\u0001\u0010\u008d\u0001JD\u0010\u008e\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010y\u001a\u00020-2\u0016\u0010\u0089\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020&\u0018\u00010m2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001\u00a2\u0006\u0006\u0008\u008e\u0001\u0010\u008f\u0001J$\u0010\u0091\u0001\u001a\u00020\"2\u0008\u0010G\u001a\u0004\u0018\u00010-2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010-\u00a2\u0006\u0005\u0008\u0091\u0001\u0010XJ\u000f\u0010\u0092\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u0092\u0001\u0010$J\u0017\u0010\u0093\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0005\u0008\u0093\u0001\u0010IJ\u0017\u0010\u0094\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0005\u0008\u0094\u0001\u0010IJ\u001f\u0010\u0095\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010y\u001a\u00020-\u00a2\u0006\u0005\u0008\u0095\u0001\u0010XJ\u000f\u0010\u0096\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u0096\u0001\u0010$J\u000f\u0010\u0097\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u0097\u0001\u0010$J\u000f\u0010\u0098\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u0098\u0001\u0010$J\u001a\u0010\u009b\u0001\u001a\u00020\"2\u0008\u0010\u009a\u0001\u001a\u00030\u0099\u0001\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009c\u0001J\u000f\u0010\u009d\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u009d\u0001\u0010$J\u000f\u0010\u009e\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u009e\u0001\u0010$J\u000f\u0010\u009f\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u009f\u0001\u0010$J \u0010\u00a1\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0007\u0010\u00a0\u0001\u001a\u00020&\u00a2\u0006\u0005\u0008\u00a1\u0001\u0010|J\u0017\u0010\u00a2\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0005\u0008\u00a2\u0001\u0010IJ\u0017\u0010\u00a3\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-\u00a2\u0006\u0005\u0008\u00a3\u0001\u0010IJ\u000f\u0010\u00a4\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u00a4\u0001\u0010$J#\u0010\u00a5\u0001\u001a\u00020\"2\u0008\u0010G\u001a\u0004\u0018\u00010-2\u0008\u0010y\u001a\u0004\u0018\u00010-\u00a2\u0006\u0005\u0008\u00a5\u0001\u0010XJ\u0019\u0010\u00a6\u0001\u001a\u00020\"2\u0008\u0010G\u001a\u0004\u0018\u00010-\u00a2\u0006\u0005\u0008\u00a6\u0001\u0010IJ\u0019\u0010\u00a7\u0001\u001a\u00020\"2\u0008\u0010G\u001a\u0004\u0018\u00010-\u00a2\u0006\u0005\u0008\u00a7\u0001\u0010IJ\u000f\u0010\u00a8\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u00a8\u0001\u0010$J\u0019\u0010\u00a9\u0001\u001a\u00020\"2\u0008\u0010G\u001a\u0004\u0018\u00010-\u00a2\u0006\u0005\u0008\u00a9\u0001\u0010IJ\u0011\u0010\u00ab\u0001\u001a\u00030\u00aa\u0001\u00a2\u0006\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001J\u0011\u0010\u00ad\u0001\u001a\u00020\"H\u0014\u00a2\u0006\u0005\u0008\u00ad\u0001\u0010$J\u000f\u0010\u00ae\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u00ae\u0001\u0010$J\u000f\u0010\u00af\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u00af\u0001\u0010$R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R\u0016\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001R\u0016\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00be\u0001\u0010\u00bf\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001R*\u0010\u00cc\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u00c7\u00010n0\u00c6\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001\u001a\u0006\u0008\u00ca\u0001\u0010\u00cb\u0001R*\u0010\u00d0\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u00cd\u00010n0\u00c6\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00ce\u0001\u0010\u00c9\u0001\u001a\u0006\u0008\u00cf\u0001\u0010\u00cb\u0001R0\u0010\u00d4\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Q0\u00d1\u00010n0\u00c6\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d2\u0001\u0010\u00c9\u0001\u001a\u0006\u0008\u00d3\u0001\u0010\u00cb\u0001R\u0018\u0010\u00d8\u0001\u001a\u00030\u00d5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d6\u0001\u0010\u00d7\u0001R\u0018\u0010\u00dc\u0001\u001a\u00030\u00d9\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00da\u0001\u0010\u00db\u0001R7\u0010\u00e2\u0001\u001a\"\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u00030\u00de\u00010\u00dd\u0001j\u0010\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u00030\u00de\u0001`\u00df\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e0\u0001\u0010\u00e1\u0001R\u0018\u0010\u00e6\u0001\u001a\u00030\u00e3\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e4\u0001\u0010\u00e5\u0001R\u0018\u0010\u00ea\u0001\u001a\u00030\u00e7\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e8\u0001\u0010\u00e9\u0001R-\u0010\u00ef\u0001\u001a\u0004\u0018\u00010]2\t\u0010\u00eb\u0001\u001a\u0004\u0018\u00010]8\u0002@BX\u0082\u000e\u00a2\u0006\u000f\n\u0006\u0008\u00ec\u0001\u0010\u00ed\u0001\"\u0005\u0008\u00ee\u0001\u0010jR.\u0010\u00f4\u0001\u001a\u0004\u0018\u00010c2\t\u0010\u00eb\u0001\u001a\u0004\u0018\u00010c8\u0002@BX\u0082\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001\"\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001R)\u0010\u00f9\u0001\u001a\u0014\u0012\u0004\u0012\u00020Q0\u00f5\u0001j\t\u0012\u0004\u0012\u00020Q`\u00f6\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00f7\u0001\u0010\u00f8\u0001R\u001b\u0010\u00fc\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00fa\u0001\u0010\u00fb\u0001R\u0018\u0010\u0080\u0002\u001a\u00030\u00fd\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fe\u0001\u0010\u00ff\u0001R\u0018\u0010\u0082\u0002\u001a\u00030\u00fd\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0081\u0002\u0010\u00ff\u0001R\u001e\u0010\u0085\u0002\u001a\t\u0012\u0005\u0012\u00030\u00c7\u00010n8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0083\u0002\u0010\u0084\u0002R$\u0010\u0087\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Q0\u00d1\u00010n8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0002\u0010\u0084\u0002R+\u0010\u008a\u0002\u001a\u0016\u0012\u0005\u0012\u00030\u0088\u00020\u00f5\u0001j\n\u0012\u0005\u0012\u00030\u0088\u0002`\u00f6\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0002\u0010\u00f8\u0001R\u001c\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008c\u0002\u0010\u008d\u0002\u00a8\u0006\u0090\u0002"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;",
        "LM5/a;",
        "Landroid/content/Context;",
        "context",
        "LF5/f;",
        "localization",
        "La1/a;",
        "settingsManager",
        "LO0/a;",
        "privateBrowserManager",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "LC/d;",
        "extensionsManager",
        "LK0/a;",
        "plusManager",
        "LI0/d;",
        "outboundProxyManager",
        "LT0/g;",
        "protectionManager",
        "Lm3/e;",
        "bus",
        "Lv2/A;",
        "suggestionProvider",
        "Lm3/N;",
        "threading",
        "Lq4/a;",
        "fsAdapter",
        "LJ3/t;",
        "eventsManager",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Landroid/content/Context;LF5/f;La1/a;LO0/a;Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;LI0/d;LT0/g;Lm3/e;Lv2/A;Lm3/N;Lq4/a;LJ3/t;LX3/c;)V",
        "Le7/E;",
        "J0",
        "()V",
        "W",
        "",
        "s0",
        "()Z",
        "Le4/b;",
        "event",
        "G0",
        "(Le4/b;)V",
        "",
        "rule",
        "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;",
        "strategy",
        "C0",
        "(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V",
        "LT0/i;",
        "stateInfo",
        "F0",
        "(LT0/i;)V",
        "LN0/l;",
        "E0",
        "(LN0/l;)V",
        "S0",
        "userRule",
        "normalizationStrategy",
        "B0",
        "g0",
        "T",
        "Ln0/d;",
        "protectionFunctionalityState",
        "LI0/d$b$a;",
        "paramsFromOutboundProxy",
        "Lcom/adguard/corelibs/network/OutboundProxyConfig;",
        "f0",
        "(Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;",
        "sessionId",
        "Z0",
        "(Ljava/lang/String;)V",
        "sessionIdToBeClosed",
        "y0",
        "A0",
        "v0",
        "(Ljava/lang/String;)Z",
        "w0",
        "u0",
        "Ls1/d;",
        "b1",
        "(Ljava/lang/String;)Ls1/d;",
        "h0",
        "c1",
        "R",
        "x0",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "clearSensitiveData",
        "Z",
        "(Z)V",
        "W0",
        "LK2/b;",
        "d0",
        "(Ln0/d;)LK2/b;",
        "m0",
        "()LK2/b;",
        "browserProtectionConfiguration",
        "Lcom/adguard/corelibs/proxy/ProxyFilter;",
        "l0",
        "(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;",
        "e0",
        "r0",
        "(Ln0/d;)Z",
        "R0",
        "(LK2/b;)V",
        "Landroidx/lifecycle/LifecycleOwner;",
        "lifeCycleOwner",
        "Lkotlin/Function1;",
        "LC5/b;",
        "LK2/h;",
        "observer",
        "D0",
        "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;)V",
        "V0",
        "n0",
        "",
        "o0",
        "()I",
        "c0",
        "input",
        "externalLink",
        "N0",
        "(Ljava/lang/String;Z)V",
        "f1",
        "Q",
        "I0",
        "Y0",
        "Landroid/webkit/WebView;",
        "webView",
        "enabled",
        "h1",
        "(Ljava/lang/String;Landroid/webkit/WebView;Z)V",
        "t0",
        "X",
        "Lv2/p;",
        "browserDialogListener",
        "Lv2/l;",
        "fullscreenEventListener",
        "l1",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V",
        "U0",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V",
        "searchQuery",
        "X0",
        "T0",
        "L0",
        "a1",
        "Q0",
        "P0",
        "U",
        "V",
        "",
        "splashScreenStartTime",
        "a0",
        "(J)V",
        "M0",
        "Y",
        "m1",
        "openedFromExternalLink",
        "b0",
        "n1",
        "o1",
        "K0",
        "k1",
        "d1",
        "g1",
        "q0",
        "S",
        "Lcom/adguard/android/storage/Theme;",
        "p0",
        "()Lcom/adguard/android/storage/Theme;",
        "onCleared",
        "H0",
        "e1",
        "b",
        "Landroid/content/Context;",
        "c",
        "La1/a;",
        "d",
        "LO0/a;",
        "e",
        "Lcom/adguard/android/management/filtering/a;",
        "f",
        "LC/d;",
        "g",
        "LK0/a;",
        "h",
        "LI0/d;",
        "i",
        "LT0/g;",
        "j",
        "Lm3/e;",
        "k",
        "Lv2/A;",
        "l",
        "Lm3/N;",
        "Lg5/l;",
        "Lcom/adguard/android/ui/viewmodel/browser/a;",
        "m",
        "Lg5/l;",
        "i0",
        "()Lg5/l;",
        "browserNavigationLiveData",
        "LK2/a;",
        "n",
        "j0",
        "homeFragmentConfigurationLiveData",
        "",
        "o",
        "k0",
        "openedTabsLiveData",
        "Lv2/c;",
        "p",
        "Lv2/c;",
        "browserEngine",
        "LK2/c;",
        "q",
        "LK2/c;",
        "homeTabAssistant",
        "Ljava/util/HashMap;",
        "LK2/g;",
        "Lkotlin/collections/HashMap;",
        "r",
        "Ljava/util/HashMap;",
        "tabsAssistants",
        "LU0/a;",
        "s",
        "LU0/a;",
        "filteringConfigurationAssistant",
        "LU0/b;",
        "t",
        "LU0/b;",
        "outboundProxyConfigProvider",
        "value",
        "u",
        "LK2/b;",
        "i1",
        "protectionConfiguration",
        "v",
        "Lcom/adguard/corelibs/proxy/ProxyFilter;",
        "j1",
        "(Lcom/adguard/corelibs/proxy/ProxyFilter;)V",
        "proxyFilter",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "w",
        "Ljava/util/ArrayList;",
        "openedTabs",
        "x",
        "Ls1/d;",
        "selectedTab",
        "Lm3/L;",
        "y",
        "Lm3/L;",
        "singleThreadForTabs",
        "z",
        "singleThread",
        "A",
        "LC5/b;",
        "browserNavigationHolder",
        "B",
        "tabsHolder",
        "Lp3/a;",
        "C",
        "subscriptions",
        "Lm3/H;",
        "D",
        "Lm3/H;",
        "pendingDeleteTaskId",
        "E",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final E:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$d;

.field public static final F:LC3/a;


# instance fields
.field public final A:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Lcom/adguard/android/ui/viewmodel/browser/a;",
            ">;"
        }
    .end annotation
.end field

.field public final B:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Ljava/util/List<",
            "Ls1/d;",
            ">;>;"
        }
    .end annotation
.end field

.field public final C:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field

.field public D:Lm3/H;

.field public final b:Landroid/content/Context;

.field public final c:La1/a;

.field public final d:LO0/a;

.field public final e:Lcom/adguard/android/management/filtering/a;

.field public final f:LC/d;

.field public final g:LK0/a;

.field public final h:LI0/d;

.field public final i:LT0/g;

.field public final j:Lm3/e;

.field public final k:Lv2/A;

.field public final l:Lm3/N;

.field public final m:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "Lcom/adguard/android/ui/viewmodel/browser/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final n:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LK2/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final o:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "Ljava/util/List<",
            "Ls1/d;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final p:Lv2/c;

.field public final q:LK2/c;

.field public final r:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LK2/g;",
            ">;"
        }
    .end annotation
.end field

.field public final s:LU0/a;

.field public final t:LU0/b;

.field public u:LK2/b;

.field public v:Lcom/adguard/corelibs/proxy/ProxyFilter;

.field public final w:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls1/d;",
            ">;"
        }
    .end annotation
.end field

.field public x:Ls1/d;

.field public final y:Lm3/L;

.field public final z:Lm3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$d;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->E:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$d;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LF5/f;La1/a;LO0/a;Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;LI0/d;LT0/g;Lm3/e;Lv2/A;Lm3/N;Lq4/a;LJ3/t;LX3/c;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v1, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    const-string v0, "context"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "localization"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settingsManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "privateBrowserManager"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "filteringManager"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extensionsManager"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "plusManager"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outboundProxyManager"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "protectionManager"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "suggestionProvider"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fsAdapter"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventsManager"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jsonSerializer"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v0, p0

    .line 1
    invoke-direct {v0, v14}, LM5/a;-><init>(LJ3/t;)V

    .line 2
    iput-object v2, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->b:Landroid/content/Context;

    .line 3
    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->c:La1/a;

    .line 4
    iput-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->d:LO0/a;

    .line 5
    iput-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e:Lcom/adguard/android/management/filtering/a;

    .line 6
    iput-object v5, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->f:LC/d;

    .line 7
    iput-object v6, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->g:LK0/a;

    .line 8
    iput-object v7, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h:LI0/d;

    .line 9
    iput-object v9, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i:LT0/g;

    .line 10
    iput-object v10, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j:Lm3/e;

    .line 11
    iput-object v11, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->k:Lv2/A;

    .line 12
    iput-object v12, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l:Lm3/N;

    .line 13
    new-instance v1, Lg5/l;

    invoke-direct {v1}, Lg5/l;-><init>()V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 14
    new-instance v4, Lg5/l;

    invoke-direct {v4}, Lg5/l;-><init>()V

    iput-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->n:Lg5/l;

    .line 15
    new-instance v1, Lg5/l;

    invoke-direct {v1}, Lg5/l;-><init>()V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o:Lg5/l;

    .line 16
    new-instance v1, Lv2/c;

    invoke-direct {v1, v3}, Lv2/c;-><init>(LO0/a;)V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p:Lv2/c;

    .line 17
    new-instance v9, LK2/c;

    new-instance v5, LC5/b;

    const/4 v14, 0x0

    const/4 v7, 0x1

    invoke-direct {v5, v14, v7, v14}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v1, v9

    move-object/from16 v6, p11

    move v11, v7

    move-object/from16 v7, p12

    invoke-direct/range {v1 .. v7}, LK2/c;-><init>(Landroid/content/Context;LO0/a;Lg5/l;LC5/b;Lv2/A;Lm3/N;)V

    iput-object v9, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->q:LK2/c;

    .line 18
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r:Ljava/util/HashMap;

    .line 19
    new-instance v1, LU0/a;

    invoke-direct {v1, v8, v13}, LU0/a;-><init>(LF5/f;Lq4/a;)V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->s:LU0/a;

    .line 20
    new-instance v1, LU0/b;

    invoke-direct {v1, v15}, LU0/b;-><init>(LX3/c;)V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->t:LU0/b;

    .line 21
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 22
    const-string v1, "browser-tabs"

    invoke-interface {v12, v1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object v1

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 23
    const-string v1, "browser-view-model"

    invoke-interface {v12, v1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object v1

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->z:Lm3/L;

    .line 24
    new-instance v1, LC5/b;

    invoke-direct {v1, v14, v11, v14}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 25
    new-instance v1, LC5/b;

    invoke-direct {v1, v14, v11, v14}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->B:LC5/b;

    .line 26
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->C:Ljava/util/ArrayList;

    .line 27
    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$a;

    invoke-direct {v2, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$a;-><init>(Ljava/lang/Object;)V

    .line 28
    const-class v3, Le4/b;

    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    move-object/from16 p1, p10

    move-object/from16 p2, v3

    move/from16 p3, v4

    move/from16 p4, v5

    move/from16 p5, v6

    move-object/from16 p6, v2

    invoke-interface/range {p1 .. p6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$b;

    invoke-direct {v2, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$b;-><init>(Ljava/lang/Object;)V

    .line 31
    const-class v3, LN0/l;

    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    move-object/from16 p2, v3

    move-object/from16 p6, v2

    invoke-interface/range {p1 .. p6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$c;

    invoke-direct {v2, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$c;-><init>(Ljava/lang/Object;)V

    .line 34
    const-class v3, LT0/i;

    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    move-object/from16 p2, v3

    move-object/from16 p6, v2

    invoke-interface/range {p1 .. p6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->s0()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x0(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final E0(LN0/l;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$u;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$u;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->C0(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final G0(Le4/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$w;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$w;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Le4/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LN0/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->E0(LN0/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LT0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F0(LT0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Le4/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->G0(Le4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->J0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Le4/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->S0(Le4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->W0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->Z0(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Ls1/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->b1(Ljava/lang/String;)Ls1/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic O0(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->N0(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ls1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic c(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->T()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->W()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->Z(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->f0(Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p:Lv2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->b:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic l(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->s:LU0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic n(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LK2/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->q:LK2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic o()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic p(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic q(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic r(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LK2/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m0()LK2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic s(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->t:LU0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic t(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LO0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->d:LO0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/corelibs/proxy/ProxyFilter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic v(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ls1/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic w(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/L;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic x(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->k:Lv2/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z0(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y0(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'navigate to splash screen\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/a$a;

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/viewmodel/browser/a$a;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const-string v1, "Request \'navigate to splash screen\' processed"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final B0(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 8
    .line 9
    new-instance v4, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v5, "Request \'normalize protection configuration with user rule "

    .line 15
    .line 16
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v6, " for normalizationStrategy "

    .line 23
    .line 24
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v7, "\' received"

    .line 31
    .line 32
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, LC3/a;->debug(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u:LK2/b;

    .line 43
    .line 44
    if-nez v4, :cond_0

    .line 45
    .line 46
    const-string v1, "Cannot normalize user filter due to protection configuration absence"

    .line 47
    .line 48
    invoke-virtual {v3, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-virtual {v4}, LK2/b;->c()Lcom/adguard/android/management/filtering/a$c;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->a()Ljava/util/Map;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    sget-object v9, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$r;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$r;

    .line 61
    .line 62
    invoke-static {v8, v9}, Lx3/o;->a(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map$Entry;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    if-nez v8, :cond_1

    .line 67
    .line 68
    const-string v1, "Cannot normalize user filter due to it\'s absence"

    .line 69
    .line 70
    invoke-virtual {v3, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    move-object v10, v9

    .line 79
    check-cast v10, Ljava/lang/CharSequence;

    .line 80
    .line 81
    const-string v9, "\n"

    .line 82
    .line 83
    filled-new-array {v9}, [Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    const/4 v14, 0x6

    .line 88
    const/4 v15, 0x0

    .line 89
    const/4 v12, 0x0

    .line 90
    const/4 v13, 0x0

    .line 91
    invoke-static/range {v10 .. v15}, LN8/o;->D0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    sget-object v10, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$f;->c:[I

    .line 96
    .line 97
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    aget v10, v10, v11

    .line 102
    .line 103
    const/4 v11, 0x1

    .line 104
    if-eq v10, v11, :cond_3

    .line 105
    .line 106
    const/4 v11, 0x2

    .line 107
    if-ne v10, v11, :cond_2

    .line 108
    .line 109
    invoke-static {v9, v1}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    :goto_0
    move-object v10, v9

    .line 114
    goto :goto_1

    .line 115
    :cond_2
    new-instance v1, Le7/l;

    .line 116
    .line 117
    invoke-direct {v1}, Le7/l;-><init>()V

    .line 118
    .line 119
    .line 120
    throw v1

    .line 121
    :cond_3
    invoke-static {v9, v1}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    goto :goto_0

    .line 126
    :goto_1
    const/16 v17, 0x3e

    .line 127
    .line 128
    const/16 v18, 0x0

    .line 129
    .line 130
    const-string v11, "\n"

    .line 131
    .line 132
    const/4 v12, 0x0

    .line 133
    const/4 v13, 0x0

    .line 134
    const/4 v14, 0x0

    .line 135
    const/4 v15, 0x0

    .line 136
    const/16 v16, 0x0

    .line 137
    .line 138
    invoke-static/range {v10 .. v18}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->a()Ljava/util/Map;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    invoke-static {v10}, Lf7/L;->w(Ljava/util/Map;)Ljava/util/Map;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    invoke-interface {v10, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4}, LK2/b;->a()Z

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    new-instance v8, Lcom/adguard/android/management/filtering/a$c;

    .line 162
    .line 163
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->c()Lcom/adguard/android/storage/FilteringQuality;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->b()Z

    .line 168
    .line 169
    .line 170
    move-result v15

    .line 171
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->f()Z

    .line 172
    .line 173
    .line 174
    move-result v16

    .line 175
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->e()Lcom/adguard/android/management/filtering/a$c$f;

    .line 176
    .line 177
    .line 178
    move-result-object v17

    .line 179
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$c;->d()Lcom/adguard/android/management/filtering/a$d;

    .line 180
    .line 181
    .line 182
    move-result-object v18

    .line 183
    move-object v13, v8

    .line 184
    invoke-direct/range {v13 .. v18}, Lcom/adguard/android/management/filtering/a$c;-><init>(Lcom/adguard/android/storage/FilteringQuality;ZZLcom/adguard/android/management/filtering/a$c$f;Lcom/adguard/android/management/filtering/a$d;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v8, v10}, Lcom/adguard/android/management/filtering/a$c;->g(Ljava/util/Map;)V

    .line 188
    .line 189
    .line 190
    sget-object v7, Le7/E;->a:Le7/E;

    .line 191
    .line 192
    invoke-virtual {v4}, LK2/b;->b()LC/d$d;

    .line 193
    .line 194
    .line 195
    move-result-object v14

    .line 196
    invoke-virtual {v4}, LK2/b;->d()LI0/d$b$a;

    .line 197
    .line 198
    .line 199
    move-result-object v15

    .line 200
    invoke-virtual {v4}, LK2/b;->e()Ln0/d;

    .line 201
    .line 202
    .line 203
    move-result-object v16

    .line 204
    new-instance v4, LK2/b;

    .line 205
    .line 206
    move-object v11, v4

    .line 207
    invoke-direct/range {v11 .. v16}, LK2/b;-><init>(ZLcom/adguard/android/management/filtering/a$c;LC/d$d;LI0/d$b$a;Ln0/d;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v4}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i1(LK2/b;)V

    .line 211
    .line 212
    .line 213
    new-instance v4, Ljava/lang/StringBuilder;

    .line 214
    .line 215
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v1, "\' processed"

    .line 231
    .line 232
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v3, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    return-void
.end method

.method public final C0(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->B0(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->g0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final D0(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/lifecycle/LifecycleOwner;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LC5/b<",
            "LK2/h;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lifeCycleOwner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "observer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;

    .line 21
    .line 22
    invoke-direct {v1, p2, p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;-><init>(Landroidx/lifecycle/LifecycleOwner;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 29
    .line 30
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$s;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$s;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1}, Lm3/L;->b(Lt7/a;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, LC5/b;

    .line 40
    .line 41
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, LK2/g;

    .line 46
    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-virtual {p1}, LK2/g;->F()Landroidx/lifecycle/MutableLiveData;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$N;

    .line 55
    .line 56
    invoke-direct {v0, p3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$N;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/LiveData;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final F0(LT0/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$v;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$v;-><init>(LT0/i;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final H0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$x;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$x;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final I0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$y;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$y;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final J0()V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'open previous tab or finish\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h0()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x0(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "Request \'open previous tab or finish\' processed: opening tab for session "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 47
    .line 48
    sget-object v2, Lcom/adguard/android/ui/viewmodel/browser/a$c;->a:Lcom/adguard/android/ui/viewmodel/browser/a$c;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 54
    .line 55
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "Request \'open previous tab or finish\' processed: finishing browser"

    .line 61
    .line 62
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final K0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final L0(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$A;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$A;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final M0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$B;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$B;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final N0(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "input"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Z)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final P0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$D;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$D;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Q()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->z:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$g;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$g;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public final Q0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "input"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 12
    .line 13
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final R()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->D:Lm3/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lm3/H;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->D:Lm3/H;

    .line 10
    .line 11
    return-void
.end method

.method public final R0(LK2/b;)V
    .locals 3

    .line 1
    const-string v0, "Name"

    .line 2
    .line 3
    const-string v1, "Value"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$F;

    .line 14
    .line 15
    sget-object v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$F;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;

    .line 21
    .line 22
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LK2/b;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1, v2}, LU3/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final S(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$h;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$h;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final S0(Le4/b;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "Event \'storage state changed\' received, key: "

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    instance-of v2, v1, Lz1/p;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    check-cast v1, Lz1/p;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    if-nez v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v2, "Unknown storage key: "

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v0, p1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    sget-object p1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$f;->b:[I

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    aget p1, p1, v2

    .line 73
    .line 74
    const-string v2, "\' key doesn\'t influence the private browser"

    .line 75
    .line 76
    const-string v3, "Do nothing, the \'"

    .line 77
    .line 78
    packed-switch p1, :pswitch_data_0

    .line 79
    .line 80
    .line 81
    new-instance p1, Le7/l;

    .line 82
    .line 83
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 84
    .line 85
    .line 86
    throw p1

    .line 87
    :pswitch_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->T()V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :pswitch_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    :goto_1
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {v0, p1}, LC3/a;->info(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :pswitch_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :pswitch_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :goto_2
    return-void

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final T()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i:LT0/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LT0/g;->r0()Ln0/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->d0(Ln0/d;)LK2/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u:LK2/b;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i1(LK2/b;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0}, LK2/b;->e()Ln0/d;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0}, LK2/b;->d()LI0/d$b$a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v2, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->f0(Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Ljava/util/Map$Entry;

    .line 60
    .line 61
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, LK2/g;

    .line 66
    .line 67
    invoke-virtual {v3, v1, v0}, LK2/g;->N(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    return-void
.end method

.method public final T0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$H;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$H;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final U()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$i;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$i;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final U0(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lv2/l;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "input"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 12
    .line 13
    new-instance v7, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;

    .line 14
    .line 15
    move-object v1, v7

    .line 16
    move-object v2, p0

    .line 17
    move-object v3, p1

    .line 18
    move-object v4, p2

    .line 19
    move-object v5, p3

    .line 20
    move-object v6, p4

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v7}, Lm3/P;->d(Lt7/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final V()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$j;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$j;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final V0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$J;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$J;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final W()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->d:LO0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LO0/a;->Z7()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final W0()V
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'provide opened tabs\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->B:LC5/b;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    move-object v4, v3

    .line 32
    check-cast v4, Ls1/d;

    .line 33
    .line 34
    invoke-virtual {v4}, Ls1/d;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    xor-int/lit8 v4, v4, 0x1

    .line 39
    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o:Lg5/l;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->B:LC5/b;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 57
    .line 58
    const-string v1, "Request \'provide opened tabs\' processed"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$k;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$k;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final X0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$K;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$K;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$l;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$l;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Y0(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$L;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$L;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final Z(Z)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "close all tabs, clear sensitive data and open home screen"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "close all tabs and open home screen"

    .line 7
    .line 8
    :goto_0
    sget-object v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "Request \'"

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v4, "\' received"

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, LC3/a;->debug(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 36
    .line 37
    new-instance v2, Ljava/util/ArrayList;

    .line 38
    .line 39
    const/16 v4, 0xa

    .line 40
    .line 41
    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Ls1/d;

    .line 63
    .line 64
    invoke-virtual {v4}, Ls1/d;->g()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->Z0(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    if-eqz p1, :cond_3

    .line 93
    .line 94
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->d:LO0/a;

    .line 95
    .line 96
    invoke-interface {v1}, LO0/a;->Z8()V

    .line 97
    .line 98
    .line 99
    :cond_3
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 100
    .line 101
    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/a$b;

    .line 102
    .line 103
    invoke-direct {v2, p1}, Lcom/adguard/android/ui/viewmodel/browser/a$b;-><init>(Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 112
    .line 113
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sget-object p1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 117
    .line 118
    new-instance v1, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v0, "\' processed"

    .line 130
    .line 131
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method public final Z0(Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'remove tab and cancel session\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LK2/g;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, LK2/g;->E()V

    .line 20
    .line 21
    .line 22
    sget-object v1, Le7/E;->a:Le7/E;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v1, v2

    .line 26
    :goto_0
    if-nez v1, :cond_1

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v3, "Failed to remove assistant for session "

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    move-object v3, v1

    .line 65
    check-cast v3, Ls1/d;

    .line 66
    .line 67
    invoke-virtual {v3}, Ls1/d;->g()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {v3, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move-object v1, v2

    .line 79
    :goto_1
    check-cast v1, Ls1/d;

    .line 80
    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {v0}, Ls1/d;->g()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    move-object v0, v2

    .line 98
    :goto_2
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_6

    .line 103
    .line 104
    iput-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 105
    .line 106
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-static {p1}, Lf7/q;->y0(Ljava/util/List;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Ls1/d;

    .line 113
    .line 114
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 115
    .line 116
    if-eqz p1, :cond_6

    .line 117
    .line 118
    invoke-virtual {p1}, Ls1/d;->g()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_6

    .line 123
    .line 124
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p:Lv2/c;

    .line 125
    .line 126
    invoke-virtual {v0, p1}, Lv2/c;->k(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_5
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 131
    .line 132
    new-instance v1, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v2, "Failed to remove tab for session "

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {v0, p1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_6
    :goto_3
    sget-object p1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 153
    .line 154
    const-string v0, "Request \'remove tab and cancel session\' processed"

    .line 155
    .line 156
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public final a0(J)V
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr v0, p1

    .line 6
    const-wide/16 p1, 0x6d6

    .line 7
    .line 8
    sub-long/2addr p1, v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    invoke-static {p1, p2, v2, v3}, Lz7/l;->d(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    sget-object v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 16
    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v4, "Closing splash screen: elapsed="

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, "ms, remainingDelay="

    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, "ms"

    .line 39
    .line 40
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v2, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 51
    .line 52
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$m;

    .line 53
    .line 54
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$m;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v0, p1, p2, v1}, Lm3/P;->a(JLt7/a;)Lm3/H;

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final a1(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$M;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$M;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b0(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;-><init>(Ljava/lang/String;ZLcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b1(Ljava/lang/String;)Ls1/d;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-object v3, v1

    .line 22
    check-cast v3, Ls1/d;

    .line 23
    .line 24
    invoke-virtual {v3}, Ls1/d;->g()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-static {v4, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    invoke-virtual {v3}, Ls1/d;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-object v1, v2

    .line 42
    :goto_0
    check-cast v1, Ls1/d;

    .line 43
    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v3, "Pending delete tab for session "

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p1, " not found"

    .line 62
    .line 63
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {v0, p1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-object v2

    .line 74
    :cond_2
    const/4 p1, 0x0

    .line 75
    invoke-virtual {v1, p1}, Ls1/d;->n(Z)V

    .line 76
    .line 77
    .line 78
    return-object v1
.end method

.method public final c0(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$o;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$o;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l:Lm3/N;

    .line 5
    .line 6
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$O;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$O;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, 0x1388

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1}, Lm3/P;->a(JLt7/a;)Lm3/H;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->D:Lm3/H;

    .line 22
    .line 23
    return-void
.end method

.method public final d0(Ln0/d;)LK2/b;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->g:LK0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LK0/a;->cb()LN0/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LM0/a;->a(LN0/k;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e:Lcom/adguard/android/management/filtering/a;

    .line 12
    .line 13
    invoke-interface {v0, v2}, Lcom/adguard/android/management/filtering/a;->a9(Z)Lcom/adguard/android/management/filtering/a$c;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    new-instance v0, LK2/b;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->f:LC/d;

    .line 20
    .line 21
    invoke-interface {v1, v2}, LC/d;->b(Z)LC/d$d;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h:LI0/d;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r0(Ln0/d;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    invoke-interface {v1, v5}, LI0/d;->b(Z)LI0/d$b;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, LI0/d$b;->a()LI0/d$b$a;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    move-object v1, v0

    .line 40
    move-object v6, p1

    .line 41
    invoke-direct/range {v1 .. v6}, LK2/b;-><init>(ZLcom/adguard/android/management/filtering/a$c;LC/d$d;LI0/d$b$a;Ln0/d;)V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public final d1(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$P;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$P;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'create and set ProxyFilter\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->s:LU0/a;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->b:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {p1}, LK2/b;->c()Lcom/adguard/android/management/filtering/a$c;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {p1}, LK2/b;->b()LC/d$d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v2, v3, v4, p1}, LU0/a;->h(Landroid/content/Context;Lcom/adguard/android/management/filtering/a$c;LC/d$d;)Lcom/adguard/corelibs/proxy/FilteringConfig;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v1, p1}, Lcom/adguard/corelibs/proxy/ProxyFilter;-><init>(Lcom/adguard/corelibs/proxy/FilteringConfig;)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Request \'create and set ProxyFilter\' processed, returning new ProxyFilter "

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j1(Lcom/adguard/corelibs/proxy/ProxyFilter;)V

    .line 50
    .line 51
    .line 52
    return-object v1
.end method

.method public final e1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$Q;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$Q;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f0(Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r0(Ln0/d;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->t:LU0/b;

    .line 12
    .line 13
    invoke-virtual {p1}, Ln0/d;->c()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Ln0/d;->d()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Ln0/d;->b()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, v1, v2, p1}, LU0/b;->c(ILjava/lang/String;Ljava/lang/String;)LI0/c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    if-eqz p2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p2}, LI0/d$b$a;->a()LI0/c;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object p1, v0

    .line 38
    :goto_0
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-static {p1}, LI0/a;->a(LI0/c;)Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :cond_2
    return-object v0
.end method

.method public final f1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$R;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$R;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final g0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e:Lcom/adguard/android/management/filtering/a;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->j2(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final g1(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$S;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$S;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    move-object v3, v2

    .line 26
    check-cast v3, Ls1/d;

    .line 27
    .line 28
    invoke-virtual {v3}, Ls1/d;->f()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Ls1/d;

    .line 53
    .line 54
    sget-object v2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 55
    .line 56
    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    new-instance v4, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v5, "Finalizing pending delete tab for session "

    .line 66
    .line 67
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, LC3/a;->debug(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->Z0(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 88
    .line 89
    new-instance v3, Lcom/adguard/android/ui/viewmodel/browser/a$l;

    .line 90
    .line 91
    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-direct {v3, v1}, Lcom/adguard/android/ui/viewmodel/browser/a$l;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 102
    .line 103
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    return-void
.end method

.method public final h1(Ljava/lang/String;Landroid/webkit/WebView;Z)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "webView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 12
    .line 13
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Landroid/webkit/WebView;Z)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final i0()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "Lcom/adguard/android/ui/viewmodel/browser/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i1(LK2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u:LK2/b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R0(LK2/b;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j0()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "LK2/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->n:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j1(Lcom/adguard/corelibs/proxy/ProxyFilter;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "Setting new ProxyFilter: [old="

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", new="

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "]"

    .line 36
    .line 37
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-static {v1}, Lx3/f;->a(Ljava/io/Closeable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 55
    .line 56
    const-string p1, "New ProxyFilter has been set"

    .line 57
    .line 58
    invoke-virtual {v0, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final k0()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "Ljava/util/List<",
            "Ls1/d;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k1(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final l0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'get or create and set ProxyFilter\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance p1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Request \'get or create and set ProxyFilter\' processed, returning previously created ProxyFilter "

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_0
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v2, "Request \'get or create and set ProxyFilter\' processed, returning new ProxyFilter "

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object p1
.end method

.method public final l1(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lv2/l;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final m0()LK2/b;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    const-string v1, "Request \'get or create protection configuration\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u:LK2/b;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const-string v2, "Request \'get or create protection configuration\' processed, returning previously created protection configuration"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, LC3/a;->debug(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i:LT0/g;

    .line 19
    .line 20
    invoke-virtual {v1}, LT0/g;->r0()Ln0/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->d0(Ln0/d;)LK2/b;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i1(LK2/b;)V

    .line 29
    .line 30
    .line 31
    const-string v2, "Request \'get or create protection configuration\' processed, returning new protection configuration"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, LC3/a;->debug(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public final m1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$W;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$W;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final n0(Ljava/lang/String;)Ls1/d;
    .locals 3

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    move-object v2, v1

    .line 23
    check-cast v2, Ls1/d;

    .line 24
    .line 25
    invoke-virtual {v2}, Ls1/d;->g()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    :goto_0
    check-cast v1, Ls1/d;

    .line 38
    .line 39
    return-object v1
.end method

.method public final n1(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final o0()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/util/Collection;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ls1/d;

    .line 30
    .line 31
    invoke-virtual {v1}, Ls1/d;->f()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    xor-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    if-gez v2, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lf7/q;->v()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    :goto_1
    return v2
.end method

.method public final o1(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$Y;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$Y;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCleared()V
    .locals 5

    .line 1
    invoke-super {p0}, LM5/c;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j:Lm3/e;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->C:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 18
    .line 19
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final p0()Lcom/adguard/android/storage/Theme;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->c:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final q0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->z:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$p;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$p;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r0(Ln0/d;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ln0/d;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ln0/d;->e()Lcom/adguard/kit/integration/WorkState;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lcom/adguard/kit/integration/WorkState;->CollectiveWork:Lcom/adguard/kit/integration/WorkState;

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1
.end method

.method public final s0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->c:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$f;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_3

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v0, Le7/l;

    .line 29
    .line 30
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_0
    sget-object v0, Lg5/t;->a:Lg5/t;

    .line 35
    .line 36
    invoke-virtual {v0}, Lg5/t;->a()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v1, 0x0

    .line 42
    :cond_3
    :goto_1
    return v1
.end method

.method public final t0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "input"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y:Lm3/L;

    .line 12
    .line 13
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$q;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$q;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final u0(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-object v3, v1

    .line 22
    check-cast v3, Ls1/d;

    .line 23
    .line 24
    invoke-virtual {v3}, Ls1/d;->g()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {v3, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move-object v1, v2

    .line 36
    :goto_0
    check-cast v1, Ls1/d;

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 41
    .line 42
    new-instance v1, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v2, "Tab for session "

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, " not found"

    .line 56
    .line 57
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    return p1

    .line 69
    :cond_2
    const/4 v0, 0x1

    .line 70
    invoke-virtual {v1, v0}, Ls1/d;->n(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    goto :goto_1

    .line 82
    :cond_3
    move-object v1, v2

    .line 83
    :goto_1
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_6

    .line 88
    .line 89
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-interface {p1, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :cond_4
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    move-object v3, v1

    .line 110
    check-cast v3, Ls1/d;

    .line 111
    .line 112
    invoke-virtual {v3}, Ls1/d;->f()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    xor-int/2addr v3, v0

    .line 117
    if-eqz v3, :cond_4

    .line 118
    .line 119
    move-object v2, v1

    .line 120
    :cond_5
    check-cast v2, Ls1/d;

    .line 121
    .line 122
    iput-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 123
    .line 124
    if-eqz v2, :cond_6

    .line 125
    .line 126
    invoke-virtual {v2}, Ls1/d;->g()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_6

    .line 131
    .line 132
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p:Lv2/c;

    .line 133
    .line 134
    invoke-virtual {v1, p1}, Lv2/c;->k(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    :cond_6
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->c1()V

    .line 138
    .line 139
    .line 140
    return v0
.end method

.method public final v0(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 10
    .line 11
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/a$e;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Lcom/adguard/android/ui/viewmodel/browser/a$e;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public final w0(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 10
    .line 11
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/a$f;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Lcom/adguard/android/ui/viewmodel/browser/a$f;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->W0()V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    return p1
.end method

.method public final x0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Request \'navigate to existing tab for session "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v3, " and finish tab for session "

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v4, "\' received"

    .line 25
    .line 26
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    move-object v4, v1

    .line 53
    check-cast v4, Ls1/d;

    .line 54
    .line 55
    invoke-virtual {v4}, Ls1/d;->g()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-static {v4, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/4 v1, 0x0

    .line 67
    :goto_0
    check-cast v1, Ls1/d;

    .line 68
    .line 69
    if-nez v1, :cond_2

    .line 70
    .line 71
    sget-object p2, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 72
    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v1, "Cannot find a tab with id "

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p2, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_2
    iput-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x:Ls1/d;

    .line 95
    .line 96
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p:Lv2/c;

    .line 97
    .line 98
    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, v1}, Lv2/c;->k(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 106
    .line 107
    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/a$h;

    .line 108
    .line 109
    invoke-direct {v1, p1, p2}, Lcom/adguard/android/ui/viewmodel/browser/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 116
    .line 117
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 123
    .line 124
    new-instance v1, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string p1, "\' processed"

    .line 142
    .line 143
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {v0, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public final y0(Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->F:LC3/a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Request \'navigate to home screen and finish tab for session "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v3, "\' received"

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 29
    .line 30
    new-instance v3, Lcom/adguard/android/ui/viewmodel/browser/a$i;

    .line 31
    .line 32
    invoke-direct {v3, p1}, Lcom/adguard/android/ui/viewmodel/browser/a$i;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m:Lg5/l;

    .line 39
    .line 40
    iget-object v3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A:LC5/b;

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p1, "\' processed"

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method
