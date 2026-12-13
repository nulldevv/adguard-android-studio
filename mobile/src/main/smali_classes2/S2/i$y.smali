.class public final LS2/i$y;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/i;->n(LI5/b;LJ/l;IZZ)LS2/i$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/util/Date;",
        "Ljava/util/Date;",
        "LS2/i$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Ljava/util/Date;",
        "personal",
        "intermediate",
        "LS2/i$d;",
        "a",
        "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI5/b;

.field public final synthetic i:I

.field public final synthetic j:LS2/i;

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(LI5/b;ILS2/i;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/i$y;->e:LI5/b;

    .line 2
    .line 3
    iput p2, p0, LS2/i$y;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LS2/i$y;->j:LS2/i;

    .line 6
    .line 7
    iput-boolean p4, p0, LS2/i$y;->k:Z

    .line 8
    .line 9
    iput-boolean p5, p0, LS2/i$y;->l:Z

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;
    .locals 10

    .line 1
    const-string v0, "personal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "intermediate"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LS2/i$d$b$j;

    .line 12
    .line 13
    sget-object v1, LJ/p;->Companion:LJ/p$a;

    .line 14
    .line 15
    iget-object v2, p0, LS2/i$y;->e:LI5/b;

    .line 16
    .line 17
    check-cast v2, LI5/b$c;

    .line 18
    .line 19
    invoke-virtual {v2}, LI5/b$c;->a()LI5/b$b;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget v3, p0, LS2/i$y;->i:I

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3}, LJ/p$a;->a(LI5/b$b;I)LJ/p;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v1, p0, LS2/i$y;->j:LS2/i;

    .line 30
    .line 31
    invoke-static {v1, p1}, LS2/i;->a(LS2/i;Ljava/util/Date;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    iget-object v1, p0, LS2/i$y;->j:LS2/i;

    .line 36
    .line 37
    invoke-static {v1, p2}, LS2/i;->a(LS2/i;Ljava/util/Date;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    iget-boolean v7, p0, LS2/i$y;->k:Z

    .line 42
    .line 43
    iget-boolean v8, p0, LS2/i$y;->l:Z

    .line 44
    .line 45
    iget-object v1, p0, LS2/i$y;->e:LI5/b;

    .line 46
    .line 47
    check-cast v1, LI5/b$c;

    .line 48
    .line 49
    invoke-virtual {v1}, LI5/b$c;->a()LI5/b$b;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    move-object v1, v0

    .line 54
    move-object v2, p1

    .line 55
    move-object v3, p2

    .line 56
    invoke-direct/range {v1 .. v9}, LS2/i$d$b$j;-><init>(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Date;

    .line 2
    .line 3
    check-cast p2, Ljava/util/Date;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LS2/i$y;->a(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
