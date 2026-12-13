.class public final Lcom/adguard/android/management/filtering/b$w;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->d7(I)Lm3/s;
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
.field public final synthetic e:Lcom/adguard/android/management/filtering/b;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$w;->e:Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/management/filtering/b$w;->i:I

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$w;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    new-instance v0, Lkotlin/jvm/internal/G;

    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$w;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v1}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v1

    new-instance v2, Lcom/adguard/android/management/filtering/b$w$a;

    iget-object v3, p0, Lcom/adguard/android/management/filtering/b$w;->e:Lcom/adguard/android/management/filtering/b;

    iget v4, p0, Lcom/adguard/android/management/filtering/b$w;->i:I

    invoke-direct {v2, v3, v4, v0}, Lcom/adguard/android/management/filtering/b$w$a;-><init>(Lcom/adguard/android/management/filtering/b;ILkotlin/jvm/internal/G;)V

    invoke-virtual {v1, v2}, LF/b;->y(Lkotlin/jvm/functions/Function1;)V

    .line 4
    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$w;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v1}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v1

    sget-object v2, LF/b$e;->TrafficFiltering:LF/b$e;

    invoke-virtual {v1, v0, v2}, LF/b;->i(Ljava/util/List;LF/b$e;)V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$w;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v0

    invoke-virtual {v0}, LF/b;->w()V

    return-void
.end method
