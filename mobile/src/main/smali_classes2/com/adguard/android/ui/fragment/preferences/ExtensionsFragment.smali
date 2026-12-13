.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;
.super LP1/j;
.source "ExtensionsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;,
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$e;,
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\r\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 \u0089\u00012\u00020\u0001:\n\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ%\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ%\u0010 \u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J/\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u001e2\u0008\u0010%\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008)\u0010*J%\u0010,\u001a\u00020\u00062\n\u0008\u0002\u0010+\u001a\u0004\u0018\u00010\u00192\u0008\u0010%\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00080\u00101J\u001f\u00104\u001a\u00020(2\u0006\u0010#\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u00084\u00105J\u001f\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008:\u0010;J/\u0010@\u001a\u00020<*\u00020<2\u0006\u0010#\u001a\u00020\"2\u0008\u0008\u0001\u0010>\u001a\u00020=2\u0008\u0010?\u001a\u0004\u0018\u00010(H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ1\u0010D\u001a\u00020\u0006*\u00020B2\u0008\u0008\u0001\u0010>\u001a\u00020=2\u0008\u0008\u0001\u0010C\u001a\u00020=2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008D\u0010EJ\u0015\u0010F\u001a\u0004\u0018\u00010\u0019*\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008F\u0010GJ\u0013\u0010H\u001a\u00020\u0019*\u00020.H\u0002\u00a2\u0006\u0004\u0008H\u0010IJ-\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010K\u001a\u00020J2\u0008\u0010M\u001a\u0004\u0018\u00010L2\u0008\u0010O\u001a\u0004\u0018\u00010NH\u0016\u00a2\u0006\u0004\u0008P\u0010QJ!\u0010R\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010O\u001a\u0004\u0018\u00010NH\u0016\u00a2\u0006\u0004\u0008R\u0010SJ\u000f\u0010U\u001a\u00020TH\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\u000f\u0010W\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008W\u0010\u0003J\u000f\u0010X\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008X\u0010\u0003R\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008^\u0010_\u001a\u0004\u0008`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008d\u0010_\u001a\u0004\u0008e\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008i\u0010_\u001a\u0004\u0008j\u0010kR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008n\u0010_\u001a\u0004\u0008o\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008s\u0010_\u001a\u0004\u0008t\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010|R(\u0010\u0083\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u007f0~j\t\u0012\u0004\u0012\u00020\u007f`\u0080\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0081\u0001\u0010\u0082\u0001R5\u0010\u0088\u0001\u001a \u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002020\u0084\u0001j\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u000202`\u0085\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u00a8\u0006\u008f\u0001"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "LW1/q;",
        "addExtensionEvent",
        "Le7/E;",
        "k0",
        "(LW1/q;)V",
        "LI2/u$b;",
        "event",
        "l0",
        "(LI2/u$b;)V",
        "Landroid/view/View;",
        "view",
        "LC5/b;",
        "LI2/w$b;",
        "configurationHolder",
        "r0",
        "(Landroid/view/View;LC5/b;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LN4/Q;",
        "q0",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "",
        "url",
        "LC/d$a;",
        "d0",
        "(Ljava/lang/String;)LC/d$a;",
        "",
        "customUserscripts",
        "o0",
        "(Landroid/view/View;Ljava/util/List;)V",
        "Landroid/content/Context;",
        "context",
        "customExtensions",
        "sourceView",
        "w0",
        "(Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V",
        "",
        "b0",
        "(Landroid/content/Context;)Ljava/lang/CharSequence;",
        "uri",
        "u0",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;",
        "type",
        "j0",
        "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V",
        "LC/a;",
        "extension",
        "g0",
        "(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence;",
        "Landroid/widget/ImageView;",
        "iconImageView",
        "",
        "state",
        "n0",
        "(Landroid/widget/ImageView;Z)V",
        "Landroid/text/SpannableStringBuilder;",
        "",
        "titleId",
        "text",
        "a0",
        "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;",
        "copiedId",
        "s0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V",
        "y0",
        "(LC/d$a;)Ljava/lang/String;",
        "x0",
        "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "c0",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "Lo2/u;",
        "m",
        "Lo2/u;",
        "catalogHost",
        "Lm3/e;",
        "n",
        "Le7/g;",
        "A",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "o",
        "h0",
        "()Lm3/N;",
        "threading",
        "LD1/h;",
        "p",
        "e0",
        "()LD1/h;",
        "links",
        "LF5/f;",
        "q",
        "f0",
        "()LF5/f;",
        "localization",
        "LI2/w;",
        "r",
        "i0",
        "()LI2/w;",
        "vm",
        "s",
        "LN4/Q;",
        "assistant",
        "LA2/b;",
        "t",
        "LA2/b;",
        "transitiveWarningHandler",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "u",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "v",
        "Ljava/util/HashMap;",
        "removedExtensions",
        "w",
        "a",
        "b",
        "c",
        "d",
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


# static fields
.field public static final w:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$c;


# instance fields
.field public final m:Lo2/u;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Le7/g;

.field public final r:Le7/g;

.field public s:LN4/Q;

.field public t:LA2/b;

.field public final u:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final v:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LC/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->w:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$c;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v7, Lo2/u;

    .line 5
    .line 6
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$g;

    .line 7
    .line 8
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$g;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x6

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, v7

    .line 16
    move-object v1, p0

    .line 17
    invoke-direct/range {v0 .. v6}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->m:Lo2/u;

    .line 21
    .line 22
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 23
    .line 24
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$y;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$y;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->n:Le7/g;

    .line 35
    .line 36
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$z;

    .line 37
    .line 38
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$z;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->o:Le7/g;

    .line 46
    .line 47
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$A;

    .line 48
    .line 49
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$A;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->p:Le7/g;

    .line 57
    .line 58
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$B;

    .line 59
    .line 60
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$B;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->q:Le7/g;

    .line 68
    .line 69
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$C;

    .line 70
    .line 71
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$C;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$D;

    .line 75
    .line 76
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$D;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 77
    .line 78
    .line 79
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 80
    .line 81
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$E;

    .line 82
    .line 83
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$E;-><init>(Lt7/a;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const-class v3, LI2/w;

    .line 91
    .line 92
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$F;

    .line 97
    .line 98
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$F;-><init>(Le7/g;)V

    .line 99
    .line 100
    .line 101
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$G;

    .line 102
    .line 103
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$G;-><init>(Lt7/a;Le7/g;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->r:Le7/g;

    .line 111
    .line 112
    new-instance v0, Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 115
    .line 116
    .line 117
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u:Ljava/util/ArrayList;

    .line 118
    .line 119
    new-instance v0, Ljava/util/HashMap;

    .line 120
    .line 121
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->v:Ljava/util/HashMap;

    .line 125
    .line 126
    return-void
.end method

.method private final A()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->p0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->m0(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->t0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->s:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/content/Context;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->b0(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ljava/lang/String;)LC/d$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->d0(Ljava/lang/String;)LC/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/content/Context;LC/a;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->g0(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->v:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Lm3/N;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->h0()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->t:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LI2/w;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->i0()LI2/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->j0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LW1/q;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->k0(LW1/q;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LI2/u$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->l0(LI2/u$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->s:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->n0(Landroid/widget/ImageView;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->o0(Landroid/view/View;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->q0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic V(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->r0(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic W(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->s0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic X(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->w0(Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Y(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->x0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Z(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LC/d$a;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->y0(LC/d$a;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e0()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/h;

    .line 8
    .line 9
    return-object v0
.end method

.method private final f0()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->q:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF5/f;

    .line 8
    .line 9
    return-object v0
.end method

.method private final g0(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence;
    .locals 12

    .line 1
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Le/l;->oi:I

    .line 7
    .line 8
    invoke-virtual {p2}, LC/a;->d()LC/c;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, LC/c;->o()Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    sget v2, Le/l;->qi:I

    .line 25
    .line 26
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    sget v2, Le/l;->pi:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, LC/a;->d()LC/c;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, LC/c;->k()Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-static {v0}, Lx3/u;->a(Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 52
    .line 53
    .line 54
    sget v1, Le/l;->Bi:I

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const-string v2, "getString(...)"

    .line 61
    .line 62
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget v2, Le/b;->s:I

    .line 66
    .line 67
    invoke-static {v1, p1, v2}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 72
    .line 73
    .line 74
    :cond_1
    sget v1, Le/l;->Uh:I

    .line 75
    .line 76
    invoke-virtual {p2}, LC/a;->d()LC/c;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->f0()LF5/f;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v2, v3}, LC/c;->f(LF5/f;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 89
    .line 90
    .line 91
    sget v1, Le/l;->ui:I

    .line 92
    .line 93
    invoke-virtual {p2}, LC/a;->d()LC/c;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2}, LC/c;->n()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 102
    .line 103
    .line 104
    sget v1, Le/l;->ti:I

    .line 105
    .line 106
    invoke-virtual {p2}, LC/a;->c()J

    .line 107
    .line 108
    .line 109
    move-result-wide v2

    .line 110
    const/4 v4, 0x4

    .line 111
    invoke-static {p1, v2, v3, v4}, Landroid/text/format/DateUtils;->formatDateTime(Landroid/content/Context;JI)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 116
    .line 117
    .line 118
    sget v1, Le/l;->Oh:I

    .line 119
    .line 120
    invoke-virtual {p2}, LC/a;->d()LC/c;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2}, LC/c;->e()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    const/4 v2, 0x0

    .line 129
    if-eqz v3, :cond_2

    .line 130
    .line 131
    const/16 v10, 0x3e

    .line 132
    .line 133
    const/4 v11, 0x0

    .line 134
    const-string v4, ", "

    .line 135
    .line 136
    const/4 v5, 0x0

    .line 137
    const/4 v6, 0x0

    .line 138
    const/4 v7, 0x0

    .line 139
    const/4 v8, 0x0

    .line 140
    const/4 v9, 0x0

    .line 141
    invoke-static/range {v3 .. v11}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    goto :goto_2

    .line 146
    :cond_2
    move-object v3, v2

    .line 147
    :goto_2
    invoke-virtual {p0, v0, p1, v1, v3}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 148
    .line 149
    .line 150
    sget v1, Le/l;->ci:I

    .line 151
    .line 152
    invoke-virtual {p2}, LC/a;->d()LC/c;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-virtual {p2}, LC/c;->i()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    if-eqz v3, :cond_3

    .line 161
    .line 162
    const/16 v10, 0x3e

    .line 163
    .line 164
    const/4 v11, 0x0

    .line 165
    const-string v4, ", "

    .line 166
    .line 167
    const/4 v5, 0x0

    .line 168
    const/4 v6, 0x0

    .line 169
    const/4 v7, 0x0

    .line 170
    const/4 v8, 0x0

    .line 171
    const/4 v9, 0x0

    .line 172
    invoke-static/range {v3 .. v11}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    :cond_3
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-static {p1}, Landroid/text/SpannableString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    return-object p1
.end method

.method private final h0()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final m0(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "$view"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string p0, "getContext(...)"

    .line 18
    .line 19
    invoke-static {v1, p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->e0()LD1/h;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p0}, LD1/h;->N()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/16 v5, 0xc

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final p0(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "$popup"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LL4/b;->show()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final r0(Landroid/view/View;LC5/b;)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LI2/w$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    invoke-virtual/range {p2 .. p2}, LC5/b;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v7, v0

    .line 8
    check-cast v7, LI2/w$b;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v7, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    invoke-static {v6, v0, v1, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$p;

    .line 20
    .line 21
    invoke-direct {v8, v6}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, v6, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->t:LA2/b;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v8}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    new-instance v13, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$q;

    .line 33
    .line 34
    invoke-direct {v13, v6}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$q;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 35
    .line 36
    .line 37
    new-instance v12, LA2/a;

    .line 38
    .line 39
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "getContext(...)"

    .line 44
    .line 45
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sget v4, Le/l;->Z5:I

    .line 49
    .line 50
    if-nez v4, :cond_2

    .line 51
    .line 52
    move-object v15, v1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    move-object v15, v2

    .line 59
    :goto_0
    sget-object v18, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$r;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$r;

    .line 60
    .line 61
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$s;

    .line 62
    .line 63
    invoke-direct {v2, v7}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$s;-><init>(LI2/w$b;)V

    .line 64
    .line 65
    .line 66
    const/16 v25, 0x1e0

    .line 67
    .line 68
    const/16 v26, 0x0

    .line 69
    .line 70
    const/16 v16, 0x0

    .line 71
    .line 72
    const/16 v17, 0x0

    .line 73
    .line 74
    const/16 v20, 0x0

    .line 75
    .line 76
    const/16 v21, 0x0

    .line 77
    .line 78
    const/16 v22, 0x0

    .line 79
    .line 80
    const/16 v23, 0x0

    .line 81
    .line 82
    const/16 v24, -0x1

    .line 83
    .line 84
    move-object v14, v12

    .line 85
    move-object/from16 v19, v2

    .line 86
    .line 87
    invoke-direct/range {v14 .. v26}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 88
    .line 89
    .line 90
    new-instance v15, LA2/a;

    .line 91
    .line 92
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    sget v3, Le/l;->T6:I

    .line 100
    .line 101
    new-array v4, v0, [Ljava/lang/Object;

    .line 102
    .line 103
    if-nez v3, :cond_3

    .line 104
    .line 105
    :goto_1
    move-object v10, v1

    .line 106
    goto :goto_2

    .line 107
    :cond_3
    invoke-static {v4, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v2, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const/16 v2, 0x3f

    .line 116
    .line 117
    invoke-static {v1, v2}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    goto :goto_1

    .line 122
    :goto_2
    sget v1, Le/l;->Q6:I

    .line 123
    .line 124
    new-array v2, v0, [Ljava/lang/Object;

    .line 125
    .line 126
    const/4 v4, 0x4

    .line 127
    const/4 v5, 0x0

    .line 128
    const/4 v3, 0x0

    .line 129
    move-object/from16 v0, p0

    .line 130
    .line 131
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    new-instance v14, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$t;

    .line 136
    .line 137
    invoke-direct {v14, v7}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$t;-><init>(LI2/w$b;)V

    .line 138
    .line 139
    .line 140
    const/16 v20, 0x3e0

    .line 141
    .line 142
    const/16 v21, 0x0

    .line 143
    .line 144
    const/4 v0, 0x0

    .line 145
    const/16 v16, 0x0

    .line 146
    .line 147
    const/16 v17, 0x0

    .line 148
    .line 149
    const/16 v18, 0x0

    .line 150
    .line 151
    const/16 v19, 0x0

    .line 152
    .line 153
    move-object v9, v15

    .line 154
    move-object v1, v12

    .line 155
    move-object v12, v13

    .line 156
    move-object v2, v15

    .line 157
    move-object v15, v0

    .line 158
    invoke-direct/range {v9 .. v21}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 159
    .line 160
    .line 161
    filled-new-array {v1, v2}, [LA2/a;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    new-instance v1, LA2/b;

    .line 170
    .line 171
    move-object/from16 v2, p1

    .line 172
    .line 173
    invoke-direct {v1, v2, v0}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 174
    .line 175
    .line 176
    iput-object v1, v6, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->t:LA2/b;

    .line 177
    .line 178
    invoke-interface {v8}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    return-void
.end method

.method private final s0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V
    .locals 1
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    invoke-static {p4}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    check-cast p4, Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string v0, "getString(...)"

    .line 20
    .line 21
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p2}, Lg/o;->a(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setMiddleTitle(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setMiddleSummary(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p2, LW1/A0;

    .line 35
    .line 36
    invoke-direct {p2, p1, p4, p3}, LW1/A0;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    .line 41
    .line 42
    new-instance p2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$u;

    .line 43
    .line 44
    invoke-direct {p2, p1, p4, p3}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$u;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setMiddleIconClickListener(Lt7/a;)V

    .line 48
    .line 49
    .line 50
    new-instance p2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$v;

    .line 51
    .line 52
    invoke-direct {p2, p1, p4}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$v;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setEndIconClickListener(Lt7/a;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 p2, 0x1

    .line 60
    const/4 p3, 0x0

    .line 61
    const/4 p4, 0x0

    .line 62
    invoke-static {p1, p4, p2, p3}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method

.method public static final t0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V
    .locals 2

    .line 1
    const-string p3, "$this_setUpUrlViewOrHide"

    .line 2
    .line 3
    invoke-static {p0, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "$url"

    .line 7
    .line 8
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p3, Lg5/a;->a:Lg5/a;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "getContext(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, v0, p0, p1, p2}, Lg5/a;->a(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic v0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ljava/lang/String;Landroid/view/View;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u0(Ljava/lang/String;Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;
    .locals 1
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    if-eqz p4, :cond_2

    .line 2
    .line 3
    invoke-static {p4}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    xor-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {p1}, Lx3/u;->a(Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lx3/u;->a(Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    const-string v0, "getString(...)"

    .line 30
    .line 31
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget v0, Le/b;->r:I

    .line 35
    .line 36
    invoke-static {p3, p2, v0}, Lg/o;->b(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const-string p3, "append(...)"

    .line 45
    .line 46
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p2}, Lx3/u;->a(Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2, p4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_0
    return-object p1
.end method

.method public final b0(Landroid/content/Context;)Ljava/lang/CharSequence;
    .locals 3

    .line 1
    sget v0, Le/l;->li:I

    .line 2
    .line 3
    sget v1, Le/b;->E:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v1, v2}, Ly3/c;->c(IZ)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {p1, v0, v1}, Ly3/k;->a(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    sget v0, Le/l;->mi:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string p1, "getString(...)"

    .line 31
    .line 32
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-object v0
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->c0()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c0()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->ExtensionsScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d0(Ljava/lang/String;)LC/d$a;
    .locals 12

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->A()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->h0()Lm3/N;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lm3/N;->getBackground()Lm3/P;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-class v2, LC/d$a;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x1

    .line 20
    new-array v4, v3, [Lkotlin/reflect/KClass;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object v2, v4, v3

    .line 24
    .line 25
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$h;

    .line 26
    .line 27
    invoke-direct {v9, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/16 v10, 0xf0

    .line 31
    .line 32
    const/4 v11, 0x0

    .line 33
    const-wide/16 v2, 0x7530

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-static/range {v0 .. v11}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, LC/d$a;

    .line 44
    .line 45
    if-nez p1, :cond_0

    .line 46
    .line 47
    sget-object p1, LC/d$a$a;->a:LC/d$a$a;

    .line 48
    .line 49
    :cond_0
    return-object p1
.end method

.method public final i0()LI2/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->r:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/w;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$f;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    sget-object p1, LI2/v$e;->Userstyle:LI2/v$e;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Le7/l;

    .line 22
    .line 23
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    sget-object p1, LI2/v$e;->Userscript:LI2/v$e;

    .line 28
    .line 29
    :goto_0
    sget v0, Le/f;->r:I

    .line 30
    .line 31
    const-string v1, "extension_type"

    .line 32
    .line 33
    invoke-static {v1, p1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    filled-new-array {p1}, [Le7/n;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Landroidx/core/os/BundleKt;->bundleOf([Le7/n;)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, v0, p1}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final k0(LW1/q;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LW1/q;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u0(Ljava/lang/String;Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->A()Lm3/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-class v0, LW1/q;

    .line 14
    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {p1, v0}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final l0(LI2/u$b;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, La5/h;

    .line 8
    .line 9
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    sget v0, Le/l;->vi:I

    .line 13
    .line 14
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, La5/h;

    .line 19
    .line 20
    sget v1, Le/l;->Af:I

    .line 21
    .line 22
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;

    .line 23
    .line 24
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LI2/u$b;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, La5/h;

    .line 32
    .line 33
    invoke-virtual {v0}, La5/b;->y()V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->A()Lm3/e;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {v0, p1}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final n0(Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    sget p2, Le/e;->o2:I

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget p2, Le/e;->p2:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public final o0(Landroid/view/View;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget v0, Le/h;->d:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$n;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$n;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    new-instance v0, LW1/z0;

    .line 13
    .line 14
    invoke-direct {v0, p2}, LW1/z0;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->w1:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onDestroyView()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->s:LN4/Q;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->A()Lm3/e;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x2

    .line 15
    invoke-static {v1, v2, v3, v4, v0}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->t:LA2/b;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, LA2/b;->b()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->t:LA2/b;

    .line 26
    .line 27
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->i0()LI2/w;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/p;->f()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 11

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->A()Lm3/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$j;

    .line 16
    .line 17
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$j;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const-class v1, LW1/q;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x1

    .line 27
    const/4 v3, 0x1

    .line 28
    const/4 v4, 0x1

    .line 29
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->A()Lm3/e;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$k;

    .line 43
    .line 44
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$k;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const-class v1, LI2/u$b;

    .line 48
    .line 49
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    sget p2, Le/f;->m2:I

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    move-object v8, p2

    .line 67
    check-cast v8, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 68
    .line 69
    sget p2, Le/f;->V5:I

    .line 70
    .line 71
    invoke-virtual {v8, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    move-object v5, p2

    .line 76
    check-cast v5, Landroid/widget/ImageView;

    .line 77
    .line 78
    sget p2, Le/f;->A6:I

    .line 79
    .line 80
    invoke-virtual {v8, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    move-object v4, p2

    .line 85
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 86
    .line 87
    sget p2, Le/f;->i7:I

    .line 88
    .line 89
    invoke-virtual {v8, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    move-object v3, p2

    .line 94
    check-cast v3, Landroid/widget/ImageView;

    .line 95
    .line 96
    sget p2, Le/f;->E3:I

    .line 97
    .line 98
    invoke-virtual {v8, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    check-cast p2, Landroid/widget/ImageView;

    .line 103
    .line 104
    if-eqz p2, :cond_0

    .line 105
    .line 106
    new-instance v0, LW1/y0;

    .line 107
    .line 108
    invoke-direct {v0, p1, p0}, LW1/y0;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    :cond_0
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 115
    .line 116
    sget v0, Le/f;->l2:I

    .line 117
    .line 118
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-static {p2, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    sget v1, Le/f;->V5:I

    .line 135
    .line 136
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    sget v2, Le/f;->z9:I

    .line 141
    .line 142
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    sget v6, Le/f;->m9:I

    .line 147
    .line 148
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    sget v7, Le/f;->A6:I

    .line 153
    .line 154
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    filled-new-array {v1, v2, v6, v7}, [Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-static {p2, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    invoke-virtual {v8, v0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 175
    .line 176
    .line 177
    sget p2, Le/f;->U7:I

    .line 178
    .line 179
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    move-object v6, p2

    .line 184
    check-cast v6, Landroidx/recyclerview/widget/RecyclerView;

    .line 185
    .line 186
    sget p2, Le/f;->u7:I

    .line 187
    .line 188
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    move-object v7, p2

    .line 193
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 194
    .line 195
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->i0()LI2/w;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    invoke-virtual {p2}, LI2/w;->m()Lg5/l;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    const-string v0, "getViewLifecycleOwner(...)"

    .line 208
    .line 209
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;

    .line 213
    .line 214
    move-object v0, v10

    .line 215
    move-object v1, p0

    .line 216
    move-object v2, p1

    .line 217
    invoke-direct/range {v0 .. v8}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/widget/ImageView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 218
    .line 219
    .line 220
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$m;

    .line 221
    .line 222
    invoke-direct {p1, v10}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$m;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p2, v9, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->i0()LI2/w;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    const/4 p2, 0x1

    .line 233
    const/4 v0, 0x0

    .line 234
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method

.method public final q0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LI2/w$b;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p1, v1, v0, p2, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final u0(Ljava/lang/String;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0, v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Import an extension dialog"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final w0(Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$x;

    .line 9
    .line 10
    invoke-direct {v4, p2, v0, p1, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$x;-><init>(Ljava/util/List;Landroidx/fragment/app/FragmentActivity;Landroid/content/Context;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Reset extensions to defaults"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p3

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final x0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$f;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const-string v1, "getString(...)"

    .line 11
    .line 12
    if-eq p1, v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    if-ne p1, v0, :cond_0

    .line 19
    .line 20
    sget p1, Le/l;->Rh:I

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p1, Le7/l;

    .line 31
    .line 32
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    sget p1, Le/l;->Qh:I

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    sget p1, Le/l;->Sh:I

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-object p1
.end method

.method public final y0(LC/d$a;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p1, LC/d$a$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object v0, LC/d$a$a;->a:LC/d$a$a;

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    sget p1, Le/l;->ai:I

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    sget-object v0, LC/d$a$d;->a:LC/d$a$d;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    sget p1, Le/l;->Ai:I

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    sget-object v0, LC/d$a$b;->a:LC/d$a$b;

    .line 38
    .line 39
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    sget p1, Le/l;->wi:I

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :goto_0
    return-object p1

    .line 52
    :cond_3
    new-instance p1, Le7/l;

    .line 53
    .line 54
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p1
.end method
