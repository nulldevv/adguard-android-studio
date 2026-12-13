.class public final LS2/i$j;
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
.field public final synthetic e:LJ/p;

.field public final synthetic i:LS2/i;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:LI5/b;


# direct methods
.method public constructor <init>(LJ/p;LS2/i;ZZLI5/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/i$j;->e:LJ/p;

    .line 2
    .line 3
    iput-object p2, p0, LS2/i$j;->i:LS2/i;

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/i$j;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, LS2/i$j;->k:Z

    .line 8
    .line 9
    iput-object p5, p0, LS2/i$j;->l:LI5/b;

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
    new-instance v0, LS2/i$d$b$c;

    .line 12
    .line 13
    iget-object v4, p0, LS2/i$j;->e:LJ/p;

    .line 14
    .line 15
    iget-object v1, p0, LS2/i$j;->i:LS2/i;

    .line 16
    .line 17
    invoke-static {v1, p1}, LS2/i;->a(LS2/i;Ljava/util/Date;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    iget-object v1, p0, LS2/i$j;->i:LS2/i;

    .line 22
    .line 23
    invoke-static {v1, p2}, LS2/i;->a(LS2/i;Ljava/util/Date;)Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    iget-boolean v7, p0, LS2/i$j;->j:Z

    .line 28
    .line 29
    iget-boolean v8, p0, LS2/i$j;->k:Z

    .line 30
    .line 31
    iget-object v1, p0, LS2/i$j;->l:LI5/b;

    .line 32
    .line 33
    check-cast v1, LI5/b$c;

    .line 34
    .line 35
    invoke-virtual {v1}, LI5/b$c;->a()LI5/b$b;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    move-object v1, v0

    .line 40
    move-object v2, p1

    .line 41
    move-object v3, p2

    .line 42
    invoke-direct/range {v1 .. v9}, LS2/i$d$b$c;-><init>(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V

    .line 43
    .line 44
    .line 45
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
    invoke-virtual {p0, p1, p2}, LS2/i$j;->a(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
