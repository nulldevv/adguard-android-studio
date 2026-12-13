.class public final Lcom/adguard/android/management/filtering/c$c$a;
.super Lkotlin/jvm/internal/r;
.source "InitialSafeBrowsingUpdateAssistantImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/c$c;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LP2/d;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LP2/d;",
        "it",
        "Lm6/E;",
        "a",
        "(LP2/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/management/filtering/c;

.field public final synthetic i:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/c;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/c$c$a;->e:Lcom/adguard/android/management/filtering/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/c$c$a;->i:Ljava/util/concurrent/CountDownLatch;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LP2/d;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c$c$a;->e:Lcom/adguard/android/management/filtering/c;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/management/filtering/c$c$a;->i:Ljava/util/concurrent/CountDownLatch;

    .line 9
    .line 10
    invoke-static {v0, p1, v1}, Lcom/adguard/android/management/filtering/c;->f(Lcom/adguard/android/management/filtering/c;LP2/d;Ljava/util/concurrent/CountDownLatch;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP2/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/management/filtering/c$c$a;->a(LP2/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
