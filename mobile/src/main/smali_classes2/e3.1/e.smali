.class public final Le3/e;
.super Landroid/content/BroadcastReceiver;
.source "IntegrationReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B\u0019\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0006\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Le3/e;",
        "Landroid/content/BroadcastReceiver;",
        "Lm3/e;",
        "bus",
        "Lm3/L;",
        "singleThread",
        "<init>",
        "(Lm3/e;Lm3/L;)V",
        "Lm3/N;",
        "threading",
        "(Lm3/e;Lm3/N;)V",
        "Landroid/content/Context;",
        "context",
        "Landroid/content/Intent;",
        "intent",
        "Le7/E;",
        "onReceive",
        "(Landroid/content/Context;Landroid/content/Intent;)V",
        "a",
        "Lm3/e;",
        "b",
        "Lm3/L;",
        "c",
        "android_apps_integration_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Le3/e$a;

.field public static final d:LC3/a;


# instance fields
.field public final a:Lm3/e;

.field public final b:Lm3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Le3/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Le3/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Le3/e;->c:Le3/e$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Le3/e;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Le3/e;->d:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lm3/e;Lm3/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    iput-object p1, p0, Le3/e;->a:Lm3/e;

    .line 3
    iput-object p2, p0, Le3/e;->b:Lm3/L;

    return-void
.end method

.method public constructor <init>(Lm3/e;Lm3/N;)V
    .locals 1

    const-string v0, "bus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "integration-sync-receiver"

    invoke-interface {p2, v0}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Le3/e;-><init>(Lm3/e;Lm3/L;)V

    return-void
.end method

.method public static final synthetic a(Le3/e;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/e;->a:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Le3/e;->d:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    sget-object v0, Le3/e;->d:LC3/a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Intent received: ["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "]"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Le3/e;->b:Lm3/L;

    .line 29
    .line 30
    new-instance v1, Le3/e$b;

    .line 31
    .line 32
    invoke-direct {v1, p1, p2, p0}, Le3/e$b;-><init>(Landroid/content/Context;Landroid/content/Intent;Le3/e;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
