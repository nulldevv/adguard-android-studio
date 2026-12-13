.class public final Lq1/f$f;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterInitDecorator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq1/f;->K0(Lk3/d;Ljava/lang/String;)Z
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
.field public final synthetic e:Lq1/f;

.field public final synthetic i:Lk3/d;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lq1/f;Lk3/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq1/f$f;->e:Lq1/f;

    .line 2
    .line 3
    iput-object p2, p0, Lq1/f$f;->i:Lk3/d;

    .line 4
    .line 5
    iput-object p3, p0, Lq1/f$f;->j:Ljava/lang/String;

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
    iget-object v0, p0, Lq1/f$f;->e:Lq1/f;

    invoke-static {v0}, Lq1/f;->N(Lq1/f;)Lk3/a;

    move-result-object v0

    iget-object v1, p0, Lq1/f$f;->i:Lk3/d;

    iget-object v2, p0, Lq1/f$f;->j:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lk3/a;->K0(Lk3/d;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lq1/f$f;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
