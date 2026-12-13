.class public final LR1/c;
.super LQ3/a;
.source "LocaleSymbiote.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LR1/c;",
        "LQ3/a;",
        "LR1/b;",
        "localeSwitchAssistant",
        "<init>",
        "(LR1/b;)V",
        "LQ3/d;",
        "activity",
        "Landroid/content/Context;",
        "baseContext",
        "a",
        "(LQ3/d;Landroid/content/Context;)Landroid/content/Context;",
        "Lm6/E;",
        "g",
        "(LQ3/d;)V",
        "LR1/b;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LR1/b;


# direct methods
.method public constructor <init>(LR1/b;)V
    .locals 1

    .line 1
    const-string v0, "localeSwitchAssistant"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LQ3/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LR1/c;->a:LR1/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(LQ3/d;Landroid/content/Context;)Landroid/content/Context;
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "baseContext"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LR1/c;->a:LR1/b;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LR1/b;->g(Landroid/content/Context;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public g(LQ3/d;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LQ3/a;->g(LQ3/d;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LR1/c;->a:LR1/b;

    .line 10
    .line 11
    invoke-virtual {p1}, LR1/b;->o()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
