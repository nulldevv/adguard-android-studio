.class public final Lb2/n;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogDisableIntegrationViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lb2/n;",
        "Landroidx/lifecycle/ViewModel;",
        "Li0/c;",
        "integrationManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Li0/c;Lp2/M;)V",
        "Lm6/E;",
        "b",
        "()V",
        "a",
        "Li0/c;",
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
.field public final a:Li0/c;

.field public final b:Lp2/K;


# direct methods
.method public constructor <init>(Li0/c;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "integrationManager"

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
    iput-object p1, p0, Lb2/n;->a:Li0/c;

    .line 16
    .line 17
    const-string/jumbo p1, "tv-disable-integration-dialog-vm"

    .line 18
    .line 19
    .line 20
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lb2/n;->b:Lp2/K;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic a(Lb2/n;)Li0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/n;->a:Li0/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/n;->b:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/n$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lb2/n$a;-><init>(Lb2/n;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
