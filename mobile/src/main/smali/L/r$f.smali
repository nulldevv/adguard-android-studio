.class public final LL/r$f;
.super Lkotlin/jvm/internal/r;
.source "StorageImpExManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL/r;->g(Landroid/net/Uri;Lj0/d;)Lj0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lj0/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lj0/c;",
        "a",
        "()Lj0/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LL/r;

.field public final synthetic i:Lj0/d;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LL/r;Lj0/d;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL/r$f;->e:LL/r;

    .line 2
    .line 3
    iput-object p2, p0, LL/r$f;->i:Lj0/d;

    .line 4
    .line 5
    iput-object p3, p0, LL/r$f;->j:Landroid/net/Uri;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lj0/c;
    .locals 4

    .line 1
    invoke-static {}, LL/r;->x()LC3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Request \'export settings\' received, let\'s start"

    .line 6
    .line 7
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LL/r$f;->e:LL/r;

    .line 11
    .line 12
    invoke-static {v0}, LL/r;->m(LL/r;)LL/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, LL/e;->c()Lk0/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Lj0/c$b;

    .line 23
    .line 24
    const-string v1, "Actual Terminal is not found"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lj0/c$b;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v1, p0, LL/r$f;->e:LL/r;

    .line 31
    .line 32
    invoke-static {v1}, LL/r;->i(LL/r;)LM/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, LL/r$f;->i:Lj0/d;

    .line 37
    .line 38
    invoke-virtual {v2}, Lj0/d;->b()LL/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v3, p0, LL/r$f;->i:Lj0/d;

    .line 43
    .line 44
    invoke-virtual {v3}, Lj0/d;->a()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v1, v2, v3}, LM/a;->a(LL/d;Ljava/util/List;)LL/d;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, LL/r$f;->e:LL/r;

    .line 53
    .line 54
    invoke-static {v2}, LL/r;->l(LL/r;)LM/c;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iget-object v3, p0, LL/r$f;->j:Landroid/net/Uri;

    .line 59
    .line 60
    invoke-interface {v2, v3, v0, v1}, LM/c;->a(Landroid/net/Uri;Lk0/b;LL/d;)Lj0/c;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL/r$f;->a()Lj0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
