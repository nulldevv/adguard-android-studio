.class public final Lcom/adguard/android/management/filtering/b$m;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->Tb(Ljava/util/List;)Ljava/util/Map;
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
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/management/filtering/b;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/adguard/android/management/filtering/b;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/adguard/android/management/filtering/b;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$m;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$m;->i:Lcom/adguard/android/management/filtering/b;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/management/filtering/b$m;->j:Z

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$m;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 11

    .line 2
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->A5()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/android/management/filtering/b$d;->a()LC3/n;

    move-result-object v0

    iget-object v8, p0, Lcom/adguard/android/management/filtering/b$m;->e:Ljava/util/List;

    iget-object v9, p0, Lcom/adguard/android/management/filtering/b$m;->i:Lcom/adguard/android/management/filtering/b;

    iget-boolean v10, p0, Lcom/adguard/android/management/filtering/b$m;->j:Z

    .line 3
    :try_start_0
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->A5()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/b$d;->a()LC3/n;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Updating missing filters with ids "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 4
    invoke-static {v9}, Lcom/adguard/android/management/filtering/b;->o7(Lcom/adguard/android/management/filtering/b;)LE/f;

    move-result-object v1

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v2, v8

    invoke-static/range {v1 .. v7}, LE/f;->h(LE/f;Ljava/util/List;ZIZILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateResult;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 5
    invoke-virtual {v1}, Lcom/adguard/flm/protobuf/UpdateResult;->getUpdated_list()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    const/4 v3, 0x1

    xor-int/2addr v2, v3

    if-eqz v2, :cond_6

    .line 6
    invoke-virtual {v1}, Lcom/adguard/flm/protobuf/UpdateResult;->getUpdated_list()Ljava/util/List;

    move-result-object v1

    .line 7
    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 9
    check-cast v4, Lcom/adguard/flm/protobuf/FullFilterList;

    .line 10
    invoke-virtual {v4}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 11
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v1

    goto/16 :goto_3

    .line 12
    :cond_0
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->A5()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/b$d;->a()LC3/n;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "The following filters were updated: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, LC3/n;->debug(Ljava/lang/String;)V

    if-nez v10, :cond_1

    goto :goto_2

    .line 13
    :cond_1
    invoke-static {v9}, Lcom/adguard/android/management/filtering/b;->N6(Lcom/adguard/android/management/filtering/b;)LE/d;

    move-result-object v1

    invoke-virtual {v1, v2}, LE/d;->g(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 14
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    .line 15
    :cond_2
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    .line 16
    invoke-virtual {v4}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-lez v4, :cond_3

    goto :goto_2

    :cond_4
    :goto_1
    const/4 v3, 0x0

    .line 17
    :cond_5
    :goto_2
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->A5()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/b$d;->a()LC3/n;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Notify about the updated filters "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", initial read succeeded: "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    if-eqz v3, :cond_7

    .line 18
    invoke-static {v9}, Lcom/adguard/android/management/filtering/b;->xb(Lcom/adguard/android/management/filtering/b;)V

    goto :goto_4

    .line 19
    :cond_6
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->A5()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/b$d;->a()LC3/n;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to update filters with ids "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LC3/n;->warn(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    .line 20
    :goto_3
    const-string v2, "Error occurred while method running safe"

    .line 21
    invoke-interface {v0, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_7
    :goto_4
    return-void
.end method
