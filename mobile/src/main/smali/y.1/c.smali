.class public interface abstract Ly/c;
.super Ljava/lang/Object;
.source "DnsFilteringManager.kt"

# interfaces
.implements LT/e;
.implements LT/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly/c$a;,
        Ly/c$b;,
        Ly/c$c;,
        Ly/c$d;,
        Ly/c$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u00088\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008f\u0018\u00002\u00020\u00012\u00020\u0002:\u0008\u00fc\u0001\u00cd\u0001\u00c8\u0001\u00fd\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u0008\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0008\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\n\u0010\u0007J\u000f\u0010\u000c\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u000f\u0010\rJ+\u0010\u0013\u001a\u00020\u00052\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00102\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0010H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000b2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u000b2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u000b2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000b2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0010H&\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000b2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0010H&\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u001f\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H&\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\'2\u0006\u0010)\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008*\u0010+J\u0019\u0010.\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020,H&\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020!H&\u00a2\u0006\u0004\u00081\u00102J\u001f\u00104\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u00103\u001a\u00020!H&\u00a2\u0006\u0004\u00084\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010(\u001a\u00020\'H&\u00a2\u0006\u0004\u00087\u00108J\u0019\u0010;\u001a\u0004\u0018\u00010\'2\u0006\u0010:\u001a\u000209H&\u00a2\u0006\u0004\u0008;\u0010<J)\u0010>\u001a\u0004\u0018\u00010\'2\u0006\u0010(\u001a\u00020\'2\u0006\u00103\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008>\u0010?J\u000f\u0010@\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008B\u0010AJ\u000f\u0010C\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008C\u0010AJ\u000f\u0010D\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008D\u0010AJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020EH&\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010I\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H&\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008L\u0010\u0007J\u0019\u0010M\u001a\u0004\u0018\u0001092\u0006\u0010K\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008M\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00010!2\u0006\u00100\u001a\u00020!H&\u00a2\u0006\u0004\u0008O\u0010PJ\'\u0010S\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010Q\u001a\u00020\u000b2\u0008\u0008\u0002\u0010R\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008S\u0010TJ)\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008Y\u0010ZJ\u0019\u0010[\u001a\u0004\u0018\u00010\'2\u0006\u00100\u001a\u00020!H&\u00a2\u0006\u0004\u0008[\u0010\\J\u0019\u0010^\u001a\u0004\u0018\u00010]2\u0006\u00100\u001a\u00020!H&\u00a2\u0006\u0004\u0008^\u0010_J\u0019\u0010`\u001a\u0004\u0018\u00010]2\u0006\u0010-\u001a\u00020,H&\u00a2\u0006\u0004\u0008`\u0010aJ\u0019\u0010b\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020!H&\u00a2\u0006\u0004\u0008b\u0010cJ\u001d\u0010f\u001a\u0008\u0012\u0004\u0012\u00020e0\u00102\u0006\u0010d\u001a\u00020!H&\u00a2\u0006\u0004\u0008f\u0010gJ\u000f\u0010h\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008h\u0010AJ\u000f\u0010i\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008i\u0010AJ\u000f\u0010j\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008j\u0010AJ\u000f\u0010k\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008k\u0010AJ\u000f\u0010l\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008l\u0010AJ\u000f\u0010m\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008m\u0010AJ\u000f\u0010n\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008n\u0010AJ\u000f\u0010o\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008o\u0010AJ\u000f\u0010p\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008p\u0010AJ\u000f\u0010q\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008q\u0010AJ\u000f\u0010r\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008r\u0010AJ\u000f\u0010s\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008s\u0010AJ\u000f\u0010t\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008t\u0010AJ\u000f\u0010u\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008u\u0010AJ\u000f\u0010v\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008v\u0010AJ\u000f\u0010w\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008w\u0010AJ\u000f\u0010x\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008x\u0010AJ\u000f\u0010y\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008y\u0010AJ\u000f\u0010z\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008z\u0010AJ\u000f\u0010{\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008{\u0010AJ\u000f\u0010|\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008|\u0010AJ\u000f\u0010}\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008}\u0010AJ\u000f\u0010~\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008~\u0010AJ\u001b\u0010\u0081\u0001\u001a\u00020\u00052\u0007\u0010\u0080\u0001\u001a\u00020\u007fH&\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00052\u0008\u0010\u0080\u0001\u001a\u00030\u0083\u0001H&\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0087\u0001\u001a\u00030\u0086\u0001H&\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u0004\u0018\u00010]8&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0089\u0001\u0010\u008a\u0001R \u0010\u008f\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008c\u0001\u0010\r\"\u0006\u0008\u008d\u0001\u0010\u008e\u0001R \u0010\u0092\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0090\u0001\u0010\r\"\u0006\u0008\u0091\u0001\u0010\u008e\u0001R#\u0010\u0097\u0001\u001a\u0004\u0018\u00010,8&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0093\u0001\u0010\u0094\u0001\"\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\'\u0010\u009c\u0001\u001a\u0008\u0012\u0004\u0012\u00020,0\u00108&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001\"\u0006\u0008\u009a\u0001\u0010\u009b\u0001R\"\u0010\u00a2\u0001\u001a\u00030\u009d\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009e\u0001\u0010\u009f\u0001\"\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R\'\u0010\u00a5\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a3\u0001\u0010\u0099\u0001\"\u0006\u0008\u00a4\u0001\u0010\u009b\u0001R\"\u0010\u00ab\u0001\u001a\u00030\u00a6\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001\"\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001R\'\u0010\u00ae\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ac\u0001\u0010\u0099\u0001\"\u0006\u0008\u00ad\u0001\u0010\u009b\u0001R\'\u0010\u00b1\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00af\u0001\u0010\u0099\u0001\"\u0006\u0008\u00b0\u0001\u0010\u009b\u0001R \u0010\u00b4\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00b2\u0001\u0010\r\"\u0006\u0008\u00b3\u0001\u0010\u008e\u0001R \u0010\u00b7\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00b5\u0001\u0010\r\"\u0006\u0008\u00b6\u0001\u0010\u008e\u0001R\u0016\u0010\u00b9\u0001\u001a\u00020\u000b8&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b8\u0001\u0010\rR\"\u0010\u00bf\u0001\u001a\u00030\u00ba\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00bd\u0001\u0010\u00be\u0001R\"\u0010\u00c2\u0001\u001a\u00030\u00ba\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c0\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00c1\u0001\u0010\u00be\u0001R\u0017\u0010\u00c5\u0001\u001a\u00020\u00158&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c3\u0001\u0010\u00c4\u0001R\u001d\u0010\u00c7\u0001\u001a\u0008\u0012\u0004\u0012\u00020\'0\u00108&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c6\u0001\u0010\u0099\u0001R \u0010\u00ca\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c8\u0001\u0010\r\"\u0006\u0008\u00c9\u0001\u0010\u008e\u0001R\u001d\u0010\u00cc\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cb\u0001\u0010\u0099\u0001R\u001d\u0010\u00ce\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cd\u0001\u0010\u0099\u0001R\u001d\u0010\u00d0\u0001\u001a\u0008\u0012\u0004\u0012\u00020]0\u00108&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cf\u0001\u0010\u0099\u0001R\u0017\u0010\u00d2\u0001\u001a\u00020\u00158&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d1\u0001\u0010\u00c4\u0001R \u0010\u00d6\u0001\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001\"\u0005\u0008\u00d5\u0001\u0010\u0007R \u0010\u00d9\u0001\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00d7\u0001\u0010\u00d4\u0001\"\u0005\u0008\u00d8\u0001\u0010\u0007R \u0010\u00dc\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00da\u0001\u0010\r\"\u0006\u0008\u00db\u0001\u0010\u008e\u0001R \u0010\u00df\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00dd\u0001\u0010\r\"\u0006\u0008\u00de\u0001\u0010\u008e\u0001R \u0010\u00e2\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e0\u0001\u0010\r\"\u0006\u0008\u00e1\u0001\u0010\u008e\u0001R \u0010\u00e5\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e3\u0001\u0010\r\"\u0006\u0008\u00e4\u0001\u0010\u008e\u0001R \u0010\u00e8\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e6\u0001\u0010\r\"\u0006\u0008\u00e7\u0001\u0010\u008e\u0001R\u0017\u0010\u00ea\u0001\u001a\u00020\u00158&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00e9\u0001\u0010\u00c4\u0001R\'\u0010\u00ed\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00eb\u0001\u0010\u0099\u0001\"\u0006\u0008\u00ec\u0001\u0010\u009b\u0001R\u001d\u0010\u00ef\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00108&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ee\u0001\u0010\u0099\u0001R \u0010\u00f2\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00f0\u0001\u0010\r\"\u0006\u0008\u00f1\u0001\u0010\u008e\u0001R\"\u0010\u00f8\u0001\u001a\u00030\u00f3\u00018&@&X\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001\"\u0006\u0008\u00f6\u0001\u0010\u00f7\u0001R \u0010\u00fb\u0001\u001a\u00020\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00f9\u0001\u0010\r\"\u0006\u0008\u00fa\u0001\u0010\u008e\u0001\u00a8\u0006\u00fe\u0001"
    }
    d2 = {
        "Ly/c;",
        "LT/e;",
        "LT/d;",
        "",
        "rule",
        "Le7/E;",
        "h0",
        "(Ljava/lang/String;)V",
        "g3",
        "j1",
        "E1",
        "",
        "D0",
        "()Z",
        "m",
        "C0",
        "",
        "rules",
        "disabledRules",
        "b1",
        "(Ljava/util/List;Ljava/util/List;)V",
        "",
        "value",
        "H9",
        "(Ljava/lang/Long;)Z",
        "za",
        "R4",
        "r9",
        "(Ljava/util/List;)Z",
        "D4",
        "K7",
        "(Ljava/lang/String;)Z",
        "ia",
        "",
        "providerId",
        "LI3/c;",
        "serverType",
        "T8",
        "(ILI3/c;)V",
        "Lo1/b;",
        "filterWithMeta",
        "enabled",
        "Q7",
        "(Lo1/b;Z)V",
        "LI3/b;",
        "server",
        "r8",
        "(LI3/b;)LI3/b;",
        "id",
        "n8",
        "(I)V",
        "position",
        "J6",
        "(LI3/b;I)V",
        "LD/c;",
        "w5",
        "(Lo1/b;)LD/c;",
        "Ly/b;",
        "filterInfo",
        "o9",
        "(Ly/b;)Lo1/b;",
        "filterBody",
        "r6",
        "(Lo1/b;ILjava/lang/String;)Lo1/b;",
        "f7",
        "()V",
        "M3",
        "g5",
        "wa",
        "Lp1/a;",
        "filter",
        "S7",
        "(Lp1/a;)Z",
        "ob",
        "(LI3/b;)Z",
        "url",
        "o3",
        "ib",
        "(Ljava/lang/String;)Ly/b;",
        "t0",
        "(I)Ljava/lang/Integer;",
        "skipVpnInterfaces",
        "useFallbackDns",
        "ca",
        "(ZZ)Ljava/util/List;",
        "ipv6FilteringEnabled",
        "httpsFilteringEnabled",
        "http3FilteringEnabled",
        "Ly/c$e;",
        "mb",
        "(ZZZ)Ly/c$e;",
        "L3",
        "(I)Lo1/b;",
        "LI3/a;",
        "q4",
        "(I)LI3/a;",
        "P9",
        "(LI3/b;)LI3/a;",
        "R3",
        "(I)LI3/b;",
        "serverId",
        "LI3/d;",
        "P5",
        "(I)Ljava/util/List;",
        "s4",
        "o6",
        "L4",
        "o4",
        "C6",
        "a6",
        "ka",
        "Ca",
        "h8",
        "X3",
        "E5",
        "A7",
        "j4",
        "S3",
        "Q8",
        "C8",
        "ab",
        "n4",
        "d6",
        "g8",
        "I5",
        "K8",
        "z9",
        "Ly/f;",
        "dnsSettings",
        "J9",
        "(Ly/f;)V",
        "Ly/g;",
        "oa",
        "(Ly/g;)V",
        "Ly/c$d;",
        "G1",
        "()Ly/c$d;",
        "e4",
        "()LI3/a;",
        "systemProvider",
        "d2",
        "L6",
        "(Z)V",
        "dnsModuleEnabled",
        "i3",
        "m5",
        "dnsFilteringEnabled",
        "D7",
        "()LI3/b;",
        "Z9",
        "(LI3/b;)V",
        "selectedServer",
        "N1",
        "()Ljava/util/List;",
        "setCustomServers",
        "(Ljava/util/List;)V",
        "customServers",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "X1",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "F3",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "J0",
        "setFallbackUpstreams",
        "fallbackUpstreams",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "A0",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "i1",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "L",
        "setBootstrapUpstreams",
        "bootstrapUpstreams",
        "P",
        "W0",
        "fallbackDomains",
        "x2",
        "b5",
        "detectSearchDomains",
        "R",
        "N3",
        "useSystemDnsResolverForAutomaticDns",
        "C5",
        "systemResolverUsedForAutomaticDns",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "J1",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "e1",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "m3",
        "n0",
        "hostsRulesBlockingMode",
        "t",
        "()J",
        "requestTimeout",
        "V5",
        "filtersWithMeta",
        "d",
        "j2",
        "userFiltersEnabled",
        "a",
        "allUserRules",
        "c",
        "disabledUserRules",
        "u3",
        "providers",
        "f1",
        "blockedResponseTtlSecs",
        "W",
        "()Ljava/lang/String;",
        "setCustomBlockingIpv4",
        "customBlockingIpv4",
        "B",
        "setCustomBlockingIpv6",
        "customBlockingIpv6",
        "r0",
        "O9",
        "blockEch",
        "U",
        "Oa",
        "tryHttp3ForDoH",
        "r1",
        "g6",
        "enableServfailOnUpstreamsFailure",
        "G",
        "v5",
        "enableFallbackForNonFallbackDomains",
        "M2",
        "n5",
        "enableUpstreamsValidation",
        "W1",
        "dnsCacheSize",
        "i2",
        "U2",
        "outboundProxyUpstreams",
        "l4",
        "defaultOutboundProxyUpstreams",
        "L2",
        "tb",
        "filterSecureDnsEnabled",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "B1",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "v",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "E3",
        "X7",
        "postQuantumCryptographyEnabled",
        "b",
        "e",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
.end method

.method public abstract A7()V
.end method

.method public abstract B()Ljava/lang/String;
.end method

.method public abstract B1()Lcom/adguard/android/storage/FilterSecureDnsType;
.end method

.method public abstract C0()Z
.end method

.method public abstract C5()Z
.end method

.method public abstract C6()V
.end method

.method public abstract C8()V
.end method

.method public abstract Ca()V
.end method

.method public abstract D0()Z
.end method

.method public abstract D4(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract D7()LI3/b;
.end method

.method public abstract E1(Ljava/lang/String;)V
.end method

.method public abstract E3()Z
.end method

.method public abstract E5()V
.end method

.method public abstract F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V
.end method

.method public abstract G()Z
.end method

.method public abstract G1()Ly/c$d;
.end method

.method public abstract H9(Ljava/lang/Long;)Z
.end method

.method public abstract I5()V
.end method

.method public abstract J0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.end method

.method public abstract J6(LI3/b;I)V
.end method

.method public abstract J9(Ly/f;)V
.end method

.method public abstract K7(Ljava/lang/String;)Z
.end method

.method public abstract K8()V
.end method

.method public abstract L()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract L2()Z
.end method

.method public abstract L3(I)Lo1/b;
.end method

.method public abstract L4()V
.end method

.method public abstract L6(Z)V
.end method

.method public abstract M2()Z
.end method

.method public abstract M3()V
.end method

.method public abstract N1()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI3/b;",
            ">;"
        }
    .end annotation
.end method

.method public abstract N3(Z)V
.end method

.method public abstract O9(Z)V
.end method

.method public abstract Oa(Z)V
.end method

.method public abstract P()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract P5(I)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "LI3/d;",
            ">;"
        }
    .end annotation
