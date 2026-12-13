.class public final synthetic LN1/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:LN1/c;

.field public final synthetic i:LU2/b;

.field public final synthetic j:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LN1/c;LU2/b;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/d;->e:LN1/c;

    .line 5
    .line 6
    iput-object p2, p0, LN1/d;->i:LU2/b;

    .line 7
    .line 8
    iput-object p3, p0, LN1/d;->j:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LN1/d;->e:LN1/c;

    .line 2
    .line 3
    iget-object v1, p0, LN1/d;->i:LU2/b;

    .line 4
    .line 5
    iget-object v2, p0, LN1/d;->j:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LN1/c$e;->a(LN1/c;LU2/b;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
