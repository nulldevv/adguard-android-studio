.class public final Lh4/b$j;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh4/b;->I0(Lt7/a;)Le4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le4/e<",
        "+TR;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\u0008\u0000\u0010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "R",
        "Le4/e;",
        "a",
        "()Le4/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lh4/b;

.field public final synthetic i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lh4/b;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh4/b;",
            "Lt7/a<",
            "+TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lh4/b$j;->e:Lh4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lh4/b$j;->i:Lt7/a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Le4/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le4/e<",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh4/b$j;->e:Lh4/b;

    .line 2
    .line 3
    invoke-static {v0}, Lh4/b;->K(Lh4/b;)Le4/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Le4/f;->c()Lm3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lm3/a;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lh4/b;->D()LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "System calls are disabled, can\'t execute synchronously the block"

    .line 22
    .line 23
    invoke-interface {v0, v1}, LC3/n;->warn(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Le4/e$a;->a:Le4/e$a;

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_0
    new-instance v0, Le4/e$b;

    .line 30
    .line 31
    iget-object v1, p0, Lh4/b$j;->i:Lt7/a;

    .line 32
    .line 33
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Le4/e$b;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh4/b$j;->a()Le4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
