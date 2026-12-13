.class public final Lcom/skydoves/balloon/Balloon;
.super Ljava/lang/Object;
.source "Balloon.kt"

# interfaces
.implements Landroidx/lifecycle/LifecycleObserver;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/skydoves/balloon/Balloon$b;,
        Lcom/skydoves/balloon/Balloon$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00dc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001:\u0004\u0096\u0001\u0097\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\'\u0010\u001b\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001eJ+\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\'\u0010&\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0018J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008*\u0010)J\u000f\u0010+\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008+\u0010\nJ\u000f\u0010,\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008,\u0010\nJ\u000f\u0010-\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008-\u0010\nJ\u000f\u0010.\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008.\u0010\nJ\u000f\u0010/\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008/\u0010\nJ\u000f\u00100\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00080\u0010\nJ\u000f\u00101\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00081\u0010\nJ\u000f\u00102\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00082\u0010\nJ\u000f\u00104\u001a\u000203H\u0002\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00086\u0010\nJ\u000f\u00107\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00087\u0010\nJ\u000f\u00108\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00088\u0010\nJ\u000f\u00109\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00089\u0010\nJ\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008=\u0010\nJ\u000f\u0010>\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008>\u0010\nJ\u0017\u0010?\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008?\u0010\u0018J\u001f\u0010C\u001a\u00020\u00082\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010E\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008E\u0010\u000eJ\u001f\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008G\u0010HJ+\u0010K\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010I\u001a\u00020\u00122\u0008\u0008\u0002\u0010J\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008K\u0010LJ\r\u0010M\u001a\u00020\u0008\u00a2\u0006\u0004\u0008M\u0010\nJ\u0015\u0010P\u001a\u0002032\u0006\u0010O\u001a\u00020N\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010T\u001a\u00020\u00082\u0008\u0010S\u001a\u0004\u0018\u00010R\u00a2\u0006\u0004\u0008T\u0010UJ\u0017\u0010X\u001a\u00020\u00082\u0008\u0010W\u001a\u0004\u0018\u00010V\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010\\\u001a\u00020\u00082\u0008\u0010[\u001a\u0004\u0018\u00010Z\u00a2\u0006\u0004\u0008\\\u0010]J\u0017\u0010`\u001a\u00020\u00082\u0008\u0010_\u001a\u0004\u0018\u00010^\u00a2\u0006\u0004\u0008`\u0010aJ\u0017\u0010b\u001a\u00020\u00082\u0008\u0010_\u001a\u0004\u0018\u00010^\u00a2\u0006\u0004\u0008b\u0010aJ\u0017\u0010e\u001a\u00020\u00082\u0008\u0010d\u001a\u0004\u0018\u00010c\u00a2\u0006\u0004\u0008e\u0010fJ\r\u0010g\u001a\u00020\u0012\u00a2\u0006\u0004\u0008g\u0010\u0014J\r\u0010h\u001a\u00020\u0012\u00a2\u0006\u0004\u0008h\u0010\u0014J\u000f\u0010i\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008i\u0010\nJ\u000f\u0010j\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008j\u0010\nR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008l\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008p\u0010qR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR\u0014\u0010x\u001a\u00020s8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008w\u0010uR$\u0010\u007f\u001a\u00020y2\u0006\u0010z\u001a\u00020y8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008{\u0010|\u001a\u0004\u0008}\u0010~R\u0018\u0010\u0081\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0080\u0001\u00107R!\u0010\u0087\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u0089\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u008a\u0001\u0010\u008b\u0001R!\u0010\u0091\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u008e\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001\u00a8\u0006\u0098\u0001"
    }
    d2 = {
        "Lcom/skydoves/balloon/Balloon;",
        "Landroidx/lifecycle/LifecycleObserver;",
        "Landroid/content/Context;",
        "context",
        "Lcom/skydoves/balloon/Balloon$b;",
        "builder",
        "<init>",
        "(Landroid/content/Context;Lcom/skydoves/balloon/Balloon$b;)V",
        "Le7/E;",
        "C",
        "()V",
        "Landroid/view/ViewGroup;",
        "parent",
        "z",
        "(Landroid/view/ViewGroup;)V",
        "",
        "S",
        "()F",
        "",
        "N",
        "()I",
        "Landroid/view/View;",
        "anchor",
        "U",
        "(Landroid/view/View;)V",
        "Landroidx/appcompat/widget/AppCompatImageView;",
        "imageView",
        "x",
        "y",
        "Landroid/graphics/Bitmap;",
        "(Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;",
        "Le7/n;",
        "M",
        "(FF)Le7/n;",
        "Landroid/graphics/drawable/Drawable;",
        "drawable",
        "width",
        "height",
        "F",
        "(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;",
        "G",
        "(Landroid/view/View;)F",
        "H",
        "V",
        "b0",
        "Y",
        "a0",
        "W",
        "d0",
        "e0",
        "X",
        "",
        "T",
        "()Z",
        "c0",
        "Z",
        "A",
        "B",
        "Landroid/view/animation/Animation;",
        "J",
        "()Landroid/view/animation/Animation;",
        "p0",
        "q0",
        "o0",
        "Landroidx/appcompat/widget/AppCompatTextView;",
        "textView",
        "rootView",
        "f0",
        "(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/View;)V",
        "r0",
        "measuredWidth",
        "Q",
        "(ILandroid/view/View;)I",
        "xOff",
        "yOff",
        "m0",
        "(Landroid/view/View;II)V",
        "D",
        "",
        "delay",
        "E",
        "(J)Z",
        "Lz6/l;",
        "onBalloonClickListener",
        "g0",
        "(Lz6/l;)V",
        "Lz6/m;",
        "onBalloonDismissListener",
        "h0",
        "(Lz6/m;)V",
        "Lz6/n;",
        "onBalloonOutsideTouchListener",
        "i0",
        "(Lz6/n;)V",
        "Landroid/view/View$OnTouchListener;",
        "onTouchListener",
        "l0",
        "(Landroid/view/View$OnTouchListener;)V",
        "k0",
        "Lz6/o;",
        "onBalloonOverlayClickListener",
        "j0",
        "(Lz6/o;)V",
        "R",
        "P",
        "onPause",
        "onDestroy",
        "LA6/a;",
        "e",
        "LA6/a;",
        "binding",
        "LA6/b;",
        "i",
        "LA6/b;",
        "overlayBinding",
        "Landroid/widget/PopupWindow;",
        "j",
        "Landroid/widget/PopupWindow;",
        "bodyWindow",
        "k",
        "overlayWindow",
        "Lcom/skydoves/balloon/Balloon$a;",
        "<set-?>",
        "l",
        "Lcom/skydoves/balloon/Balloon$a;",
        "L",
        "()Lcom/skydoves/balloon/Balloon$a;",
        "balloonState",
        "m",
        "destroyed",
        "Landroid/os/Handler;",
        "n",
        "Le7/g;",
        "O",
        "()Landroid/os/Handler;",
        "handler",
        "Lz6/d;",
        "o",
        "I",
        "()Lz6/d;",
        "autoDismissRunnable",
        "Lz6/h;",
        "p",
        "K",
        "()Lz6/h;",
        "balloonPersistence",
        "q",
        "Landroid/content/Context;",
        "r",
        "Lcom/skydoves/balloon/Balloon$b;",
        "a",
        "b",
        "balloon_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x2
    }