.end method

.method public abstract P9(LI3/b;)LI3/a;
.end method

.method public abstract Q7(Lo1/b;Z)V
.end method

.method public abstract Q8()V
.end method

.method public abstract R()Z
.end method

.method public abstract R3(I)LI3/b;
.end method

.method public abstract R4(Ljava/lang/Long;)Z
.end method

.method public abstract S3()V
.end method

.method public abstract S7(Lp1/a;)Z
.end method

.method public abstract T8(ILI3/c;)V
.end method

.method public abstract U()Z
.end method

.method public abstract U2(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract V5()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/b;",
            ">;"
        }
    .end annotation
.end method

.method public abstract W()Ljava/lang/String;
.end method

.method public abstract W0(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract W1()J
.end method

.method public abstract X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
.end method

.method public abstract X3()V
.end method

.method public abstract X7(Z)V
.end method

.method public abstract Z9(LI3/b;)V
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

.method public abstract a6()V
.end method

.method public abstract ab()V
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

.method public abstract b5(Z)V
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

.method public abstract ca(ZZ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract d()Z
.end method

.method public abstract d2()Z
.end method

.method public abstract d6()V
.end method

.method public abstract e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
.end method

.method public abstract e4()LI3/a;
.end method

.method public abstract f1()J
.end method

.method public abstract f7()V
.end method

.method public abstract g3(Ljava/lang/String;)V
.end method

.method public abstract g5()V
.end method

.method public abstract g6(Z)V
.end method

.method public abstract g8()V
.end method

.method public abstract h0(Ljava/lang/String;)V
.end method

.method public abstract h8()V
.end method

.method public abstract i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V
.end method

.method public abstract i2()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract i3()Z
.end method

.method public abstract ia(Ljava/lang/String;)Z
.end method

.method public abstract ib(Ljava/lang/String;)Ly/b;
.end method

.method public abstract j1(Ljava/lang/String;)V
.end method

.method public abstract j2(Z)V
.end method

.method public abstract j4()V
.end method

.method public abstract ka()V
.end method

.method public abstract l4()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract m()Z
.end method

.method public abstract m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.end method

.method public abstract m5(Z)V
.end method

.method public abstract mb(ZZZ)Ly/c$e;
.end method

.method public abstract n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
.end method

.method public abstract n4()V
.end method

.method public abstract n5(Z)V
.end method

.method public abstract n8(I)V
.end method

.method public abstract o3(Ljava/lang/String;)V
.end method

.method public abstract o4()V
.end method

.method public abstract o6()V
.end method

.method public abstract o9(Ly/b;)Lo1/b;
.end method

.method public abstract oa(Ly/g;)V
.end method

.method public abstract ob(LI3/b;)Z
.end method

.method public abstract q4(I)LI3/a;
.end method

.method public abstract r0()Z
.end method

.method public abstract r1()Z
.end method

.method public abstract r6(Lo1/b;ILjava/lang/String;)Lo1/b;
.end method

.method public abstract r8(LI3/b;)LI3/b;
.end method

.method public abstract r9(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract s4()V
.end method

.method public abstract t()J
.end method

.method public abstract t0(I)Ljava/lang/Integer;
.end method

.method public abstract tb(Z)V
.end method

.method public abstract u3()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI3/a;",
            ">;"
        }
    .end annotation
.end method

.method public abstract v(Lcom/adguard/android/storage/FilterSecureDnsType;)V
.end method

.method public abstract v5(Z)V
.end method

.method public abstract w5(Lo1/b;)LD/c;
.end method

.method public abstract wa()V
.end method

.method public abstract x2()Z
.end method

.method public abstract z9()V
.end method

.method public abstract za(Ljava/lang/Long;)Z
.end method
