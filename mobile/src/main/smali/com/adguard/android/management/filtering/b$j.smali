.class public final Lcom/adguard/android/management/filtering/b$j;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->Db(LV/c;)V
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
.field public final synthetic e:LV/c;

.field public final synthetic i:Lcom/adguard/android/management/filtering/b;


# direct methods
.method public constructor <init>(LV/c;Lcom/adguard/android/management/filtering/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$j;->e:LV/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$j;->i:Lcom/adguard/android/management/filtering/b;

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
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$j;->e:LV/c;

    invoke-virtual {v0}, LV/c;->Q()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$j;->i:Lcom/adguard/android/management/filtering/b;

    if-eqz v0, :cond_0

    .line 3
    sget-object v2, Lcom/adguard/android/management/filtering/b$e;->Overwrite:Lcom/adguard/android/management/filtering/b$e;

    sget-object v3, Lcom/adguard/android/management/filtering/b$j$a;->e:Lcom/adguard/android/management/filtering/b$j$a;

    invoke-static {v1, v0, v2, v3}, Lcom/adguard/android/management/filtering/b;->e2(Lcom/adguard/android/management/filtering/b;Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$j;->e:LV/c;

    invoke-virtual {v0}, LV/c;->i()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$j;->i:Lcom/adguard/android/management/filtering/b;

    if-eqz v0, :cond_1

    .line 5
    sget-object v2, Lcom/adguard/android/management/filtering/b$e;->Overwrite:Lcom/adguard/android/management/filtering/b$e;

    sget-object v3, Lcom/adguard/android/management/filtering/b$j$b;->e:Lcom/adguard/android/management/filtering/b$j$b;

    invoke-static {v1, v0, v2, v3}, Lcom/adguard/android/management/filtering/b;->e2(Lcom/adguard/android/management/filtering/b;Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V

    :cond_1
    return-void
.end method
