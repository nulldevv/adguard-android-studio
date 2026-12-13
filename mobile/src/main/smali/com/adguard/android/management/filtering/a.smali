.class public interface abstract Lcom/adguard/android/management/filtering/a;
.super Ljava/lang/Object;
.source "FilteringManager.kt"

# interfaces
.implements LM3/b;
.implements LV/e;
.implements LV/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/filtering/a$a;,
        Lcom/adguard/android/management/filtering/a$b;,
        Lcom/adguard/android/management/filtering/a$c;,
        Lcom/adguard/android/management/filtering/a$d;,
        Lcom/adguard/android/management/filtering/a$e;,
        Lcom/adguard/android/management/filtering/a$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0010\t\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008v\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008f\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u000b\u00f4\u0001g\u00f6\u0001\u00f1\u0001\u0094\u0002\u0095\u0002J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\t\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0019\u0010\u000b\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\nH&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\r\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\nH&\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0019\u0010\u000e\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u000e\u0010\u0008J\u0019\u0010\u000f\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u0019\u0010\u0010\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0010\u0010\u0008J\u0019\u0010\u0012\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0011H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u001d\u0010#\u001a\u00020\u00062\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00040!H&\u00a2\u0006\u0004\u0008#\u0010$J%\u0010%\u001a\u00020\u00062\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140!2\u0006\u0010\u0017\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020\nH&\u00a2\u0006\u0004\u0008(\u0010\u000cJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\'\u001a\u00020\nH&\u00a2\u0006\u0004\u0008*\u0010+J\u001b\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0,H&\u00a2\u0006\u0004\u0008.\u0010/J!\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u0016H&\u00a2\u0006\u0004\u00081\u00102J)\u00105\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\nH&\u00a2\u0006\u0004\u00085\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008:\u0010;J#\u0010?\u001a\u0006\u0012\u0002\u0008\u00030>2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008?\u0010@J)\u0010B\u001a\u0006\u0012\u0002\u0008\u00030>2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010=\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008B\u0010CJ\u0013\u0010D\u001a\u0006\u0012\u0002\u0008\u00030>H&\u00a2\u0006\u0004\u0008D\u0010EJ\u001b\u0010F\u001a\u0006\u0012\u0002\u0008\u00030>2\u0006\u0010<\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008F\u0010GJ#\u0010I\u001a\u0006\u0012\u0002\u0008\u00030>2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008I\u0010@J)\u0010J\u001a\u0006\u0012\u0002\u0008\u00030>2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010H\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008J\u0010CJ\u001b\u0010K\u001a\u0006\u0012\u0002\u0008\u00030>2\u0006\u0010<\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008K\u0010GJ\u0013\u0010L\u001a\u0006\u0012\u0002\u0008\u00030>H&\u00a2\u0006\u0004\u0008L\u0010EJ\u000f\u0010M\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008M\u0010;J\u000f\u0010N\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008N\u0010;J\u000f\u0010O\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008O\u0010;J\u000f\u0010P\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008P\u0010;J\u000f\u0010Q\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008Q\u0010;J\u0019\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010R\u001a\u00020\nH&\u00a2\u0006\u0004\u0008T\u0010UJ\u0019\u0010V\u001a\u0004\u0018\u00010S2\u0006\u0010R\u001a\u00020\nH&\u00a2\u0006\u0004\u0008V\u0010UJ\u0019\u0010X\u001a\u0004\u0018\u00010\u00142\u0006\u0010W\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008X\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u00042\u0006\u0010W\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008Z\u0010[J\u001d\u0010\\\u001a\u0008\u0012\u0004\u0012\u00020\u00140!2\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008\\\u0010]J#\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040^2\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008_\u0010`J\u000f\u0010a\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008a\u0010bJ\u0015\u0010c\u001a\u0008\u0012\u0004\u0012\u00020\u00040!H&\u00a2\u0006\u0004\u0008c\u0010dJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008g\u0010hJ\u0017\u0010i\u001a\u00020f2\u0006\u0010e\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008i\u0010hJ\u001d\u0010k\u001a\u0008\u0012\u0004\u0012\u00020\u00140j2\u0006\u0010e\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008k\u0010lJ\u000f\u0010m\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008m\u0010;J\u0017\u0010p\u001a\u00020\u00062\u0006\u0010o\u001a\u00020nH&\u00a2\u0006\u0004\u0008p\u0010qJ\u0017\u0010s\u001a\u00020\u00062\u0006\u0010o\u001a\u00020rH&\u00a2\u0006\u0004\u0008s\u0010tJ\u0017\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&\u00a2\u0006\u0004\u0008v\u0010\u000cJ\u0017\u0010w\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&\u00a2\u0006\u0004\u0008w\u0010\u000cJ\u0017\u0010x\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&\u00a2\u0006\u0004\u0008x\u0010\u000cJ\u0017\u0010y\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&\u00a2\u0006\u0004\u0008y\u0010\u000cJ\u000f\u0010z\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008z\u0010bJ\u000f\u0010{\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008{\u0010;J\u000f\u0010|\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008|\u0010;J\u000f\u0010}\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008}\u0010bJ\u000f\u0010~\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008~\u0010bJ/\u0010\u0081\u0001\u001a\u00020\u00062\u000c\u0010\u007f\u001a\u0008\u0012\u0004\u0012\u00020\n0!2\r\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\n0!H&\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001R \u0010\u0086\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0083\u0001\u0010b\"\u0006\u0008\u0084\u0001\u0010\u0085\u0001R \u0010\u0089\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0087\u0001\u0010b\"\u0006\u0008\u0088\u0001\u0010\u0085\u0001R \u0010\u008c\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008a\u0001\u0010b\"\u0006\u0008\u008b\u0001\u0010\u0085\u0001R\"\u0010\u0092\u0001\u001a\u00030\u008d\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001\"\u0006\u0008\u0090\u0001\u0010\u0091\u0001R \u0010\u0095\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0093\u0001\u0010b\"\u0006\u0008\u0094\u0001\u0010\u0085\u0001R \u0010\u0098\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0096\u0001\u0010b\"\u0006\u0008\u0097\u0001\u0010\u0085\u0001R\"\u0010\u009e\u0001\u001a\u00030\u0099\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009a\u0001\u0010\u009b\u0001\"\u0006\u0008\u009c\u0001\u0010\u009d\u0001R \u0010\u00a1\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009f\u0001\u0010b\"\u0006\u0008\u00a0\u0001\u0010\u0085\u0001R\u0017\u0010\u00a4\u0001\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R \u0010\u00a7\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00a5\u0001\u0010b\"\u0006\u0008\u00a6\u0001\u0010\u0085\u0001R\u0017\u0010\u00a9\u0001\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a8\u0001\u0010\u00a3\u0001R \u0010\u00ac\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00aa\u0001\u0010b\"\u0006\u0008\u00ab\u0001\u0010\u0085\u0001R\u0017\u0010\u00af\u0001\u001a\u00020\n8&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001R \u0010\u00b2\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00b0\u0001\u0010b\"\u0006\u0008\u00b1\u0001\u0010\u0085\u0001R \u0010\u00b5\u0001\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00b3\u0001\u0010\u00ae\u0001\"\u0005\u0008\u00b4\u0001\u0010\u000cR \u0010\u00b8\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00b6\u0001\u0010b\"\u0006\u0008\u00b7\u0001\u0010\u0085\u0001R \u0010\u00bb\u0001\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00b9\u0001\u0010\u00ae\u0001\"\u0005\u0008\u00ba\u0001\u0010\u000cR \u0010\u00be\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00bc\u0001\u0010b\"\u0006\u0008\u00bd\u0001\u0010\u0085\u0001R \u0010\u00c1\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00bf\u0001\u0010b\"\u0006\u0008\u00c0\u0001\u0010\u0085\u0001R \u0010\u00c4\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c2\u0001\u0010b\"\u0006\u0008\u00c3\u0001\u0010\u0085\u0001R \u0010\u00c7\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c5\u0001\u0010b\"\u0006\u0008\u00c6\u0001\u0010\u0085\u0001R \u0010\u00ca\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c8\u0001\u0010b\"\u0006\u0008\u00c9\u0001\u0010\u0085\u0001R \u0010\u00cd\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00cb\u0001\u0010b\"\u0006\u0008\u00cc\u0001\u0010\u0085\u0001R \u0010\u00d0\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ce\u0001\u0010b\"\u0006\u0008\u00cf\u0001\u0010\u0085\u0001R \u0010\u00d3\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d1\u0001\u0010b\"\u0006\u0008\u00d2\u0001\u0010\u0085\u0001R!\u0010\u00d7\u0001\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d4\u0001\u0010\u00a3\u0001\"\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R \u0010\u00db\u0001\u001a\u00020\u00118&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00d8\u0001\u0010\u00d9\u0001\"\u0005\u0008\u00da\u0001\u0010\u0013R \u0010\u00de\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00dc\u0001\u0010b\"\u0006\u0008\u00dd\u0001\u0010\u0085\u0001R!\u0010\u00e1\u0001\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00df\u0001\u0010\u00a3\u0001\"\u0006\u0008\u00e0\u0001\u0010\u00d6\u0001R!\u0010\u00e4\u0001\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00e2\u0001\u0010\u00a3\u0001\"\u0006\u0008\u00e3\u0001\u0010\u00d6\u0001R \u0010\u00e7\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e5\u0001\u0010b\"\u0006\u0008\u00e6\u0001\u0010\u0085\u0001R \u0010\u00ea\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e8\u0001\u0010b\"\u0006\u0008\u00e9\u0001\u0010\u0085\u0001R \u0010\u00ed\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00eb\u0001\u0010b\"\u0006\u0008\u00ec\u0001\u0010\u0085\u0001R \u0010\u00f0\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ee\u0001\u0010b\"\u0006\u0008\u00ef\u0001\u0010\u0085\u0001R \u0010\u00f3\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00f1\u0001\u0010b\"\u0006\u0008\u00f2\u0001\u0010\u0085\u0001R\u001c\u0010\u00f5\u0001\u001a\u0008\u0012\u0004\u0012\u00020\n0!8&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00f4\u0001\u0010dR\u001c\u0010\u00f7\u0001\u001a\u0008\u0012\u0004\u0012\u00020\n0!8&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00f6\u0001\u0010dR \u0010\u00fa\u0001\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00f8\u0001\u0010b\"\u0006\u0008\u00f9\u0001\u0010\u0085\u0001R \u0010\u00fd\u0001\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00fb\u0001\u0010\u00ae\u0001\"\u0005\u0008\u00fc\u0001\u0010\u000cR \u0010\u0080\u0002\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00fe\u0001\u0010\u00ae\u0001\"\u0005\u0008\u00ff\u0001\u0010\u000cR\'\u0010\u0085\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040j8&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0081\u0002\u0010\u0082\u0002\"\u0006\u0008\u0083\u0002\u0010\u0084\u0002R \u0010\u0088\u0002\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0086\u0002\u0010b\"\u0006\u0008\u0087\u0002\u0010\u0085\u0001R\u001c\u0010\u008a\u0002\u001a\u0008\u0012\u0004\u0012\u00020\n0!8&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0089\u0002\u0010dR\u001c\u0010\u008c\u0002\u001a\u0008\u0012\u0004\u0012\u00020\n0!8&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u008b\u0002\u0010dR \u0010\u008f\u0002\u001a\u00020\u00168&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008d\u0002\u0010b\"\u0006\u0008\u008e\u0002\u0010\u0085\u0001R\u0018\u0010\u0093\u0002\u001a\u00030\u0090\u00028&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0091\u0002\u0010\u0092\u0002\u00a8\u0006\u0096\u0002"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/a;",
        "LM3/b;",
        "LV/e;",
        "LV/d;",
        "",
        "value",
        "Le7/E;",
        "b7",
        "(Ljava/lang/Integer;)V",
        "c5",
        "",
        "x5",
        "(Ljava/lang/String;)V",
        "b4",
        "Qa",
        "qa",
        "i8",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "Da",
        "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V",
        "Lp1/d;",
        "filterWithMeta",
        "",
        "enabled",
        "Y9",
        "(Lp1/d;Z)V",
        "trusted",
        "A6",
        "Lcom/adguard/android/model/filter/FilterGroup;",
        "group",
        "Q4",
        "(Lcom/adguard/android/model/filter/FilterGroup;)V",
        "ja",
        "",
        "filterIds",
        "L9",
        "(Ljava/util/List;)V",
        "k4",
        "(Ljava/util/List;Z)V",
        "url",
        "o3",
        "LD/a;",
        "g7",
        "(Ljava/lang/String;)LD/a;",
        "",
        "LF/a;",
        "C1",
        "()Ljava/util/Map;",
        "filterInfo",
        "r5",
        "(LD/a;Z)Lp1/d;",
        "position",
        "filterBody",
        "c4",
        "(Lp1/d;ILjava/lang/String;)Lp1/d;",
        "LD/c;",
        "qb",
        "(Lp1/d;)LD/c;",
        "V3",
        "()V",
        "uid",
        "blockAds",
        "Lm3/s;",
        "t6",
        "(IZ)Lm3/s;",
        "uids",
        "p5",
        "(Ljava/util/List;Z)Lm3/s;",
        "s9",
        "()Lm3/s;",
        "Q6",
        "(I)Lm3/s;",
        "filterTraffic",
        "O5",
        "w7",
        "d7",
        "X4",
        "rb",
        "u9",
        "pb",
        "R9",
        "f5",
        "packageName",
        "LD1/g;",
        "Sa",
        "(Ljava/lang/String;)LD1/g;",
        "L8",
        "id",
        "L3",
        "(I)Lp1/d;",
        "t0",
        "(I)Ljava/lang/Integer;",
        "X5",
        "(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;",
        "Le7/n;",
        "I8",
        "(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n;",
        "f8",
        "()Z",
        "G6",
        "()Ljava/util/List;",
        "fullFunctionalityAvailable",
        "Lcom/adguard/android/management/filtering/a$c;",
        "b",
        "(Z)Lcom/adguard/android/management/filtering/a$c;",
        "a9",
        "",
        "va",
        "(Z)Ljava/util/Set;",
        "B5",
        "LD/g;",
        "filteringSettings",
        "j6",
        "(LD/g;)V",
        "LD/h;",
        "Fa",
        "(LD/h;)V",
        "rule",
        "h0",
        "g3",
        "j1",
        "E1",
        "D0",
        "q5",
        "O8",
        "m",
        "C0",
        "rules",
        "disabledRules",
        "b1",
        "(Ljava/util/List;Ljava/util/List;)V",
        "p0",
        "c6",
        "(Z)V",
        "adBlockingEnabled",
        "u",
        "H7",
        "annoyancesBlockingEnabled",
        "j3",
        "i5",
        "browsingSecurityEnabled",
        "",
        "Z2",
        "()J",
        "setBrowsingSecurityRecommendedUpdateTime",
        "(J)V",
        "browsingSecurityRecommendedUpdateTime",
        "T0",
        "e9",
        "languageSpecificAdBlockingEnabled",
        "I2",
        "ub",
        "stealthModeEnabled",
        "Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "J5",
        "()Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "m6",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;)V",
        "stealthModeLevel",
        "O0",
        "E6",
        "selfDestructingFirstPartyCookie",
        "X0",
        "()I",
        "firstPartyCookieValue",
        "C",
        "A4",
        "selfDestructingThirdPartyCookie",
        "H",
        "thirdPartyCookieValue",
        "V2",
        "ba",
        "hideUserAgent",
        "t3",
        "()Ljava/lang/String;",
        "customUserAgent",
        "h",
        "w9",
        "hideIpAddress",
        "t2",
        "setCustomIpAddress",
        "customIpAddress",
        "A3",
        "j7",
        "hideRefererFromThirdParties",
        "k0",
        "a3",
        "customReferer",
        "y1",
        "B7",
        "blockLocation",
        "m2",
        "W5",
        "blockPushApi",
        "A",
        "Q3",
        "blockWebRtc",
        "i0",
        "s5",
        "disableThirdPartyRequestsAuthorization",
        "G3",
        "l6",
        "disableCacheForThirdPartyRequests",
        "B2",
        "N8",
        "removeXClientDataHeader",
        "g1",
        "c9",
        "protectFromDpi",
        "b0",
        "sa",
        "clientHelloSplitFragmentEnabled",
        "p1",
        "setClientHelloSplitFragmentSize",
        "(I)V",
        "clientHelloSplitFragmentSize",
        "m1",
        "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "setClientHelloSplitStrategy",
        "clientHelloSplitStrategy",
        "S0",
        "Q5",
        "httpSplitFragmentEnabled",
        "Q0",
        "setHttpSplitFragmentSize",
        "httpSplitFragmentSize",
        "n1",
        "setSplitDelayMs",
        "splitDelayMs",
        "x0",
        "h6",
        "httpSpaceJuggling",
        "H2",
        "f9",
        "increaseFirstPacketSize",
        "H1",
        "l9",
        "sendDoNotTrackSignals",
        "o",
        "r4",
        "hideSearchQuery",
        "d",
        "j2",
        "userFiltersEnabled",
        "a",
        "allUserRules",
        "c",
        "disabledUserRules",
        "j",
        "G5",
        "allowListEnabled",
        "D8",
        "v9",
        "allowListRules",
        "x3",
        "R1",
        "disabledAllowListRules",
        "p7",
        "()Ljava/util/Set;",
        "setAnnoyanceFilterIdsWithConsentReceived",
        "(Ljava/util/Set;)V",
        "annoyanceFilterIdsWithConsentReceived",
        "getUsefulAdsEnabled",
        "F5",
        "usefulAdsEnabled",
        "bb",
        "filterTrafficDefaultExclusions",
        "g9",
        "blockAdsDefaultExclusions",
        "k1",
        "P8",
        "writeHar",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "G0",
        "()Lcom/adguard/android/storage/FilteringQuality;",
        "filteringQuality",
        "e",
        "f",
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
.field public static final b:Lcom/adguard/android/management/filtering/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/filtering/a$b;->a:Lcom/adguard/android/management/filtering/a$b;

    .line 2
    .line 3
    sput-object v0, Lcom/adguard/android/management/filtering/a;->b:Lcom/adguard/android/management/filtering/a$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract A()Z
