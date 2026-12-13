.class public final Lcom/adguard/android/receiver/AutomationReceiver;
.super Landroid/content/BroadcastReceiver;
.source "AutomationReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/receiver/AutomationReceiver$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\r\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/receiver/AutomationReceiver;",
        "Landroid/content/BroadcastReceiver;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Landroid/content/Intent;",
        "intent",
        "Le7/E;",
        "onReceive",
        "(Landroid/content/Context;Landroid/content/Intent;)V",
        "Lm/b;",
        "a",
        "Le7/g;",
        "c",
        "()Lm/b;",
        "automationManager",
        "Lm3/N;",
        "b",
        "d",
        "()Lm3/N;",
        "threading",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Lcom/adguard/android/receiver/AutomationReceiver$a;

.field public static final d:LC3/n;


# instance fields
.field public final a:Le7/g;

.field public final b:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/receiver/AutomationReceiver$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/AutomationReceiver$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/receiver/AutomationReceiver;->c:Lcom/adguard/android/receiver/AutomationReceiver$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/receiver/AutomationReceiver;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/android/receiver/AutomationReceiver;->d:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/receiver/AutomationReceiver$c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/AutomationReceiver$c;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/receiver/AutomationReceiver;->a:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/receiver/AutomationReceiver$d;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/AutomationReceiver$d;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/receiver/AutomationReceiver;->b:Le7/g;

    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/receiver/AutomationReceiver;)Lm/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/AutomationReceiver;->c()Lm/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/receiver/AutomationReceiver;->d:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final c()Lm/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/AutomationReceiver;->a:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final d()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/AutomationReceiver;->b:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/AutomationReceiver;->d()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/adguard/android/receiver/AutomationReceiver$b;

    .line 10
    .line 11
    invoke-direct {v1, p2, p1, p0}, Lcom/adguard/android/receiver/AutomationReceiver$b;-><init>(Landroid/content/Intent;Landroid/content/Context;Lcom/adguard/android/receiver/AutomationReceiver;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
