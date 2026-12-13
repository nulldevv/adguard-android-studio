.class public final synthetic LQ3/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:LQ3/d;

.field public final synthetic i:Ly4/c;


# direct methods
.method public synthetic constructor <init>(LQ3/d;Ly4/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ3/e;->e:LQ3/d;

    .line 5
    .line 6
    iput-object p2, p0, LQ3/e;->i:Ly4/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LQ3/e;->e:LQ3/d;

    .line 2
    .line 3
    iget-object v1, p0, LQ3/e;->i:Ly4/c;

    .line 4
    .line 5
    invoke-static {v0, v1}, LQ3/d$c;->a(LQ3/d;Ly4/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
