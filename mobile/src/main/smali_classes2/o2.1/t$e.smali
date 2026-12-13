.class public final Lo2/t$e;
.super Lkotlin/jvm/internal/r;
.source "FiltersCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/t;->s(IZLcom/adguard/android/management/filtering/a;)Lo2/t0;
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
.field public final synthetic e:Lcom/adguard/android/management/filtering/a;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/t$e;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    iput p2, p0, Lo2/t$e;->i:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lo2/t$e;->e:Lcom/adguard/android/management/filtering/a;

    iget v1, p0, Lo2/t$e;->i:I

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lp1/d;->c()Lp1/b;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lp1/b;->a()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    move v1, v2

    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lo2/t$e;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
