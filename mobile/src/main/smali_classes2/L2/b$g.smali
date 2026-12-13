.class public final LL2/b$g;
.super Lkotlin/jvm/internal/r;
.source "DnsCustomServerDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/b;->k(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LL2/b;

.field public final synthetic i:Ljava/lang/Integer;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(LL2/b;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/b$g;->e:LL2/b;

    .line 2
    .line 3
    iput-object p2, p0, LL2/b$g;->i:Ljava/lang/Integer;

    .line 4
    .line 5
    iput-object p3, p0, LL2/b$g;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LL2/b$g;->k:Ljava/lang/String;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL2/b$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 9

    .line 2
    iget-object v0, p0, LL2/b$g;->e:LL2/b;

    invoke-static {v0}, LL2/b;->b(LL2/b;)Ly/c;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ly/c;->L6(Z)V

    .line 3
    iget-object v2, p0, LL2/b$g;->e:LL2/b;

    iget-object v3, p0, LL2/b$g;->i:Ljava/lang/Integer;

    iget-object v4, p0, LL2/b$g;->j:Ljava/lang/String;

    iget-object v5, p0, LL2/b$g;->k:Ljava/lang/String;

    const/16 v7, 0x8

    const/4 v8, 0x0

    const/4 v6, 0x0

    invoke-static/range {v2 .. v8}, LL2/b;->i(LL2/b;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lw3/c;ILjava/lang/Object;)V

    return-void
.end method
