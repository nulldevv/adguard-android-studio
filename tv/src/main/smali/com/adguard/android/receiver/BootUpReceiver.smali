.class public final Lcom/adguard/android/receiver/BootUpReceiver;
.super Landroid/content/BroadcastReceiver;
.source "BootUpReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/receiver/BootUpReceiver$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 ,2\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ!\u0010\r\u001a\u00020\u0008*\u00020\u00042\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u0016\u001a\u0004\u0008!\u0010\"R\u001b\u0010\u0010\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010\u0016\u001a\u0004\u0008%\u0010&R\u001b\u0010+\u001a\u00020\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010\u0016\u001a\u0004\u0008)\u0010*\u00a8\u0006-"
    }
    d2 = {
        "Lcom/adguard/android/receiver/BootUpReceiver;",
        "Landroid/content/BroadcastReceiver;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Landroid/content/Intent;",
        "intent",
        "Lm6/E;",
        "onReceive",
        "(Landroid/content/Context;Landroid/content/Intent;)V",
        "Lkotlin/Function0;",
        "payload",
        "n",
        "(Landroid/content/Context;LB6/a;)V",
        "Lp2/e;",
        "bus",
        "",
        "m",
        "(Landroid/content/Context;Lp2/e;)Z",
        "LS0/a;",
        "a",
        "Lm6/g;",
        "j",
        "()LS0/a;",
        "protectionSettingsManager",
        "LU0/a;",
        "b",
        "k",
        "()LU0/a;",
        "settingsManager",
        "LN0/g;",
        "c",
        "i",
        "()LN0/g;",
        "protectionManager",
        "d",
        "h",
        "()Lp2/e;",
        "Lp2/M;",
        "e",
        "l",
        "()Lp2/M;",
        "threading",
        "f",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:Lcom/adguard/android/receiver/BootUpReceiver$a;

.field public static final g:LF2/n;


# instance fields
.field public final a:Lm6/g;

.field public final b:Lm6/g;

.field public final c:Lm6/g;

.field public final d:Lm6/g;

.field public final e:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/receiver/BootUpReceiver$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/BootUpReceiver$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/receiver/BootUpReceiver;->f:Lcom/adguard/android/receiver/BootUpReceiver$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/receiver/BootUpReceiver;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/android/receiver/BootUpReceiver;->g:LF2/n;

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
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/receiver/BootUpReceiver$c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/BootUpReceiver$c;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->a:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/receiver/BootUpReceiver$d;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/BootUpReceiver$d;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->b:Lm6/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/receiver/BootUpReceiver$e;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/BootUpReceiver$e;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->c:Lm6/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/receiver/BootUpReceiver$f;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/BootUpReceiver$f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->d:Lm6/g;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/receiver/BootUpReceiver$g;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/adguard/android/receiver/BootUpReceiver$g;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->e:Lm6/g;

    .line 61
    .line 62
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/receiver/BootUpReceiver;)Lp2/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver;->h()Lp2/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/receiver/BootUpReceiver;->g:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c(Lcom/adguard/android/receiver/BootUpReceiver;)LN0/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver;->i()LN0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Lcom/adguard/android/receiver/BootUpReceiver;)LS0/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver;->j()LS0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/android/receiver/BootUpReceiver;)LU0/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver;->k()LU0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;Lp2/e;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/receiver/BootUpReceiver;->m(Landroid/content/Context;Lp2/e;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic g(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;LB6/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/receiver/BootUpReceiver;->n(Landroid/content/Context;LB6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final h()Lp2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->d:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i()LN0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->c:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LN0/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j()LS0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->a:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final k()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->b:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final l()Lp2/M;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver;->e:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/M;

    .line 8
    .line 9
    return-object v0
.end method

.method public final m(Landroid/content/Context;Lp2/e;)Z
    .locals 15

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver;->l()Lp2/M;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-class v0, Lcom/adguard/android/service/StartOnBootService$b;

    .line 10
    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v13, 0x1

    .line 16
    new-array v5, v13, [Lkotlin/reflect/KClass;

    .line 17
    .line 18
    const/4 v14, 0x0

    .line 19
    aput-object v0, v5, v14

    .line 20
    .line 21
    new-instance v10, Lcom/adguard/android/receiver/BootUpReceiver$h;

    .line 22
    .line 23
    move-object/from16 v0, p1

    .line 24
    .line 25
    invoke-direct {v10, v0}, Lcom/adguard/android/receiver/BootUpReceiver$h;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    const/16 v11, 0xf0

    .line 29
    .line 30
    const/4 v12, 0x0

    .line 31
    const-wide/16 v3, 0x3a98

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    move-object/from16 v1, p2

    .line 38
    .line 39
    invoke-static/range {v1 .. v12}, Lp2/g;->b(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lcom/adguard/android/service/StartOnBootService$b;->Started:Lcom/adguard/android/service/StartOnBootService$b;

    .line 44
    .line 45
    if-ne v0, v1, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v13, v14

    .line 49
    :goto_0
    return v13
.end method

.method public final n(Landroid/content/Context;LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/service/StartOnBootService;->m:Lcom/adguard/android/service/StartOnBootService$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/adguard/android/service/StartOnBootService$a;->k(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2}, LB6/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "intent"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver;->l()Lp2/M;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/adguard/android/receiver/BootUpReceiver$b;

    .line 20
    .line 21
    invoke-direct {v1, p2, p1, p0}, Lcom/adguard/android/receiver/BootUpReceiver$b;-><init>(Landroid/content/Intent;Landroid/content/Context;Lcom/adguard/android/receiver/BootUpReceiver;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
