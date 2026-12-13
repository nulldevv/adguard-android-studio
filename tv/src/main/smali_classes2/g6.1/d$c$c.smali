.class public final Lg6/d$c$c;
.super Ljava/lang/Object;
.source "ExecutorScheduler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg6/d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final e:Lb6/d;

.field public final i:Ljava/lang/Runnable;

.field public final synthetic j:Lg6/d$c;


# direct methods
.method public constructor <init>(Lg6/d$c;Lb6/d;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg6/d$c$c;->j:Lg6/d$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lg6/d$c$c;->e:Lb6/d;

    .line 7
    .line 8
    iput-object p3, p0, Lg6/d$c$c;->i:Ljava/lang/Runnable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg6/d$c$c;->e:Lb6/d;

    .line 2
    .line 3
    iget-object v1, p0, Lg6/d$c$c;->j:Lg6/d$c;

    .line 4
    .line 5
    iget-object v2, p0, Lg6/d$c$c;->i:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lg6/d$c;->b(Ljava/lang/Runnable;)LY5/b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lb6/d;->a(LY5/b;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