.end annotation


# instance fields
.field public final e:LA6/a;

.field public final i:LA6/b;

.field public final j:Landroid/widget/PopupWindow;

.field public final k:Landroid/widget/PopupWindow;

.field public l:Lcom/skydoves/balloon/Balloon$a;

.field public m:Z

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Landroid/content/Context;

.field public final r:Lcom/skydoves/balloon/Balloon$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/skydoves/balloon/Balloon$b;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "builder"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 17
    .line 18
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v1, v2}, LA6/a;->c(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LA6/a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v3, "LayoutBalloonLibrarySkyd\u2026om(context), null, false)"

    .line 29
    .line 30
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 34
    .line 35
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1, v1, v2}, LA6/b;->c(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LA6/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v1, "LayoutBalloonOverlayLibr\u2026om(context), null, false)"

    .line 44
    .line 45
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Lcom/skydoves/balloon/Balloon;->i:LA6/b;

    .line 49
    .line 50
    sget-object v1, Lcom/skydoves/balloon/Balloon$a;->ReadyToShow:Lcom/skydoves/balloon/Balloon$a;

    .line 51
    .line 52
    iput-object v1, p0, Lcom/skydoves/balloon/Balloon;->l:Lcom/skydoves/balloon/Balloon$a;

    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    sget-object p2, Le7/k;->NONE:Le7/k;

    .line 58
    .line 59
    sget-object v1, Lcom/skydoves/balloon/Balloon$g;->e:Lcom/skydoves/balloon/Balloon$g;

    .line 60
    .line 61
    invoke-static {p2, v1}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p0, Lcom/skydoves/balloon/Balloon;->n:Le7/g;

    .line 66
    .line 67
    new-instance v1, Lcom/skydoves/balloon/Balloon$c;

    .line 68
    .line 69
    invoke-direct {v1, p0}, Lcom/skydoves/balloon/Balloon$c;-><init>(Lcom/skydoves/balloon/Balloon;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p2, v1}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p0, Lcom/skydoves/balloon/Balloon;->o:Le7/g;

    .line 77
    .line 78
    new-instance v1, Lcom/skydoves/balloon/Balloon$d;

    .line 79
    .line 80
    invoke-direct {v1, p0}, Lcom/skydoves/balloon/Balloon$d;-><init>(Lcom/skydoves/balloon/Balloon;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p2, v1}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    iput-object p2, p0, Lcom/skydoves/balloon/Balloon;->p:Le7/g;

    .line 88
    .line 89
    new-instance p2, Landroid/widget/PopupWindow;

    .line 90
    .line 91
    invoke-virtual {v0}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const/4 v1, -0x2

    .line 96
    invoke-direct {p2, v0, v1, v1}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;II)V

    .line 97
    .line 98
    .line 99
    iput-object p2, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 100
    .line 101
    new-instance p2, Landroid/widget/PopupWindow;

    .line 102
    .line 103
    invoke-virtual {p1}, LA6/b;->b()Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const/4 v0, -0x1

    .line 108
    invoke-direct {p2, p1, v0, v0}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;II)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->C()V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method private final O()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/os/Handler;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final synthetic a(Lcom/skydoves/balloon/Balloon;Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/skydoves/balloon/Balloon;->x(Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/skydoves/balloon/Balloon;->y(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(Lcom/skydoves/balloon/Balloon;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Lcom/skydoves/balloon/Balloon;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/skydoves/balloon/Balloon;->G(Landroid/view/View;)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/skydoves/balloon/Balloon;->H(Landroid/view/View;)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic g(Lcom/skydoves/balloon/Balloon;)Lz6/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->I()Lz6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Lcom/skydoves/balloon/Balloon;)Landroid/view/animation/Animation;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->J()Landroid/view/animation/Animation;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(Lcom/skydoves/balloon/Balloon;)Lz6/h;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->K()Lz6/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic j(Lcom/skydoves/balloon/Balloon;)LA6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic m(Lcom/skydoves/balloon/Balloon;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic n(Lcom/skydoves/balloon/Balloon;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/skydoves/balloon/Balloon;->m:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic n0(Lcom/skydoves/balloon/Balloon;Landroid/view/View;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    move p3, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/skydoves/balloon/Balloon;->m0(Landroid/view/View;II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic o(Lcom/skydoves/balloon/Balloon;)Landroid/os/Handler;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/skydoves/balloon/Balloon;->O()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic q(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/skydoves/balloon/Balloon;->U(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic r(Lcom/skydoves/balloon/Balloon;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->W()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic s(Lcom/skydoves/balloon/Balloon;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->e0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic t(Lcom/skydoves/balloon/Balloon;Lcom/skydoves/balloon/Balloon$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/skydoves/balloon/Balloon;->l:Lcom/skydoves/balloon/Balloon$a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic u(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/skydoves/balloon/Balloon;->o0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic v(Lcom/skydoves/balloon/Balloon;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->p0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic w(Lcom/skydoves/balloon/Balloon;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->q0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/skydoves/balloon/Balloon$b;->r0:I

    .line 4
    .line 5
    const/high16 v2, -0x80000000

    .line 6
    .line 7
    if-ne v1, v2, :cond_5

    .line 8
    .line 9
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->t0:Lz6/f;

    .line 10
    .line 11
    sget-object v1, Lz6/e;->g:[I

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    aget v0, v1, v0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_4

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_3

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq v0, v1, :cond_2

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x5

    .line 32
    if-eq v0, v1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 36
    .line 37
    sget v1, Lz6/s;->d:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 44
    .line 45
    sget v1, Lz6/s;->e:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 52
    .line 53
    sget v1, Lz6/s;->b:I

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "bodyWindow.contentView"

    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 71
    .line 72
    iget-wide v1, v1, Lcom/skydoves/balloon/Balloon$b;->v0:J

    .line 73
    .line 74
    invoke-static {v0, v1, v2}, LB6/e;->a(Landroid/view/View;J)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 78
    .line 79
    sget v1, Lz6/s;->c:I

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 86
    .line 87
    sget v1, Lz6/s;->a:I

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 96
    .line 97
    .line 98
    :goto_0
    return-void
.end method

.method public final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/skydoves/balloon/Balloon$b;->s0:I

    .line 4
    .line 5
    const/high16 v2, -0x80000000

    .line 6
    .line 7
    if-ne v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->u0:LC6/a;

    .line 10
    .line 11
    sget-object v1, Lz6/e;->h:[I

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    aget v0, v1, v0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 23
    .line 24
    sget v1, Lz6/s;->d:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 31
    .line 32
    sget v1, Lz6/s;->b:I

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 39
    .line 40
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->r0:I

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public final C()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->V()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->a0()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->b0()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->X()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->W()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->Z()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->Y()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 23
    .line 24
    invoke-virtual {v0}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "binding.root"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->z(Landroid/view/ViewGroup;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 37
    .line 38
    iget-object v1, v0, Lcom/skydoves/balloon/Balloon$b;->q0:Landroidx/lifecycle/LifecycleOwner;

    .line 39
    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 43
    .line 44
    instance-of v3, v2, Landroidx/lifecycle/LifecycleOwner;

    .line 45
    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    check-cast v2, Landroidx/lifecycle/LifecycleOwner;

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Lcom/skydoves/balloon/Balloon$b;->g(Landroidx/lifecycle/LifecycleOwner;)Lcom/skydoves/balloon/Balloon$b;

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 54
    .line 55
    check-cast v0, Landroidx/lifecycle/LifecycleOwner;

    .line 56
    .line 57
    invoke-interface {v0}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p0}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    if-eqz v1, :cond_1

    .line 66
    .line 67
    invoke-interface {v1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0, p0}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    :goto_0
    return-void
.end method

.method public final D()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->l:Lcom/skydoves/balloon/Balloon$a;

    .line 2
    .line 3
    sget-object v1, Lcom/skydoves/balloon/Balloon$a;->Shown:Lcom/skydoves/balloon/Balloon$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    new-instance v0, Lcom/skydoves/balloon/Balloon$f;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/skydoves/balloon/Balloon$f;-><init>(Lcom/skydoves/balloon/Balloon;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->t0:Lz6/f;

    .line 15
    .line 16
    sget-object v2, Lz6/f;->CIRCULAR:Lz6/f;

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "this.bodyWindow.contentView"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 32
    .line 33
    iget-wide v2, v2, Lcom/skydoves/balloon/Balloon$b;->v0:J

    .line 34
    .line 35
    new-instance v4, Lcom/skydoves/balloon/Balloon$e;

    .line 36
    .line 37
    invoke-direct {v4, v1, v2, v3, v0}, Lcom/skydoves/balloon/Balloon$e;-><init>(Landroid/view/View;JLt7/a;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object v0, Lcom/skydoves/balloon/Balloon$a;->Dismissed:Lcom/skydoves/balloon/Balloon$a;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/skydoves/balloon/Balloon;->l:Lcom/skydoves/balloon/Balloon$a;

    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public final E(J)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/skydoves/balloon/Balloon;->O()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->I()Lz6/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final F(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    invoke-static {p2, p3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance p3, Landroid/graphics/Canvas;

    .line 8
    .line 9
    invoke-direct {p3, p2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p3}, Landroid/graphics/Canvas;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p3}, Landroid/graphics/Canvas;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {p1, v2, v2, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p3}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 25
    .line 26
    .line 27
    const-string p1, "bitmap"

    .line 28
    .line 29
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object p2
.end method

.method public final G(Landroid/view/View;)F
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->e:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    const-string v1, "binding.balloonContent"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LB6/e;->c(Landroid/view/View;)Landroid/graphics/Point;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v0, v0, Landroid/graphics/Point;->x:I

    .line 15
    .line 16
    invoke-static {p1}, LB6/e;->c(Landroid/view/View;)Landroid/graphics/Point;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget v1, v1, Landroid/graphics/Point;->x:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->S()F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->R()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    int-to-float v3, v3

    .line 31
    sub-float/2addr v3, v2

    .line 32
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 33
    .line 34
    iget v5, v4, Lcom/skydoves/balloon/Balloon$b;->l:I

    .line 35
    .line 36
    int-to-float v5, v5

    .line 37
    sub-float/2addr v3, v5

    .line 38
    iget v5, v4, Lcom/skydoves/balloon/Balloon$b;->m:I

    .line 39
    .line 40
    int-to-float v5, v5

    .line 41
    sub-float/2addr v3, v5

    .line 42
    iget v5, v4, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 43
    .line 44
    int-to-float v5, v5

    .line 45
    const/high16 v6, 0x40000000    # 2.0f

    .line 46
    .line 47
    div-float/2addr v5, v6

    .line 48
    iget-object v4, v4, Lcom/skydoves/balloon/Balloon$b;->v:Lz6/c;

    .line 49
    .line 50
    sget-object v6, Lz6/e;->d:[I

    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    aget v4, v6, v4

    .line 57
    .line 58
    const/4 v6, 0x1

    .line 59
    if-eq v4, v6, :cond_5

    .line 60
    .line 61
    const/4 v6, 0x2

    .line 62
    if-ne v4, v6, :cond_4

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    add-int/2addr v4, v1

    .line 69
    if-ge v4, v0, :cond_0

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->R()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    add-int/2addr v4, v0

    .line 77
    if-ge v4, v1, :cond_1

    .line 78
    .line 79
    :goto_0
    move v2, v3

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    int-to-float p1, p1

    .line 86
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 87
    .line 88
    iget v4, v4, Lcom/skydoves/balloon/Balloon$b;->u:F

    .line 89
    .line 90
    mul-float/2addr p1, v4

    .line 91
    int-to-float v1, v1

    .line 92
    add-float/2addr p1, v1

    .line 93
    int-to-float v0, v0

    .line 94
    sub-float/2addr p1, v0

    .line 95
    sub-float/2addr p1, v5

    .line 96
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->N()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    int-to-float v0, v0

    .line 101
    cmpg-float v0, p1, v0

    .line 102
    .line 103
    if-gtz v0, :cond_2

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->R()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->N()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    sub-int/2addr v0, v1

    .line 115
    int-to-float v0, v0

    .line 116
    cmpl-float v0, p1, v0

    .line 117
    .line 118
    if-lez v0, :cond_3

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_3
    move v2, p1

    .line 122
    goto :goto_1

    .line 123
    :cond_4
    new-instance p1, Le7/l;

    .line 124
    .line 125
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :cond_5
    iget-object p1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 130
    .line 131
    iget-object p1, p1, LA6/a;->g:Landroid/widget/FrameLayout;

    .line 132
    .line 133
    const-string v0, "binding.balloonWrapper"

    .line 134
    .line 135
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    int-to-float p1, p1

    .line 143
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 144
    .line 145
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->u:F

    .line 146
    .line 147
    mul-float/2addr p1, v0

    .line 148
    sub-float v2, p1, v5

    .line 149
    .line 150
    :goto_1
    return v2
.end method

.method public final H(Landroid/view/View;)F
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->F0:Z

    .line 4
    .line 5
    invoke-static {p1, v0}, LB6/e;->b(Landroid/view/View;Z)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 10
    .line 11
    iget-object v1, v1, LA6/a;->e:Landroid/widget/FrameLayout;

    .line 12
    .line 13
    const-string v2, "binding.balloonContent"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, LB6/e;->c(Landroid/view/View;)Landroid/graphics/Point;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget v1, v1, Landroid/graphics/Point;->y:I

    .line 23
    .line 24
    sub-int/2addr v1, v0

    .line 25
    invoke-static {p1}, LB6/e;->c(Landroid/view/View;)Landroid/graphics/Point;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget v2, v2, Landroid/graphics/Point;->y:I

    .line 30
    .line 31
    sub-int/2addr v2, v0

    .line 32
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->S()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->P()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    int-to-float v3, v3

    .line 41
    sub-float/2addr v3, v0

    .line 42
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 43
    .line 44
    iget v5, v4, Lcom/skydoves/balloon/Balloon$b;->n:I

    .line 45
    .line 46
    int-to-float v5, v5

    .line 47
    sub-float/2addr v3, v5

    .line 48
    iget v5, v4, Lcom/skydoves/balloon/Balloon$b;->o:I

    .line 49
    .line 50
    int-to-float v5, v5

    .line 51
    sub-float/2addr v3, v5

    .line 52
    iget v5, v4, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 53
    .line 54
    const/4 v6, 0x2

    .line 55
    div-int/2addr v5, v6

    .line 56
    iget-object v4, v4, Lcom/skydoves/balloon/Balloon$b;->v:Lz6/c;

    .line 57
    .line 58
    sget-object v7, Lz6/e;->e:[I

    .line 59
    .line 60
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    aget v4, v7, v4

    .line 65
    .line 66
    const/4 v7, 0x1

    .line 67
    if-eq v4, v7, :cond_5

    .line 68
    .line 69
    if-ne v4, v6, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    add-int/2addr v4, v2

    .line 76
    if-ge v4, v1, :cond_0

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->P()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    add-int/2addr v4, v1

    .line 84
    if-ge v4, v2, :cond_1

    .line 85
    .line 86
    :goto_0
    move v0, v3

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    int-to-float p1, p1

    .line 93
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 94
    .line 95
    iget v4, v4, Lcom/skydoves/balloon/Balloon$b;->u:F

    .line 96
    .line 97
    mul-float/2addr p1, v4

    .line 98
    int-to-float v2, v2

    .line 99
    add-float/2addr p1, v2

    .line 100
    int-to-float v1, v1

    .line 101
    sub-float/2addr p1, v1

    .line 102
    int-to-float v1, v5

    .line 103
    sub-float/2addr p1, v1

    .line 104
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->N()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    int-to-float v1, v1

    .line 109
    cmpg-float v1, p1, v1

    .line 110
    .line 111
    if-gtz v1, :cond_2

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->P()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->N()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    sub-int/2addr v0, v1

    .line 123
    int-to-float v0, v0

    .line 124
    cmpl-float v0, p1, v0

    .line 125
    .line 126
    if-lez v0, :cond_3

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_3
    move v0, p1

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    new-instance p1, Le7/l;

    .line 132
    .line 133
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 134
    .line 135
    .line 136
    throw p1

    .line 137
    :cond_5
    iget-object p1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 138
    .line 139
    iget-object p1, p1, LA6/a;->g:Landroid/widget/FrameLayout;

    .line 140
    .line 141
    const-string v0, "binding.balloonWrapper"

    .line 142
    .line 143
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    int-to-float p1, p1

    .line 151
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 152
    .line 153
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->u:F

    .line 154
    .line 155
    mul-float/2addr p1, v0

    .line 156
    int-to-float v0, v5

    .line 157
    sub-float v0, p1, v0

    .line 158
    .line 159
    :goto_1
    return v0
.end method

.method public final I()Lz6/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz6/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public final J()Landroid/view/animation/Animation;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/skydoves/balloon/Balloon$b;->x0:I

    .line 4
    .line 5
    const/high16 v2, -0x80000000

    .line 6
    .line 7
    if-ne v1, v2, :cond_6

    .line 8
    .line 9
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->w0:Lz6/g;

    .line 10
    .line 11
    sget-object v1, Lz6/e;->j:[I

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    aget v0, v1, v0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    return-object v0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 25
    .line 26
    iget-boolean v2, v0, Lcom/skydoves/balloon/Balloon$b;->p:Z

    .line 27
    .line 28
    if-eqz v2, :cond_5

    .line 29
    .line 30
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->x:Lz6/a;

    .line 31
    .line 32
    sget-object v2, Lz6/e;->i:[I

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    aget v0, v2, v0

    .line 39
    .line 40
    if-eq v0, v1, :cond_4

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    if-eq v0, v1, :cond_3

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    if-eq v0, v1, :cond_2

    .line 47
    .line 48
    const/4 v1, 0x4

    .line 49
    if-ne v0, v1, :cond_1

    .line 50
    .line 51
    sget v1, Lz6/p;->c:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v0, Le7/l;

    .line 55
    .line 56
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_2
    sget v1, Lz6/p;->d:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    sget v1, Lz6/p;->e:I

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    sget v1, Lz6/p;->a:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_5
    sget v1, Lz6/p;->b:I

    .line 70
    .line 71
    :cond_6
    :goto_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v0, v1}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public final K()Lz6/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz6/h;

    .line 8
    .line 9
    return-object v0
.end method

.method public final L()Lcom/skydoves/balloon/Balloon$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->l:Lcom/skydoves/balloon/Balloon$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final M(FF)Le7/n;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF)",
            "Le7/n<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 4
    .line 5
    const-string v1, "binding.balloonCard"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v2, "binding.balloonCard.background"

    .line 15
    .line 16
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 20
    .line 21
    iget-object v2, v2, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 22
    .line 23
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x1

    .line 31
    add-int/2addr v2, v3

    .line 32
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 33
    .line 34
    iget-object v4, v4, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 35
    .line 36
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    add-int/2addr v1, v3

    .line 44
    invoke-virtual {p0, v0, v2, v1}, Lcom/skydoves/balloon/Balloon;->F(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 49
    .line 50
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->x:Lz6/a;

    .line 51
    .line 52
    sget-object v2, Lz6/e;->c:[I

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    aget v1, v2, v1

    .line 59
    .line 60
    const/high16 v2, 0x40000000    # 2.0f

    .line 61
    .line 62
    if-eq v1, v3, :cond_2

    .line 63
    .line 64
    const/4 v3, 0x2

    .line 65
    if-eq v1, v3, :cond_2

    .line 66
    .line 67
    const/4 v3, 0x3

    .line 68
    if-eq v1, v3, :cond_1

    .line 69
    .line 70
    const/4 v3, 0x4

    .line 71
    if-ne v1, v3, :cond_0

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    new-instance p1, Le7/l;

    .line 75
    .line 76
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p1

    .line 80
    :cond_1
    :goto_0
    float-to-int p1, p1

    .line 81
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 82
    .line 83
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 84
    .line 85
    int-to-float v1, v1

    .line 86
    div-float/2addr v1, v2

    .line 87
    add-float/2addr v1, p2

    .line 88
    float-to-int v1, v1

    .line 89
    invoke-virtual {v0, p1, v1}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 94
    .line 95
    iget v3, v3, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 96
    .line 97
    int-to-float v3, v3

    .line 98
    div-float/2addr v3, v2

    .line 99
    sub-float/2addr p2, v3

    .line 100
    float-to-int p2, p2

    .line 101
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 107
    .line 108
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 109
    .line 110
    int-to-float v1, v1

    .line 111
    div-float/2addr v1, v2

    .line 112
    add-float/2addr v1, p1

    .line 113
    float-to-int v1, v1

    .line 114
    float-to-int p2, p2

    .line 115
    invoke-virtual {v0, v1, p2}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 120
    .line 121
    iget v3, v3, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 122
    .line 123
    int-to-float v3, v3

    .line 124
    div-float/2addr v3, v2

    .line 125
    sub-float/2addr p1, v3

    .line 126
    float-to-int p1, p1

    .line 127
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    :goto_1
    new-instance p2, Le7/n;

    .line 132
    .line 133
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-direct {p2, v0, p1}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    return-object p2
.end method

.method public final N()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 4
    .line 5
    mul-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    return v0
.end method

.method public final P()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->g:I

    .line 4
    .line 5
    const/high16 v1, -0x80000000

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 11
    .line 12
    invoke-virtual {v0}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "this.binding.root"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public final Q(ILandroid/view/View;)I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LB6/a;->b(Landroid/content/Context;)Landroid/graphics/Point;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p2}, Landroid/view/View;->getPaddingRight()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    add-int/2addr v1, p2

    .line 18
    iget-object p2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 19
    .line 20
    iget-object v2, p2, Lcom/skydoves/balloon/Balloon$b;->S:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget v2, p2, Lcom/skydoves/balloon/Balloon$b;->U:I

    .line 25
    .line 26
    iget v3, p2, Lcom/skydoves/balloon/Balloon$b;->W:I

    .line 27
    .line 28
    :goto_0
    add-int/2addr v2, v3

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget v2, p2, Lcom/skydoves/balloon/Balloon$b;->l:I

    .line 31
    .line 32
    iget v3, p2, Lcom/skydoves/balloon/Balloon$b;->m:I

    .line 33
    .line 34
    add-int/2addr v2, v3

    .line 35
    iget v3, p2, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 36
    .line 37
    mul-int/lit8 v3, v3, 0x2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_1
    add-int/2addr v1, v2

    .line 41
    sub-int v2, v0, v1

    .line 42
    .line 43
    iget v3, p2, Lcom/skydoves/balloon/Balloon$b;->d:F

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    cmpg-float v5, v3, v4

    .line 47
    .line 48
    if-eqz v5, :cond_1

    .line 49
    .line 50
    int-to-float p1, v0

    .line 51
    mul-float/2addr p1, v3

    .line 52
    float-to-int p1, p1

    .line 53
    :goto_2
    sub-int/2addr p1, v1

    .line 54
    goto :goto_5

    .line 55
    :cond_1
    iget v3, p2, Lcom/skydoves/balloon/Balloon$b;->e:F

    .line 56
    .line 57
    cmpg-float v3, v3, v4

    .line 58
    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    iget v3, p2, Lcom/skydoves/balloon/Balloon$b;->f:F

    .line 62
    .line 63
    cmpg-float v3, v3, v4

    .line 64
    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_2
    iget p2, p2, Lcom/skydoves/balloon/Balloon$b;->a:I

    .line 69
    .line 70
    const/high16 v3, -0x80000000

    .line 71
    .line 72
    if-eq p2, v3, :cond_3

    .line 73
    .line 74
    if-gt p2, v0, :cond_3

    .line 75
    .line 76
    sub-int p1, p2, v1

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_3
    invoke-static {p1, v2}, Lz7/l;->f(II)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    goto :goto_5

    .line 84
    :cond_4
    :goto_3
    iget p1, p2, Lcom/skydoves/balloon/Balloon$b;->f:F

    .line 85
    .line 86
    cmpg-float p2, p1, v4

    .line 87
    .line 88
    if-eqz p2, :cond_5

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    const/high16 p1, 0x3f800000    # 1.0f

    .line 92
    .line 93
    :goto_4
    iget-object p2, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 94
    .line 95
    invoke-virtual {p2}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    const-string v2, "binding.root"

    .line 100
    .line 101
    invoke-static {p2, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    int-to-float v0, v0

    .line 109
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 110
    .line 111
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->e:F

    .line 112
    .line 113
    mul-float/2addr v2, v0

    .line 114
    float-to-int v2, v2

    .line 115
    mul-float/2addr v0, p1

    .line 116
    float-to-int p1, v0

    .line 117
    invoke-static {p2, v2, p1}, Lz7/l;->j(III)I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    goto :goto_2

    .line 122
    :goto_5
    return p1
.end method

.method public final R()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LB6/a;->b(Landroid/content/Context;)Landroid/graphics/Point;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 10
    .line 11
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->d:F

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    cmpg-float v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    mul-float/2addr v0, v2

    .line 20
    float-to-int v0, v0

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->e:F

    .line 23
    .line 24
    cmpg-float v2, v2, v3

    .line 25
    .line 26
    const-string v4, "binding.root"

    .line 27
    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->f:F

    .line 31
    .line 32
    cmpg-float v2, v2, v3

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->a:I

    .line 38
    .line 39
    const/high16 v2, -0x80000000

    .line 40
    .line 41
    if-eq v1, v2, :cond_2

    .line 42
    .line 43
    invoke-static {v1, v0}, Lz7/l;->f(II)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 49
    .line 50
    invoke-virtual {v0}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 62
    .line 63
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->b:I

    .line 64
    .line 65
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->c:I

    .line 66
    .line 67
    invoke-static {v0, v2, v1}, Lz7/l;->j(III)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    :goto_0
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->f:F

    .line 73
    .line 74
    cmpg-float v2, v1, v3

    .line 75
    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 80
    .line 81
    :goto_1
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 82
    .line 83
    invoke-virtual {v2}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    int-to-float v0, v0

    .line 95
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 96
    .line 97
    iget v3, v3, Lcom/skydoves/balloon/Balloon$b;->e:F

    .line 98
    .line 99
    mul-float/2addr v3, v0

    .line 100
    float-to-int v3, v3

    .line 101
    mul-float/2addr v0, v1

    .line 102
    float-to-int v0, v0

    .line 103
    invoke-static {v2, v3, v0}, Lz7/l;->j(III)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    :goto_2
    return v0
.end method

.method public final S()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    iget v2, v0, Lcom/skydoves/balloon/Balloon$b;->E:F

    .line 7
    .line 8
    mul-float/2addr v1, v2

    .line 9
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->D:I

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    add-float/2addr v1, v0

    .line 13
    return v1
.end method

.method public final T()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/skydoves/balloon/Balloon$b;->c0:Ljava/lang/Integer;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->b0:Landroid/view/View;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public final U(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->c:Landroidx/appcompat/widget/AppCompatImageView;

    .line 4
    .line 5
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 8
    .line 9
    iget v3, v2, Lcom/skydoves/balloon/Balloon$b;->t:I

    .line 10
    .line 11
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 12
    .line 13
    invoke-direct {v1, v3, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 20
    .line 21
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->Z:F

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 27
    .line 28
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->y:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 36
    .line 37
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->z:I

    .line 38
    .line 39
    iget v3, v1, Lcom/skydoves/balloon/Balloon$b;->B:I

    .line 40
    .line 41
    iget v4, v1, Lcom/skydoves/balloon/Balloon$b;->A:I

    .line 42
    .line 43
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->C:I

    .line 44
    .line 45
    invoke-virtual {v0, v2, v3, v4, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 49
    .line 50
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->q:I

    .line 51
    .line 52
    const/high16 v3, -0x80000000

    .line 53
    .line 54
    if-eq v2, v3, :cond_1

    .line 55
    .line 56
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1}, Landroidx/core/widget/ImageViewCompat;->setImageTintList(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->G:I

    .line 65
    .line 66
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v0, v1}, Landroidx/core/widget/ImageViewCompat;->setImageTintList(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    sget-object v1, Landroid/view/ViewOutlineProvider;->BOUNDS:Landroid/view/ViewOutlineProvider;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 79
    .line 80
    iget-object v1, v1, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 81
    .line 82
    new-instance v2, Lcom/skydoves/balloon/Balloon$h;

    .line 83
    .line 84
    invoke-direct {v2, v0, p0, p1}, Lcom/skydoves/balloon/Balloon$h;-><init>(Landroidx/appcompat/widget/AppCompatImageView;Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final V()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 6
    .line 7
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->Z:F

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 13
    .line 14
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->I:F

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/skydoves/balloon/radius/RadiusLayout;->setRadius(F)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 20
    .line 21
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->a0:F

    .line 22
    .line 23
    invoke-static {v0, v1}, Landroidx/core/view/ViewCompat;->setElevation(Landroid/view/View;F)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 27
    .line 28
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->H:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    .line 34
    .line 35
    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 39
    .line 40
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->G:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 46
    .line 47
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->I:F

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 50
    .line 51
    .line 52
    sget-object v2, Le7/E;->a:Le7/E;

    .line 53
    .line 54
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 58
    .line 59
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->h:I

    .line 60
    .line 61
    iget v3, v1, Lcom/skydoves/balloon/Balloon$b;->i:I

    .line 62
    .line 63
    iget v4, v1, Lcom/skydoves/balloon/Balloon$b;->j:I

    .line 64
    .line 65
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->k:I

    .line 66
    .line 67
    invoke-virtual {v0, v2, v3, v4, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final W()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sub-int/2addr v1, v2

    .line 7
    iget v3, v0, Lcom/skydoves/balloon/Balloon$b;->a0:F

    .line 8
    .line 9
    float-to-int v3, v3

    .line 10
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 11
    .line 12
    iget-object v4, v4, LA6/a;->e:Landroid/widget/FrameLayout;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->x:Lz6/a;

    .line 15
    .line 16
    sget-object v5, Lz6/e;->f:[I

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    aget v0, v5, v0

    .line 23
    .line 24
    if-eq v0, v2, :cond_3

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    if-eq v0, v2, :cond_2

    .line 28
    .line 29
    const/4 v2, 0x3

    .line 30
    if-eq v0, v2, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    if-eq v0, v2, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v1, v3}, Lz7/l;->c(II)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-virtual {v4, v3, v1, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {v1, v3}, Lz7/l;->c(II)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {v4, v3, v1, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {v4, v1, v3, v1, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {v4, v1, v3, v1, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method

.method public final X()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->c0()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->d0()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->e0()V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public final Y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->g0(Lz6/l;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->h0(Lz6/m;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->i0(Lz6/n;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 27
    .line 28
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->i0:Landroid/view/View$OnTouchListener;

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lcom/skydoves/balloon/Balloon;->l0(Landroid/view/View$OnTouchListener;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->j0(Lz6/o;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->j0:Landroid/view/View$OnTouchListener;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->k0(Landroid/view/View$OnTouchListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final Z()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/skydoves/balloon/Balloon$b;->d0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->i:LA6/b;

    .line 8
    .line 9
    iget-object v1, v1, LA6/b;->b:Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;

    .line 10
    .line 11
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->e0:I

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;->setOverlayColor(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 17
    .line 18
    iget v0, v0, Lcom/skydoves/balloon/Balloon$b;->f0:F

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;->setOverlayPadding(F)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->g0:Landroid/graphics/Point;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;->setOverlayPosition(Landroid/graphics/Point;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->h0:LC6/e;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;->setBalloonOverlayShape(LC6/e;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setClippingEnabled(Z)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public final a0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->g:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 14
    .line 15
    iget v2, v1, Lcom/skydoves/balloon/Balloon$b;->m:I

    .line 16
    .line 17
    iget v3, v1, Lcom/skydoves/balloon/Balloon$b;->n:I

    .line 18
    .line 19
    iget v4, v1, Lcom/skydoves/balloon/Balloon$b;->l:I

    .line 20
    .line 21
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->o:I

    .line 22
    .line 23
    invoke-virtual {v0, v2, v3, v4, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 28
    .line 29
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public final b0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 8
    .line 9
    iget-boolean v1, v1, Lcom/skydoves/balloon/Balloon$b;->E0:Z

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 24
    .line 25
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->a0:F

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setElevation(F)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final c0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->c0:Ljava/lang/Integer;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->q:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 18
    .line 19
    iget-object v2, v2, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-virtual {v1, v0, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->b0:Landroid/view/View;

    .line 32
    .line 33
    :goto_0
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 36
    .line 37
    iget-object v1, v1, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 43
    .line 44
    iget-object v1, v1, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 50
    .line 51
    iget-object v0, v0, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 52
    .line 53
    const-string v1, "binding.balloonCard"

    .line 54
    .line 55
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lcom/skydoves/balloon/Balloon;->r0(Landroid/view/ViewGroup;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    const-string v1, "The custom layout is null."

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0
.end method

.method public final d0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->f:Lcom/skydoves/balloon/vectortext/VectorTextView;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->Y:Lz6/j;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {v0, v1}, LB6/d;->b(Lcom/skydoves/balloon/vectortext/VectorTextView;Lz6/j;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "context"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lz6/j$a;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lz6/j$a;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->S:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lz6/j$a;->b(Landroid/graphics/drawable/Drawable;)Lz6/j$a;

    .line 36
    .line 37
    .line 38
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->U:I

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Lz6/j$a;->g(I)Lz6/j$a;

    .line 45
    .line 46
    .line 47
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->V:I

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Lz6/j$a;->e(I)Lz6/j$a;

    .line 54
    .line 55
    .line 56
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->X:I

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Lz6/j$a;->d(I)Lz6/j$a;

    .line 63
    .line 64
    .line 65
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->W:I

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Lz6/j$a;->f(I)Lz6/j$a;

    .line 72
    .line 73
    .line 74
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->T:Lz6/k;

    .line 79
    .line 80
    invoke-virtual {v2, v1}, Lz6/j$a;->c(Lz6/k;)Lz6/j$a;

    .line 81
    .line 82
    .line 83
    sget-object v1, Le7/E;->a:Le7/E;

    .line 84
    .line 85
    invoke-virtual {v2}, Lz6/j$a;->a()Lz6/j;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {v0, v1}, LB6/d;->b(Lcom/skydoves/balloon/vectortext/VectorTextView;Lz6/j;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 93
    .line 94
    iget-boolean v1, v1, Lcom/skydoves/balloon/Balloon$b;->C0:Z

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lcom/skydoves/balloon/vectortext/VectorTextView;->b(Z)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final e0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->f:Lcom/skydoves/balloon/vectortext/VectorTextView;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->R:Lz6/u;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {v0, v1}, LB6/d;->c(Landroid/widget/TextView;Lz6/u;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "context"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lz6/u$a;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lz6/u$a;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->J:Ljava/lang/CharSequence;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lz6/u$a;->b(Ljava/lang/CharSequence;)Lz6/u$a;

    .line 36
    .line 37
    .line 38
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->N:F

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Lz6/u$a;->f(F)Lz6/u$a;

    .line 45
    .line 46
    .line 47
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->K:I

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Lz6/u$a;->c(I)Lz6/u$a;

    .line 54
    .line 55
    .line 56
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-boolean v1, v1, Lcom/skydoves/balloon/Balloon$b;->L:Z

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Lz6/u$a;->e(Z)Lz6/u$a;

    .line 63
    .line 64
    .line 65
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->Q:I

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Lz6/u$a;->d(I)Lz6/u$a;

    .line 72
    .line 73
    .line 74
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget v1, v1, Lcom/skydoves/balloon/Balloon$b;->O:I

    .line 79
    .line 80
    invoke-virtual {v2, v1}, Lz6/u$a;->g(I)Lz6/u$a;

    .line 81
    .line 82
    .line 83
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->P:Landroid/graphics/Typeface;

    .line 88
    .line 89
    invoke-virtual {v2, v1}, Lz6/u$a;->h(Landroid/graphics/Typeface;)Lz6/u$a;

    .line 90
    .line 91
    .line 92
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v1, v1, Lcom/skydoves/balloon/Balloon$b;->M:Landroid/text/method/MovementMethod;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 99
    .line 100
    .line 101
    sget-object v1, Le7/E;->a:Le7/E;

    .line 102
    .line 103
    invoke-virtual {v2}, Lz6/u$a;->a()Lz6/u;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v0, v1}, LB6/d;->c(Landroid/widget/TextView;Lz6/u;)V

    .line 108
    .line 109
    .line 110
    :goto_0
    const-string v1, "this"

    .line 111
    .line 112
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 116
    .line 117
    iget-object v1, v1, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 118
    .line 119
    const-string v2, "binding.balloonCard"

    .line 120
    .line 121
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v0, v1}, Lcom/skydoves/balloon/Balloon;->f0(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/View;)V

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public final f0(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/View;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "context"

    .line 11
    .line 12
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v2}, LB6/a;->b(Landroid/content/Context;)Landroid/graphics/Point;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget v2, v2, Landroid/graphics/Point;->y:I

    .line 20
    .line 21
    invoke-static {v2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->measure(II)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p0, v0, p2}, Lcom/skydoves/balloon/Balloon;->Q(ILandroid/view/View;)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const-string v0, "compoundDrawablesRelative"

    .line 44
    .line 45
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p2}, LB6/b;->c([Landroid/graphics/drawable/Drawable;)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_0

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p2}, LB6/b;->b([Landroid/graphics/drawable/Drawable;)I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    const-string v0, "compoundDrawables"

    .line 74
    .line 75
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p2}, LB6/b;->c([Landroid/graphics/drawable/Drawable;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_1

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {p2}, LB6/b;->b([Landroid/graphics/drawable/Drawable;)I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 96
    .line 97
    .line 98
    :cond_1
    :goto_0
    return-void
.end method

.method public final g0(Lz6/l;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->g:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    new-instance v1, Lcom/skydoves/balloon/Balloon$i;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/skydoves/balloon/Balloon$i;-><init>(Lcom/skydoves/balloon/Balloon;Lz6/l;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final h0(Lz6/m;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    new-instance v1, Lcom/skydoves/balloon/Balloon$j;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/skydoves/balloon/Balloon$j;-><init>(Lcom/skydoves/balloon/Balloon;Lz6/m;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i0(Lz6/n;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    new-instance v1, Lcom/skydoves/balloon/Balloon$k;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/skydoves/balloon/Balloon$k;-><init>(Lcom/skydoves/balloon/Balloon;Lz6/n;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setTouchInterceptor(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j0(Lz6/o;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->i:LA6/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LA6/b;->b()Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/skydoves/balloon/Balloon$l;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/skydoves/balloon/Balloon$l;-><init>(Lcom/skydoves/balloon/Balloon;Lz6/o;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final k0(Landroid/view/View$OnTouchListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/PopupWindow;->setTouchInterceptor(Landroid/view/View$OnTouchListener;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final l0(Landroid/view/View$OnTouchListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/PopupWindow;->setTouchInterceptor(Landroid/view/View$OnTouchListener;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final m0(Landroid/view/View;II)V
    .locals 8

    .line 1
    const-string v0, "anchor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->L()Lcom/skydoves/balloon/Balloon$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/skydoves/balloon/Balloon$a;->Shown:Lcom/skydoves/balloon/Balloon$a;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->n(Lcom/skydoves/balloon/Balloon;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->m(Lcom/skydoves/balloon/Balloon;)Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, LB6/a;->c(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->k(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "bodyWindow.contentView"

    .line 39
    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    invoke-static {p1}, Landroidx/core/view/ViewCompat;->isAttachedToWindow(Landroid/view/View;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    new-instance v0, Lcom/skydoves/balloon/Balloon$m;

    .line 56
    .line 57
    move-object v1, v0

    .line 58
    move-object v2, p0

    .line 59
    move-object v3, p1

    .line 60
    move-object v4, p0

    .line 61
    move-object v5, p1

    .line 62
    move v6, p2

    .line 63
    move v7, p3

    .line 64
    invoke-direct/range {v1 .. v7}, Lcom/skydoves/balloon/Balloon$m;-><init>(Lcom/skydoves/balloon/Balloon;Landroid/view/View;Lcom/skydoves/balloon/Balloon;Landroid/view/View;II)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-static {p0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-boolean p1, p1, Lcom/skydoves/balloon/Balloon$b;->l0:Z

    .line 76
    .line 77
    if-eqz p1, :cond_1

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->D()V

    .line 80
    .line 81
    .line 82
    :cond_1
    :goto_0
    return-void
.end method

.method public final o0(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->d0:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->i:LA6/b;

    .line 8
    .line 9
    iget-object v0, v0, LA6/b;->b:Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;->setAnchorView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 15
    .line 16
    const/16 v1, 0x11

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, p1, v1, v2, v2}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onDestroy()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        value = .enum Landroidx/lifecycle/Lifecycle$Event;->ON_DESTROY:Landroidx/lifecycle/Lifecycle$Event;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/skydoves/balloon/Balloon;->m:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->k:Landroid/widget/PopupWindow;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPause()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        value = .enum Landroidx/lifecycle/Lifecycle$Event;->ON_PAUSE:Landroidx/lifecycle/Lifecycle$Event;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->o0:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->D()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final p0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->b:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    new-instance v1, Lcom/skydoves/balloon/Balloon$n;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/skydoves/balloon/Balloon$n;-><init>(Lcom/skydoves/balloon/Balloon;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final q0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->e:LA6/a;

    .line 2
    .line 3
    iget-object v0, v0, LA6/a;->b:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/animation/Animation;->cancel()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/view/animation/Animation;->reset()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final r0(Landroid/view/ViewGroup;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v3, "getChildAt(index)"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    instance-of v3, v2, Landroidx/appcompat/widget/AppCompatTextView;

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    check-cast v2, Landroidx/appcompat/widget/AppCompatTextView;

    .line 22
    .line 23
    invoke-virtual {p0, v2, p1}, Lcom/skydoves/balloon/Balloon;->f0(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    check-cast v2, Landroid/view/ViewGroup;

    .line 32
    .line 33
    invoke-virtual {p0, v2}, Lcom/skydoves/balloon/Balloon;->r0(Landroid/view/ViewGroup;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-void
.end method

.method public final x(Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 6
    .line 7
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->G:I

    .line 8
    .line 9
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    invoke-virtual {v1, v2, v3}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual/range {p1 .. p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v4, "imageView.drawable"

    .line 19
    .line 20
    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {v5, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    invoke-virtual/range {p1 .. p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    invoke-static {v6, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-virtual {v0, v2, v5, v4}, Lcom/skydoves/balloon/Balloon;->F(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    move/from16 v4, p2

    .line 50
    .line 51
    move/from16 v5, p3

    .line 52
    .line 53
    :try_start_0
    invoke-virtual {v0, v4, v5}, Lcom/skydoves/balloon/Balloon;->M(FF)Le7/n;

    .line 54
    .line 55
    .line 56
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    invoke-virtual {v4}, Le7/n;->c()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Ljava/lang/Number;

    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    invoke-virtual {v4}, Le7/n;->d()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Ljava/lang/Number;

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v12

    .line 77
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 86
    .line 87
    invoke-static {v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    new-instance v5, Landroid/graphics/Canvas;

    .line 92
    .line 93
    invoke-direct {v5, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 94
    .line 95
    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-virtual {v5, v2, v7, v7, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 99
    .line 100
    .line 101
    new-instance v14, Landroid/graphics/Paint;

    .line 102
    .line 103
    invoke-direct {v14}, Landroid/graphics/Paint;-><init>()V

    .line 104
    .line 105
    .line 106
    iget-object v6, v0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 107
    .line 108
    iget-object v6, v6, Lcom/skydoves/balloon/Balloon$b;->x:Lz6/a;

    .line 109
    .line 110
    sget-object v7, Lz6/e;->b:[I

    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    aget v6, v7, v6

    .line 117
    .line 118
    const/4 v7, 0x1

    .line 119
    const/4 v8, 0x2

    .line 120
    if-eq v6, v7, :cond_2

    .line 121
    .line 122
    if-eq v6, v8, :cond_2

    .line 123
    .line 124
    const/4 v7, 0x3

    .line 125
    if-eq v6, v7, :cond_1

    .line 126
    .line 127
    const/4 v7, 0x4

    .line 128
    if-ne v6, v7, :cond_0

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_0
    new-instance v1, Le7/l;

    .line 132
    .line 133
    invoke-direct {v1}, Le7/l;-><init>()V

    .line 134
    .line 135
    .line 136
    throw v1

    .line 137
    :cond_1
    :goto_0
    new-instance v15, Landroid/graphics/LinearGradient;

    .line 138
    .line 139
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    int-to-float v6, v6

    .line 144
    int-to-float v7, v8

    .line 145
    div-float/2addr v6, v7

    .line 146
    iget-object v7, v0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 147
    .line 148
    iget v7, v7, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 149
    .line 150
    div-int/2addr v7, v8

    .line 151
    int-to-float v7, v7

    .line 152
    add-float/2addr v7, v6

    .line 153
    const/4 v10, 0x0

    .line 154
    sget-object v13, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 155
    .line 156
    const/4 v8, 0x0

    .line 157
    const/4 v9, 0x0

    .line 158
    move-object v6, v15

    .line 159
    invoke-direct/range {v6 .. v13}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_2
    new-instance v15, Landroid/graphics/LinearGradient;

    .line 164
    .line 165
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    int-to-float v6, v6

    .line 170
    int-to-float v7, v8

    .line 171
    div-float/2addr v6, v7

    .line 172
    iget-object v7, v0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 173
    .line 174
    iget v7, v7, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 175
    .line 176
    div-int/2addr v7, v8

    .line 177
    int-to-float v7, v7

    .line 178
    sub-float v7, v6, v7

    .line 179
    .line 180
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    int-to-float v9, v6

    .line 185
    const/4 v10, 0x0

    .line 186
    sget-object v13, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 187
    .line 188
    const/4 v8, 0x0

    .line 189
    move-object v6, v15

    .line 190
    invoke-direct/range {v6 .. v13}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 191
    .line 192
    .line 193
    :goto_1
    invoke-virtual {v14, v15}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 194
    .line 195
    .line 196
    new-instance v6, Landroid/graphics/PorterDuffXfermode;

    .line 197
    .line 198
    invoke-direct {v6, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v14, v6}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    int-to-float v8, v6

    .line 209
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    int-to-float v9, v2

    .line 214
    const/4 v6, 0x0

    .line 215
    const/4 v7, 0x0

    .line 216
    move-object v10, v14

    .line 217
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 218
    .line 219
    .line 220
    const/4 v2, 0x0

    .line 221
    invoke-virtual {v1, v2, v3}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 222
    .line 223
    .line 224
    const-string v1, "updatedBitmap"

    .line 225
    .line 226
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    return-object v4

    .line 230
    :catch_0
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 231
    .line 232
    const-string v2, "Arrow attached outside balloon. Could not get a matching color."

    .line 233
    .line 234
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw v1
.end method

.method public final y(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->w:Lz6/b;

    .line 4
    .line 5
    sget-object v1, Lz6/b;->ALIGN_FIXED:Lz6/b;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Landroid/graphics/Rect;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    filled-new-array {p1, p1}, [I

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->j:Landroid/widget/PopupWindow;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, p1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon;->r:Lcom/skydoves/balloon/Balloon$b;

    .line 33
    .line 34
    iget-object v2, v1, Lcom/skydoves/balloon/Balloon$b;->x:Lz6/a;

    .line 35
    .line 36
    sget-object v3, Lz6/a;->TOP:Lz6/a;

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    aget v5, p1, v4

    .line 42
    .line 43
    iget v6, v0, Landroid/graphics/Rect;->bottom:I

    .line 44
    .line 45
    if-ge v5, v6, :cond_1

    .line 46
    .line 47
    sget-object p1, Lz6/a;->BOTTOM:Lz6/a;

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Lcom/skydoves/balloon/Balloon$b;->b(Lz6/a;)Lcom/skydoves/balloon/Balloon$b;

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sget-object v5, Lz6/a;->BOTTOM:Lz6/a;

    .line 54
    .line 55
    if-ne v2, v5, :cond_2

    .line 56
    .line 57
    aget p1, p1, v4

    .line 58
    .line 59
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 60
    .line 61
    if-le p1, v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v1, v3}, Lcom/skydoves/balloon/Balloon$b;->b(Lz6/a;)Lcom/skydoves/balloon/Balloon$b;

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/skydoves/balloon/Balloon;->W()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final z(Landroid/view/ViewGroup;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lz7/l;->q(II)Lz7/h;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/16 v3, 0xa

    .line 16
    .line 17
    invoke-static {v1, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    check-cast v3, Lf7/I;

    .line 36
    .line 37
    invoke-virtual {v3}, Lf7/I;->nextInt()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Landroid/view/View;

    .line 64
    .line 65
    const-string v2, "child"

    .line 66
    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v0}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 71
    .line 72
    .line 73
    instance-of v2, v1, Landroid/view/ViewGroup;

    .line 74
    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    check-cast v1, Landroid/view/ViewGroup;

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Lcom/skydoves/balloon/Balloon;->z(Landroid/view/ViewGroup;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    return-void
.end method
