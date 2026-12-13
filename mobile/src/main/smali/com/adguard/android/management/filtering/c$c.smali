.class public final Lcom/adguard/android/management/filtering/c$c;
.super Lkotlin/jvm/internal/r;
.source "InitialSafeBrowsingUpdateAssistantImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/c;->i(LF3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/filtering/c$c$b;
    }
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
.field public final synthetic e:LF3/g;

.field public final synthetic i:Lcom/adguard/android/management/filtering/c;


# direct methods
.method public constructor <init>(LF3/g;Lcom/adguard/android/management/filtering/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/c$c;->e:LF3/g;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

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
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/c$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    invoke-static {}, Lcom/adguard/android/management/filtering/c;->b()LC3/n;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/management/filtering/c$c;->e:LF3/g;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Internet state changed to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", let\'s check if SafeBrowsing DB should be updated on application start up"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c;->e:LF3/g;

    invoke-virtual {v0}, LF3/g;->a()LF3/f;

    move-result-object v0

    invoke-virtual {v0}, LF3/f;->a()LF3/j;

    move-result-object v0

    sget-object v1, Lcom/adguard/android/management/filtering/c$c$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    const/4 v3, 0x3

    if-eq v0, v3, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/c;->c(Lcom/adguard/android/management/filtering/c;)La1/a;

    move-result-object v0

    invoke-interface {v0}, La1/a;->c1()Z

    move-result v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

    .line 5
    invoke-static {}, Lcom/adguard/android/management/filtering/c;->b()LC3/n;

    move-result-object v1

    const-string v5, "Cannot perform SafeBrowsing BD update since auto-update is disabled"

    invoke-interface {v1, v5}, LC3/n;->debug(Ljava/lang/String;)V

    .line 6
    invoke-static {v0}, Lcom/adguard/android/management/filtering/c;->a(Lcom/adguard/android/management/filtering/c;)Lm3/e;

    move-result-object v1

    invoke-static {v0}, Lcom/adguard/android/management/filtering/c;->d(Lcom/adguard/android/management/filtering/c;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v1, v0, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    return-void

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/c;->e(Lcom/adguard/android/management/filtering/c;)Lk1/d;

    move-result-object v0

    const-string v5, "safebrowsing"

    invoke-virtual {v0, v5}, LM3/c;->a(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

    .line 8
    invoke-static {}, Lcom/adguard/android/management/filtering/c;->b()LC3/n;

    move-result-object v1

    const-string v5, "Cannot perform SafeBrowsing BD update since no UpdatableModules registered for \'safebrowsing\' id"

    invoke-interface {v1, v5}, LC3/n;->debug(Ljava/lang/String;)V

    .line 9
    invoke-static {v0}, Lcom/adguard/android/management/filtering/c;->a(Lcom/adguard/android/management/filtering/c;)Lm3/e;

    move-result-object v1

    invoke-static {v0}, Lcom/adguard/android/management/filtering/c;->d(Lcom/adguard/android/management/filtering/c;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v1, v0, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    return-void

    .line 10
    :cond_2
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 11
    iget-object v1, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

    invoke-static {v1}, Lcom/adguard/android/management/filtering/c;->e(Lcom/adguard/android/management/filtering/c;)Lk1/d;

    move-result-object v1

    new-instance v2, Lcom/adguard/android/management/filtering/c$c$a;

    iget-object v3, p0, Lcom/adguard/android/management/filtering/c$c;->i:Lcom/adguard/android/management/filtering/c;

    invoke-direct {v2, v3, v0}, Lcom/adguard/android/management/filtering/c$c$a;-><init>(Lcom/adguard/android/management/filtering/c;Ljava/util/concurrent/CountDownLatch;)V

    invoke-virtual {v1, v5, v2}, LM3/c;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    :goto_0
    return-void

    .line 13
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c;->e:LF3/g;

    .line 14
    invoke-static {}, Lcom/adguard/android/management/filtering/c;->b()LC3/n;

    move-result-object v1

    invoke-virtual {v0}, LF3/g;->a()LF3/f;

    move-result-object v0

    invoke-virtual {v0}, LF3/f;->a()LF3/j;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Cannot perform SafeBrowsing BD update with connectivity state \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    return-void
.end method
