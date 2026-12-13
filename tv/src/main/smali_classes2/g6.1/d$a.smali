.class public final Lg6/d$a;
.super Ljava/lang/Object;
.source "ExecutorScheduler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg6/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final e:Lg6/d$b;

.field public final synthetic i:Lg6/d;


# direct methods
.method public constructor <init>(Lg6/d;Lg6/d$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg6/d$a;->i:Lg6/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lg6/d$a;->e:Lg6/d$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg6/d$a;->e:Lg6/d$b;

    .line 2
    .line 3
    iget-object v1, v0, Lg6/d$b;->i:Lb6/d;

    .line 4
    .line 5
    iget-object v2, p0, Lg6/d$a;->i:Lg6/d;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Lg6/d;->e(Ljava/lang/Runnable;)LY5/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Lb6/d;->a(LY5/b;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
