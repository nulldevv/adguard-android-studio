.class public final Lh4/b$g;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh4/b;->u0(Lh4/d;Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Lh4/b;

.field public final synthetic i:Lh4/d;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lh4/b;Lh4/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh4/b$g;->e:Lh4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lh4/b$g;->i:Lh4/d;

    .line 4
    .line 5
    iput-object p3, p0, Lh4/b$g;->j:Ljava/lang/String;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 4

    .line 2
    invoke-static {}, Lh4/b;->D()LC3/n;

    move-result-object v0

    new-instance v1, Lh4/b$g$a;

    iget-object v2, p0, Lh4/b$g;->i:Lh4/d;

    iget-object v3, p0, Lh4/b$g;->j:Ljava/lang/String;

    invoke-direct {v1, v2, v3}, Lh4/b$g$a;-><init>(Lh4/d;Ljava/lang/String;)V

    invoke-interface {v0, v1}, LC3/n;->d(Lt7/a;)V

    .line 3
    iget-object v0, p0, Lh4/b$g;->e:Lh4/b;

    iget-object v1, p0, Lh4/b$g;->i:Lh4/d;

    iget-object v2, p0, Lh4/b$g;->j:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lh4/b;->i(Lh4/b;Lh4/d;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh4/b$g;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
