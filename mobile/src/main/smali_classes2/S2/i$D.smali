.class public final LS2/i$D;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/Date;",
        "LS2/i$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Ljava/util/Date;",
        "it",
        "LS2/i$d;",
        "a",
        "(Ljava/util/Date;)LS2/i$d;"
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
    iput-object p1, p0, LS2/i$D;->e:LJ/p;

    .line 2
    .line 3
    iput-object p2, p0, LS2/i$D;->i:LS2/i;

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/i$D;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, LS2/i$D;->k:Z

    .line 8
    .line 9
    iput-object p5, p0, LS2/i$D;->l:LI5/b;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Date;)LS2/i$d;
    .locals 8

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LS2/i$d$b$g;

    .line 7
    .line 8
    iget-object v3, p0, LS2/i$D;->e:LJ/p;

    .line 9
    .line 10
    iget-object v1, p0, LS2/i$D;->i:LS2/i;

    .line 11
    .line 12
    invoke-static {v1, p1}, LS2/i;->a(LS2/i;Ljava/util/Date;)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    iget-boolean v5, p0, LS2/i$D;->j:Z

    .line 17
    .line 18
    iget-boolean v6, p0, LS2/i$D;->k:Z

    .line 19
    .line 20
    iget-object v1, p0, LS2/i$D;->l:LI5/b;

    .line 21
    .line 22
    check-cast v1, LI5/b$c;

    .line 23
    .line 24
    invoke-virtual {v1}, LI5/b$c;->a()LI5/b$b;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p1

    .line 30
    invoke-direct/range {v1 .. v7}, LS2/i$d$b$g;-><init>(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Date;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS2/i$D;->a(Ljava/util/Date;)LS2/i$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
