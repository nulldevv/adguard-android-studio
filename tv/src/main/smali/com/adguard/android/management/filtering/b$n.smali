.class public final Lcom/adguard/android/management/filtering/b$n;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->h1()Ljava/util/Map;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Map<",
        "Ljava/lang/Integer;",
        "+",
        "LD/a;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "",
        "LD/a;",
        "invoke",
        "()Ljava/util/Map;",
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
.field public final synthetic e:Lcom/adguard/android/management/filtering/b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$n;->e:Lcom/adguard/android/management/filtering/b;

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
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$n;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LD/a;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$n;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->e2(Lcom/adguard/android/management/filtering/b;)LD/b;

    move-result-object v0

    invoke-virtual {v0}, LD/b;->r()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
