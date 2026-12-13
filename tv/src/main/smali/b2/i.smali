.class public final Lb2/i;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogAdvancedViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/i$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0013\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lb2/i;",
        "Landroidx/lifecycle/ViewModel;",
        "Lf1/a;",
        "vpnSettingsManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lf1/a;Lp2/M;)V",
        "Lm6/E;",
        "c",
        "()V",
        "",
        "value",
        "d",
        "(Z)V",
        "a",
        "Lf1/a;",
        "Lc4/h;",
        "Lb2/i$a;",
        "b",
        "Lc4/h;",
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


# instance fields
.field public final a:Lf1/a;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Lb2/i$a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lp2/K;


# direct methods
.method public constructor <init>(Lf1/a;Lp2/M;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "vpnSettingsManager"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string/jumbo v0, "threading"

    .line 8
    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lb2/i;->a:Lf1/a;

    .line 17
    .line 18
    new-instance p1, Lc4/h;

    .line 19
    .line 20
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lb2/i;->b:Lc4/h;

    .line 24
    .line 25
    const-string/jumbo p1, "tv-advanced-dialog-view-model"

    .line 26
    .line 27
    .line 28
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lb2/i;->c:Lp2/K;

    .line 33
    .line 34
    return-void
.end method

.method public static final synthetic a(Lb2/i;)Lf1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/i;->a:Lf1/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Lb2/i$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/i;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/i;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/i$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lb2/i$b;-><init>(Lb2/i;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final d(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/i;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/i$c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lb2/i$c;-><init>(Lb2/i;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
