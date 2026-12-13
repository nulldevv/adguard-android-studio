.class public final Lcom/adguard/android/management/SupportManager$c;
.super Lkotlin/jvm/internal/r;
.source "SupportManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/SupportManager;->l(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/SupportManager$c$b;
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
.field public final synthetic e:Lcom/adguard/android/management/SupportManager;

.field public final synthetic i:Z

.field public final synthetic j:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lq0/a$h;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Lcom/adguard/android/management/SupportManager$FeedbackType;

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/SupportManager;ZLjava/util/Set;Ljava/lang/String;Lcom/adguard/android/management/SupportManager$FeedbackType;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/management/SupportManager;",
            "Z",
            "Ljava/util/Set<",
            "+",
            "Lq0/a$h;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/adguard/android/management/SupportManager$FeedbackType;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/management/SupportManager$c;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/management/SupportManager$c;->j:Ljava/util/Set;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/management/SupportManager$c;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/management/SupportManager$c;->l:Lcom/adguard/android/management/SupportManager$FeedbackType;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/management/SupportManager$c;->m:Ljava/lang/String;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/SupportManager$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    invoke-static {v0}, Lcom/adguard/android/management/SupportManager;->g(Lcom/adguard/android/management/SupportManager;)Lq0/a;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    invoke-virtual {v1}, Lcom/adguard/android/management/SupportManager;->j()Landroid/content/Context;

    move-result-object v1

    .line 4
    iget-boolean v2, p0, Lcom/adguard/android/management/SupportManager$c;->i:Z

    if-eqz v2, :cond_0

    const-string v2, "logs_and_settings"

    goto :goto_0

    :cond_0
    const-string v2, "settings"

    .line 5
    :goto_0
    iget-object v3, p0, Lcom/adguard/android/management/SupportManager$c;->j:Ljava/util/Set;

    .line 6
    invoke-virtual {v0, v1, v2, v3}, Lq0/a;->i(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ljava/io/File;

    move-result-object v0

    .line 7
    :try_start_0
    invoke-static {}, Lcom/adguard/android/management/SupportManager;->d()LC3/n;

    move-result-object v1

    const-string v2, "Sending support message"

    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    invoke-static {v1}, Lcom/adguard/android/management/SupportManager;->c(Lcom/adguard/android/management/SupportManager;)LQ3/a;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    invoke-static {v2}, Lcom/adguard/android/management/SupportManager;->e(Lcom/adguard/android/management/SupportManager;)LD1/h;

    move-result-object v2

    invoke-interface {v2}, LD1/h;->k()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/adguard/android/management/SupportManager$c$a;

    iget-object v5, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    iget-object v6, p0, Lcom/adguard/android/management/SupportManager$c;->k:Ljava/lang/String;

    iget-object v7, p0, Lcom/adguard/android/management/SupportManager$c;->l:Lcom/adguard/android/management/SupportManager$FeedbackType;

    iget-object v8, p0, Lcom/adguard/android/management/SupportManager$c;->m:Ljava/lang/String;

    move-object v4, v3

    move-object v9, v0

    invoke-direct/range {v4 .. v9}, Lcom/adguard/android/management/SupportManager$c$a;-><init>(Lcom/adguard/android/management/SupportManager;Ljava/lang/String;Lcom/adguard/android/management/SupportManager$FeedbackType;Ljava/lang/String;Ljava/io/File;)V

    invoke-interface {v1, v2, v3}, LQ3/a;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;

    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/adguard/android/management/SupportManager$c;->l:Lcom/adguard/android/management/SupportManager$FeedbackType;

    iget-object v3, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    .line 10
    sget-object v4, Lcom/adguard/android/management/SupportManager$c$b;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v4, v2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq v2, v4, :cond_2

    const/4 v4, 0x2

    if-eq v2, v4, :cond_1

    goto :goto_1

    .line 11
    :cond_1
    invoke-virtual {v3, v5}, Lcom/adguard/android/management/SupportManager;->m(Ljava/lang/String;)V

    goto :goto_1

    :catchall_0
    move-exception v1

    goto/16 :goto_6

    :catch_0
    move-exception v1

    goto :goto_4

    .line 12
    :cond_2
    invoke-virtual {v3, v5}, Lcom/adguard/android/management/SupportManager;->n(Ljava/lang/String;)V

    .line 13
    :goto_1
    invoke-static {}, Lcom/adguard/android/management/SupportManager;->d()LC3/n;

    move-result-object v2

    invoke-virtual {v1}, LQ3/l;->c()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Response code of sending support message is: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, LC3/n;->debug(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v1}, LQ3/l;->c()I

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v2, 0xc8

    const-class v4, Lcom/adguard/android/management/SupportManager$b;

    if-eq v1, v2, :cond_4

    const/16 v2, 0x19d

    if-eq v1, v2, :cond_3

    .line 15
    :try_start_1
    invoke-static {v3}, Lcom/adguard/android/management/SupportManager;->a(Lcom/adguard/android/management/SupportManager;)Lm3/e;

    move-result-object v1

    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/management/SupportManager$b$b;->a:Lcom/adguard/android/management/SupportManager$b$b;

    invoke-interface {v1, v2, v3}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    .line 16
    :cond_3
    invoke-static {v3}, Lcom/adguard/android/management/SupportManager;->a(Lcom/adguard/android/management/SupportManager;)Lm3/e;

    move-result-object v1

    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/management/SupportManager$b$a;->a:Lcom/adguard/android/management/SupportManager$b$a;

    invoke-interface {v1, v2, v3}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    .line 17
    :cond_4
    invoke-static {v3}, Lcom/adguard/android/management/SupportManager;->a(Lcom/adguard/android/management/SupportManager;)Lm3/e;

    move-result-object v1

    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/management/SupportManager$b$c;->a:Lcom/adguard/android/management/SupportManager$b$c;

    invoke-interface {v1, v2, v3}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_2
    if-eqz v0, :cond_5

    .line 18
    :goto_3
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    goto :goto_5

    .line 19
    :goto_4
    :try_start_2
    invoke-static {}, Lcom/adguard/android/management/SupportManager;->d()LC3/n;

    move-result-object v2

    const-string v3, "Error requesting login"

    invoke-interface {v2, v3, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    iget-object v1, p0, Lcom/adguard/android/management/SupportManager$c;->e:Lcom/adguard/android/management/SupportManager;

    invoke-static {v1}, Lcom/adguard/android/management/SupportManager;->a(Lcom/adguard/android/management/SupportManager;)Lm3/e;

    move-result-object v1

    sget-object v2, Lcom/adguard/android/management/SupportManager$b$b;->a:Lcom/adguard/android/management/SupportManager$b$b;

    .line 21
    const-class v3, Lcom/adguard/android/management/SupportManager$b$b;

    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    invoke-interface {v1, v3, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_5
    return-void

    :goto_6
    if-eqz v0, :cond_6

    .line 22
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    :cond_6
    throw v1
.end method
