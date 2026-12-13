.class public final Lv1/d$c$C0;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d$c;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lcom/adguard/android/service/SamsungPayService$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lcom/adguard/android/service/SamsungPayService$a;",
        "a",
        "()Lcom/adguard/android/service/SamsungPayService$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/g;

.field public final synthetic i:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/g;Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$C0;->e:Lv3/g;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$C0;->i:Lv3/e;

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
.method public final a()Lcom/adguard/android/service/SamsungPayService$a;
    .locals 7

    .line 1
    new-instance v0, Lcom/adguard/android/service/SamsungPayService$a;

    .line 2
    .line 3
    iget-object v1, p0, Lv1/d$c$C0;->e:Lv3/g;

    .line 4
    .line 5
    invoke-virtual {v1}, Lv3/g;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lv1/d$c$C0;->i:Lv3/e;

    .line 10
    .line 11
    const-class v3, LZ0/a;

    .line 12
    .line 13
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-virtual {v2, v3, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, LZ0/a;

    .line 23
    .line 24
    iget-object v3, p0, Lv1/d$c$C0;->i:Lv3/e;

    .line 25
    .line 26
    const-class v5, Lo/a;

    .line 27
    .line 28
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v3, v5, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lo/a;

    .line 37
    .line 38
    iget-object v5, p0, Lv1/d$c$C0;->i:Lv3/e;

    .line 39
    .line 40
    const-class v6, Lm3/e;

    .line 41
    .line 42
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-virtual {v5, v6, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Lm3/e;

    .line 51
    .line 52
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/adguard/android/service/SamsungPayService$a;-><init>(Landroid/content/Context;LZ0/a;Lo/a;Lm3/e;)V

    .line 53
    .line 54
    .line 55
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$C0;->a()Lcom/adguard/android/service/SamsungPayService$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
