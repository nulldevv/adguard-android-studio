.class public final LJ/k;
.super Ljava/lang/Object;
.source "ImpExMigrationStorageFactoryImpl.kt"

# interfaces
.implements LJ/j;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "LJ/k;",
        "LJ/j;",
        "Lt3/a;",
        "ufsAdapter",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lt3/a;Lp2/M;)V",
        "LJ/i;",
        "a",
        "()LJ/i;",
        "Lt3/a;",
        "b",
        "Lp2/M;",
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
.field public final a:Lt3/a;

.field public final b:Lp2/M;


# direct methods
.method public constructor <init>(Lt3/a;Lp2/M;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "ufsAdapter"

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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LJ/k;->a:Lt3/a;

    .line 17
    .line 18
    iput-object p2, p0, LJ/k;->b:Lp2/M;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public a()LJ/i;
    .locals 3

    .line 1
    new-instance v0, LJ/l;

    .line 2
    .line 3
    iget-object v1, p0, LJ/k;->a:Lt3/a;

    .line 4
    .line 5
    iget-object v2, p0, LJ/k;->b:Lp2/M;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LJ/l;-><init>(Lo3/a;Lp2/M;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
