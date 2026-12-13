.class public final Lb2/f;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogAboutViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0001\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lb2/f;",
        "Landroidx/lifecycle/ViewModel;",
        "Landroid/content/Context;",
        "context",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lp2/M;)V",
        "",
        "rawResId",
        "Lm6/E;",
        "d",
        "(I)V",
        "a",
        "Landroid/content/Context;",
        "Lc4/h;",
        "",
        "b",
        "Lc4/h;",
        "c",
        "()Lc4/h;",
        "liveData",
        "Lp2/K;",
        "Lp2/K;",
        "singleThread",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:Lb2/f$a;

.field public static final e:LF2/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lp2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb2/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb2/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb2/f;->d:Lb2/f$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lb2/f;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lb2/f;->e:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "threading"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lb2/f;->a:Landroid/content/Context;

    .line 16
    .line 17
    new-instance p1, Lc4/h;

    .line 18
    .line 19
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lb2/f;->b:Lc4/h;

    .line 23
    .line 24
    const-string/jumbo p1, "tv-dialog-about-vm"

    .line 25
    .line 26
    .line 27
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lb2/f;->c:Lp2/K;

    .line 32
    .line 33
    return-void
.end method

.method public static final synthetic a(Lb2/f;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/f;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lb2/f;->e:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final c()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/f;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/RawRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lb2/f;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/f$b;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lb2/f$b;-><init>(Lb2/f;I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
