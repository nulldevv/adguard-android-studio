.class public final Lcom/adguard/android/management/filtering/b$r;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->Dc(Lh/d$e;)V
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

.field public final synthetic i:Lh/d$e;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;Lh/d$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$r;->e:Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$r;->i:Lh/d$e;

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
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$r;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v0

    invoke-virtual {v0}, LF/b;->v()Ljava/util/Map;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 6
    check-cast v3, LF/a;

    .line 7
    invoke-virtual {v3}, Lz1/m;->d()Ljava/util/List;

    move-result-object v3

    .line 8
    invoke-static {v2, v3}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    goto :goto_0

    .line 9
    :cond_0
    invoke-static {v2}, Lf7/q;->X0(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v1

    .line 10
    iget-object v2, p0, Lcom/adguard/android/management/filtering/b$r;->i:Lh/d$e;

    invoke-virtual {v2}, Lh/d$e;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    .line 11
    iget-object v2, p0, Lcom/adguard/android/management/filtering/b$r;->i:Lh/d$e;

    invoke-virtual {v2}, Lh/d$e;->b()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const-class v2, Lcom/adguard/android/management/filtering/a$a;

    if-nez v0, :cond_1

    if-nez v1, :cond_1

    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$r;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->S2(Lcom/adguard/android/management/filtering/b;)Lm3/e;

    move-result-object v0

    sget-object v1, Lcom/adguard/android/management/filtering/a$a;->a:Lcom/adguard/android/management/filtering/a$a;

    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    .line 13
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$r;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v0

    invoke-virtual {v0}, LF/b;->w()V

    .line 14
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$r;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v0

    invoke-virtual {v0}, LF/b;->v()Ljava/util/Map;

    .line 15
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$r;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->S2(Lcom/adguard/android/management/filtering/b;)Lm3/e;

    move-result-object v0

    sget-object v1, Lcom/adguard/android/management/filtering/a$a;->a:Lcom/adguard/android/management/filtering/a$a;

    .line 16
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
