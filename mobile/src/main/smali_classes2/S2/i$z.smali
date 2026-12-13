.class public final LS2/i$z;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateViewModel.kt"

# interfaces
.implements Lt7/a;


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
        "Lt7/a<",
        "LS2/i$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LS2/i$d;",
        "a",
        "()LS2/i$d;"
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

.field public final synthetic j:Z

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LI5/b;IZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/i$z;->e:LI5/b;

    .line 2
    .line 3
    iput p2, p0, LS2/i$z;->i:I

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/i$z;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, LS2/i$z;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LS2/i$d;
    .locals 5

    .line 1
    new-instance v0, LS2/i$d$b$i;

    .line 2
    .line 3
    sget-object v1, LJ/p;->Companion:LJ/p$a;

    .line 4
    .line 5
    iget-object v2, p0, LS2/i$z;->e:LI5/b;

    .line 6
    .line 7
    check-cast v2, LI5/b$c;

    .line 8
    .line 9
    invoke-virtual {v2}, LI5/b$c;->a()LI5/b$b;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget v3, p0, LS2/i$z;->i:I

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, LJ/p$a;->a(LI5/b$b;I)LJ/p;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-boolean v2, p0, LS2/i$z;->j:Z

    .line 20
    .line 21
    iget-boolean v3, p0, LS2/i$z;->k:Z

    .line 22
    .line 23
    iget-object v4, p0, LS2/i$z;->e:LI5/b;

    .line 24
    .line 25
    check-cast v4, LI5/b$c;

    .line 26
    .line 27
    invoke-virtual {v4}, LI5/b$c;->a()LI5/b$b;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-direct {v0, v1, v2, v3, v4}, LS2/i$d$b$i;-><init>(LJ/p;ZZLI5/b$b;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS2/i$z;->a()LS2/i$d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
