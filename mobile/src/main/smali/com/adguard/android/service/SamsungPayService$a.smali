.class public final Lcom/adguard/android/service/SamsungPayService$a;
.super Ljava/lang/Object;
.source "SamsungPayService.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/SamsungPayService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/SamsungPayService$a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/android/service/SamsungPayService$a;",
        "",
        "Landroid/content/Context;",
        "context",
        "LZ0/a;",
        "manager",
        "Lo/a;",
        "androidPermissionManager",
        "Lm3/e;",
        "bus",
        "<init>",
        "(Landroid/content/Context;LZ0/a;Lo/a;Lm3/e;)V",
        "LT0/i;",
        "info",
        "Le7/E;",
        "d",
        "(LT0/i;)V",
        "Lu1/a$b;",
        "event",
        "c",
        "(Lu1/a$b;)V",
        "a",
        "Landroid/content/Context;",
        "b",
        "LZ0/a;",
        "Lo/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LZ0/a;

.field public final c:Lo/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LZ0/a;Lo/a;Lm3/e;)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    const-string v4, "context"

    .line 6
    .line 7
    invoke-static {p1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v4, "manager"

    .line 11
    .line 12
    invoke-static {p2, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v4, "androidPermissionManager"

    .line 16
    .line 17
    invoke-static {p3, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v4, "bus"

    .line 21
    .line 22
    move-object/from16 v11, p4

    .line 23
    .line 24
    invoke-static {v11, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, v0, Lcom/adguard/android/service/SamsungPayService$a;->a:Landroid/content/Context;

    .line 31
    .line 32
    iput-object v2, v0, Lcom/adguard/android/service/SamsungPayService$a;->b:LZ0/a;

    .line 33
    .line 34
    iput-object v3, v0, Lcom/adguard/android/service/SamsungPayService$a;->c:Lo/a;

    .line 35
    .line 36
    new-instance v10, Lcom/adguard/android/service/SamsungPayService$a$a;

    .line 37
    .line 38
    invoke-direct {v10, p0}, Lcom/adguard/android/service/SamsungPayService$a$a;-><init>(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    const-class v1, LT0/i;

    .line 42
    .line 43
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    const/4 v9, 0x1

    .line 50
    move-object/from16 v5, p4

    .line 51
    .line 52
    invoke-interface/range {v5 .. v10}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 53
    .line 54
    .line 55
    new-instance v10, Lcom/adguard/android/service/SamsungPayService$a$b;

    .line 56
    .line 57
    invoke-direct {v10, p0}, Lcom/adguard/android/service/SamsungPayService$a$b;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const-class v1, Lu1/a$b;

    .line 61
    .line 62
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-interface/range {v5 .. v10}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/SamsungPayService$a;Lu1/a$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/SamsungPayService$a;->c(Lu1/a$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/android/service/SamsungPayService$a;LT0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/SamsungPayService$a;->d(LT0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c(Lu1/a$b;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/adguard/android/service/SamsungPayService$a;->b:LZ0/a;

    .line 2
    .line 3
    invoke-interface {p1}, LZ0/a;->B0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "Samsung Pay autopause is disabled, do nothing"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/service/SamsungPayService$a;->c:Lo/a;

    .line 22
    .line 23
    invoke-interface {p1}, Lo/a;->a()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    sget-object p1, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v0, "Should not schedule exact alarms, do nothing"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    sget-object p1, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService$a;->a:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/adguard/android/service/SamsungPayService$b;->m(Lcom/adguard/android/service/SamsungPayService$b;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-wide/16 v2, 0x7d0

    .line 50
    .line 51
    invoke-static {p1, v0, v1, v2, v3}, Lcom/adguard/android/service/SamsungPayService$b;->o(Lcom/adguard/android/service/SamsungPayService$b;Landroid/content/Context;Ljava/lang/String;J)Z

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final d(LT0/i;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/adguard/android/service/SamsungPayService$a$c;->a:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p1, v0, p1

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object p1, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "Protection is started, cancelling Samsung Pay alarms and stopping the service"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService$a;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {p1, v0}, Lcom/adguard/android/service/SamsungPayService$b;->l(Lcom/adguard/android/service/SamsungPayService$b;Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService$a;->a:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ld4/a;->k(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method
