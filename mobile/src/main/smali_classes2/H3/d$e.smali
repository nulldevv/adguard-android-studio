.class public final LH3/d$e;
.super Lkotlin/jvm/internal/r;
.source "DnsServersManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH3/d;->g(LI3/b;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LH3/d$c;",
        "LH3/d$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LH3/d$c;",
        "data",
        "a",
        "(LH3/d$c;)LH3/d$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:LI3/b;

.field public final synthetic j:LH3/d;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(ILI3/b;LH3/d;Z)V
    .locals 0

    .line 1
    iput p1, p0, LH3/d$e;->e:I

    .line 2
    .line 3
    iput-object p2, p0, LH3/d$e;->i:LI3/b;

    .line 4
    .line 5
    iput-object p3, p0, LH3/d$e;->j:LH3/d;

    .line 6
    .line 7
    iput-boolean p4, p0, LH3/d$e;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LH3/d$c;)LH3/d$c;
    .locals 4

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LH3/d$e;->e:I

    .line 7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, LH3/d$c;->b()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ge v0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, LH3/d$c;->b()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget v1, p0, LH3/d$e;->e:I

    .line 25
    .line 26
    iget-object v2, p0, LH3/d$e;->i:LI3/b;

    .line 27
    .line 28
    invoke-interface {v0, v1, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p1}, LH3/d$c;->b()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, LH3/d$e;->i:LI3/b;

    .line 37
    .line 38
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, LH3/d$e;->j:LH3/d;

    .line 42
    .line 43
    new-instance v1, LH3/d$e$a;

    .line 44
    .line 45
    iget v2, p0, LH3/d$e;->e:I

    .line 46
    .line 47
    iget-object v3, p0, LH3/d$e;->i:LI3/b;

    .line 48
    .line 49
    invoke-direct {v1, v2, v3}, LH3/d$e$a;-><init>(ILI3/b;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1}, LH3/d;->d(LH3/d;Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, p0, LH3/d$e;->k:Z

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, LH3/d$e;->j:LH3/d;

    .line 60
    .line 61
    invoke-static {v0}, LH3/d;->b(LH3/d;)LH3/f;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v1, p0, LH3/d$e;->i:LI3/b;

    .line 66
    .line 67
    invoke-virtual {v1}, LI3/b;->a()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v0, v1}, LH3/f;->v3(Ljava/lang/Integer;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LH3/d$e;->i:LI3/b;

    .line 79
    .line 80
    invoke-virtual {p1, v0}, LH3/d$c;->g(LI3/b;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH3/d$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LH3/d$e;->a(LH3/d$c;)LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
