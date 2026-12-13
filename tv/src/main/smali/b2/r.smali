.class public final Lb2/r;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogRemoveCustomServersViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/r$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R#\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Lb2/r;",
        "Landroidx/lifecycle/ViewModel;",
        "Lw/b;",
        "dnsFilteringManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lw/b;Lp2/M;)V",
        "Lm6/E;",
        "d",
        "()V",
        "",
        "serverId",
        "e",
        "(I)V",
        "a",
        "Lw/b;",
        "Lc4/h;",
        "Ly4/b;",
        "Lb2/r$a;",
        "b",
        "Lc4/h;",
        "c",
        "()Lc4/h;",
        "configurationLiveData",
        "Ly4/b;",
        "configurationHolder",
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
.field public final a:Lw/b;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Ly4/b<",
            "Lb2/r$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Lb2/r$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lp2/K;


# direct methods
.method public constructor <init>(Lw/b;Lp2/M;)V
    .locals 2

    .line 1
    const-string v0, "dnsFilteringManager"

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
    iput-object p1, p0, Lb2/r;->a:Lw/b;

    .line 16
    .line 17
    new-instance p1, Lc4/h;

    .line 18
    .line 19
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lb2/r;->b:Lc4/h;

    .line 23
    .line 24
    new-instance p1, Ly4/b;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {p1, v0, v1, v0}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lb2/r;->c:Ly4/b;

    .line 32
    .line 33
    const-string p1, "remove-dns-custom-servers"

    .line 34
    .line 35
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lb2/r;->d:Lp2/K;

    .line 40
    .line 41
    return-void
.end method

.method public static final synthetic a(Lb2/r;)Ly4/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/r;->c:Ly4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lb2/r;)Lw/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/r;->a:Lw/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Ly4/b<",
            "Lb2/r$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/r;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/r;->d:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/r$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lb2/r$b;-><init>(Lb2/r;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb2/r;->a:Lw/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lw/b;->r1(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lb2/r;->d()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
