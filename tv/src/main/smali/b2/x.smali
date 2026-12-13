.class public final Lb2/x;
.super Landroidx/lifecycle/ViewModel;
.source "TvLogInLicenseKeyViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u001d\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lb2/x;",
        "Landroidx/lifecycle/ViewModel;",
        "LE0/a;",
        "plusManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(LE0/a;Lp2/M;)V",
        "",
        "key",
        "Lm6/E;",
        "b",
        "(Ljava/lang/String;)V",
        "a",
        "LE0/a;",
        "Lc4/h;",
        "LH0/d;",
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


# instance fields
.field public final a:LE0/a;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "LH0/d;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lp2/K;


# direct methods
.method public constructor <init>(LE0/a;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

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
    iput-object p1, p0, Lb2/x;->a:LE0/a;

    .line 16
    .line 17
    new-instance p1, Lc4/h;

    .line 18
    .line 19
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lb2/x;->b:Lc4/h;

    .line 23
    .line 24
    const-string/jumbo p1, "tv-log-in-license-key-vm"

    .line 25
    .line 26
    .line 27
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lb2/x;->c:Lp2/K;

    .line 32
    .line 33
    return-void
.end method

.method public static final synthetic a(Lb2/x;)LE0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/x;->a:LE0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb2/x;->c:Lp2/K;

    .line 7
    .line 8
    new-instance v1, Lb2/x$a;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lb2/x$a;-><init>(Lb2/x;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "LH0/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/x;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method
