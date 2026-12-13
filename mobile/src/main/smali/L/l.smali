.class public final LL/l;
.super Ljava/lang/Object;
.source "ImpExMigrationStorageFactoryImpl.kt"

# interfaces
.implements LL/k;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "LL/l;",
        "LL/k;",
        "Lq4/a;",
        "ufsAdapter",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lq4/a;Lm3/N;)V",
        "LL/j;",
        "a",
        "()LL/j;",
        "Lq4/a;",
        "b",
        "Lm3/N;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lq4/a;

.field public final b:Lm3/N;


# direct methods
.method public constructor <init>(Lq4/a;Lm3/N;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "ufsAdapter"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "threading"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LL/l;->a:Lq4/a;

    .line 16
    .line 17
    iput-object p2, p0, LL/l;->b:Lm3/N;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public a()LL/j;
    .locals 3

    .line 1
    new-instance v0, LL/m;

    .line 2
    .line 3
    iget-object v1, p0, LL/l;->a:Lq4/a;

    .line 4
    .line 5
    iget-object v2, p0, LL/l;->b:Lm3/N;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LL/m;-><init>(Ll4/c;Lm3/N;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
