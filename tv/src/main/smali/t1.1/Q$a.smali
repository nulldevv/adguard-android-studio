.class public final Lt1/Q$a;
.super Lkotlin/jvm/internal/r;
.source "ProtectionSettingsStorageImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt1/Q;-><init>(Lr3/b;La3/c;Lo3/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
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
.field public final synthetic e:Lt1/Q;


# direct methods
.method public constructor <init>(Lt1/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt1/Q$a;->e:Lt1/Q;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lt1/Q$a;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 2

    .line 2
    iget-object v0, p0, Lt1/Q$a;->e:Lt1/Q;

    invoke-static {v0}, Lt1/Q;->l(Lt1/Q;)Lo3/a;

    move-result-object v0

    invoke-interface {v0}, Lo3/a;->q()Lo3/c;

    move-result-object v0

    const-string v1, "certs"

    invoke-interface {v0, v1}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    move-result-object v0

    invoke-interface {v0}, Lo3/c;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
