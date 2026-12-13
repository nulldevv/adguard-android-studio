.class public final LJ/p$d;
.super Lkotlin/jvm/internal/r;
.source "StorageImpExManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/p;->b(Landroid/net/Uri;Lf0/c;)Lf0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lf0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lf0/b;",
        "a",
        "()Lf0/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LJ/p;

.field public final synthetic i:Lf0/c;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LJ/p;Lf0/c;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/p$d;->e:LJ/p;

    .line 2
    .line 3
    iput-object p2, p0, LJ/p$d;->i:Lf0/c;

    .line 4
    .line 5
    iput-object p3, p0, LJ/p$d;->j:Landroid/net/Uri;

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
.method public final a()Lf0/b;
    .locals 4

    .line 1
    invoke-static {}, LJ/p;->p()LF2/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Request \'export settings\' received, let\'s start"

    .line 6
    .line 7
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LJ/p$d;->e:LJ/p;

    .line 11
    .line 12
    invoke-static {v0}, LJ/p;->h(LJ/p;)LJ/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, LJ/d;->a()Lg0/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Lf0/b$b;

    .line 23
    .line 24
    const-string v1, "Actual Terminal is not found"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lf0/b$b;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v1, p0, LJ/p$d;->e:LJ/p;

    .line 31
    .line 32
    invoke-static {v1}, LJ/p;->d(LJ/p;)LK/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, LJ/p$d;->i:Lf0/c;

    .line 37
    .line 38
    invoke-virtual {v2}, Lf0/c;->b()LJ/c;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v3, p0, LJ/p$d;->i:Lf0/c;

    .line 43
    .line 44
    invoke-virtual {v3}, Lf0/c;->a()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v1, v2, v3}, LK/a;->a(LJ/c;Ljava/util/List;)LJ/c;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, LJ/p$d;->e:LJ/p;

    .line 53
    .line 54
    invoke-static {v2}, LJ/p;->g(LJ/p;)LK/c;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iget-object v3, p0, LJ/p$d;->j:Landroid/net/Uri;

    .line 59
    .line 60
    invoke-interface {v2, v3, v0, v1}, LK/c;->b(Landroid/net/Uri;Lg0/b;LJ/c;)Lf0/b;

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
    invoke-virtual {p0}, LJ/p$d;->a()Lf0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