.end method

.method public abstract A3()Z
.end method

.method public abstract A4(Z)V
.end method

.method public abstract A6(Lp1/d;Z)V
.end method

.method public abstract B2()Z
.end method

.method public abstract B5()V
.end method

.method public abstract B7(Z)V
.end method

.method public abstract C()Z
.end method

.method public abstract C0()Z
.end method

.method public abstract C1()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LF/a;",
            ">;"
        }
    .end annotation
.end method

.method public abstract D0()Z
.end method

.method public abstract D8()Ljava/lang/String;
.end method

.method public abstract Da(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V
.end method

.method public abstract E1(Ljava/lang/String;)V
.end method

.method public abstract E6(Z)V
.end method

.method public abstract F5(Z)V
.end method

.method public abstract Fa(LD/h;)V
.end method

.method public abstract G0()Lcom/adguard/android/storage/FilteringQuality;
.end method

.method public abstract G3()Z
.end method

.method public abstract G5(Z)V
.end method

.method public abstract G6()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract H()I
.end method

.method public abstract H1()Z
.end method

.method public abstract H2()Z
.end method

.method public abstract H7(Z)V
.end method

.method public abstract I2()Z
.end method

.method public abstract I8(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/model/filter/FilterGroup;",
            ")",
            "Le7/n<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract J5()Lcom/adguard/android/management/filtering/StealthModeLevel;
.end method

.method public abstract L3(I)Lp1/d;
.end method

.method public abstract L8(Ljava/lang/String;)LD1/g;
.end method

.method public abstract L9(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract N8(Z)V
.end method

.method public abstract O0()Z
.end method

.method public abstract O5(IZ)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract O8()V
.end method

.method public abstract P8(Z)V
.end method

.method public abstract Q0()I
.end method

.method public abstract Q3(Z)V
.end method

.method public abstract Q4(Lcom/adguard/android/model/filter/FilterGroup;)V
.end method

.method public abstract Q5(Z)V
.end method

.method public abstract Q6(I)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract Qa(Ljava/lang/Integer;)V
.end method

.method public abstract R1(Ljava/lang/String;)V
.end method

.method public abstract R9()V
.end method

.method public abstract S0()Z
.end method

.method public abstract Sa(Ljava/lang/String;)LD1/g;
.end method

.method public abstract T0()Z
.end method

.method public abstract V2()Z
.end method

.method public abstract V3()V
.end method

.method public abstract W5(Z)V
.end method

.method public abstract X0()I
.end method

.method public abstract X4()Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/model/filter/FilterGroup;",
            ")",
            "Ljava/util/List<",
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end method

.method public abstract Y9(Lp1/d;Z)V
.end method

.method public abstract Z2()J
.end method

.method public abstract a()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract a3(Ljava/lang/String;)V
.end method

.method public abstract a9(Z)Lcom/adguard/android/management/filtering/a$c;
.end method

.method public abstract b(Z)Lcom/adguard/android/management/filtering/a$c;
.end method

.method public abstract b0()Z
.end method

.method public abstract b1(Ljava/util/List;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract b4(Ljava/lang/String;)V
.end method

.method public abstract b7(Ljava/lang/Integer;)V
.end method

.method public abstract ba(Z)V
.end method

.method public abstract bb()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c4(Lp1/d;ILjava/lang/String;)Lp1/d;
.end method

.method public abstract c5(Ljava/lang/Integer;)V
.end method

.method public abstract c6(Z)V
.end method

.method public abstract c9(Z)V
.end method

.method public abstract d()Z
.end method

.method public abstract d7(I)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract e9(Z)V
.end method

.method public abstract f5()V
.end method

.method public abstract f8()Z
.end method

.method public abstract f9(Z)V
.end method

.method public abstract g1()Z
.end method

.method public abstract g3(Ljava/lang/String;)V
.end method

.method public abstract g7(Ljava/lang/String;)LD/a;
.end method

.method public abstract g9()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract h()Z
.end method

.method public abstract h0(Ljava/lang/String;)V
.end method

.method public abstract h6(Z)V
.end method

.method public abstract i0()Z
.end method

.method public abstract i5(Z)V
.end method

.method public abstract i8(Ljava/lang/Integer;)V
.end method

.method public abstract j()Z
.end method

.method public abstract j1(Ljava/lang/String;)V
.end method

.method public abstract j2(Z)V
.end method

.method public abstract j3()Z
.end method

.method public abstract j6(LD/g;)V
.end method

.method public abstract j7(Z)V
.end method

.method public abstract ja(Lcom/adguard/android/model/filter/FilterGroup;)V
.end method

.method public abstract k0()Ljava/lang/String;
.end method

.method public abstract k1()Z
.end method

.method public abstract k4(Ljava/util/List;Z)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;Z)V"
        }
    .end annotation
.end method

.method public abstract l6(Z)V
.end method

.method public abstract l9(Z)V
.end method

.method public abstract m()Z
.end method

.method public abstract m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
.end method

.method public abstract m2()Z
.end method

.method public abstract m6(Lcom/adguard/android/management/filtering/StealthModeLevel;)V
.end method

.method public abstract n1()I
.end method

.method public abstract o()Z
.end method

.method public abstract o3(Ljava/lang/String;)V
.end method

.method public abstract p0()Z
.end method

.method public abstract p1()I
.end method

.method public abstract p5(Ljava/util/List;Z)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract p7()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract pb()V
.end method

.method public abstract q5()V
.end method

.method public abstract qa(Ljava/lang/Integer;)V
.end method

.method public abstract qb(Lp1/d;)LD/c;
.end method

.method public abstract r4(Z)V
.end method

.method public abstract r5(LD/a;Z)Lp1/d;
.end method

.method public abstract rb()V
.end method

.method public abstract s5(Z)V
.end method

.method public abstract s9()Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract sa(Z)V
.end method

.method public abstract t0(I)Ljava/lang/Integer;
.end method

.method public abstract t2()Ljava/lang/String;
.end method

.method public abstract t3()Ljava/lang/String;
.end method

.method public abstract t6(IZ)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract u()Z
.end method

.method public abstract u9()V
.end method

.method public abstract ub(Z)V
.end method

.method public abstract v9(Ljava/lang/String;)V
.end method

.method public abstract va(Z)Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/Set<",
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end method

.method public abstract w7(Ljava/util/List;Z)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract w9(Z)V
.end method

.method public abstract x0()Z
.end method

.method public abstract x3()Ljava/lang/String;
.end method

.method public abstract x5(Ljava/lang/String;)V
.end method

.method public abstract y1()Z
.end method
