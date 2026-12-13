.class public final LS2/i$s;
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
.field public final synthetic e:LS2/i;

.field public final synthetic i:Z

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LS2/i;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/i$s;->e:LS2/i;

    .line 2
    .line 3
    iput-boolean p2, p0, LS2/i$s;->i:Z

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/i$s;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Date;)LS2/i$d;
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LS2/i$d$a$a;

    .line 7
    .line 8
    iget-object v1, p0, LS2/i$s;->e:LS2/i;

    .line 9
    .line 10
    invoke-static {v1, p1}, LS2/i;->a(LS2/i;Ljava/util/Date;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-boolean v2, p0, LS2/i$s;->i:Z

    .line 15
    .line 16
    iget-boolean v3, p0, LS2/i$s;->j:Z

    .line 17
    .line 18
    invoke-direct {v0, p1, v1, v2, v3}, LS2/i$d$a$a;-><init>(Ljava/util/Date;ZZZ)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Date;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS2/i$s;->a(Ljava/util/Date;)LS2/i$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
