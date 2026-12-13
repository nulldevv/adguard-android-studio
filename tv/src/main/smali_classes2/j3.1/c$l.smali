.class public final Lj3/c$l;
.super Lkotlin/jvm/internal/r;
.source "UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj3/c;->l(Lo3/c;Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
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
.field public final synthetic e:Lj3/c;

.field public final synthetic i:Lo3/c;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lj3/c;Lo3/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/c$l;->e:Lj3/c;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/c$l;->i:Lo3/c;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/c$l;->j:Ljava/lang/String;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lj3/c$l;->e:Lj3/c;

    invoke-virtual {v0}, Lj3/c;->x()Lt3/a;

    move-result-object v0

    iget-object v1, p0, Lj3/c$l;->i:Lo3/c;

    iget-object v2, p0, Lj3/c$l;->j:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lo3/a;->l(Lo3/c;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lj3/c$l;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
