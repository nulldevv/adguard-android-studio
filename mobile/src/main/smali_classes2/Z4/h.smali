.class public final synthetic LZ4/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:LZ4/k;

.field public final synthetic i:[I

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LZ4/k;[IILjava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ4/h;->e:LZ4/k;

    .line 5
    .line 6
    iput-object p2, p0, LZ4/h;->i:[I

    .line 7
    .line 8
    iput p3, p0, LZ4/h;->j:I

    .line 9
    .line 10
    iput-object p4, p0, LZ4/h;->k:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LZ4/h;->l:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LZ4/h;->e:LZ4/k;

    .line 2
    .line 3
    iget-object v1, p0, LZ4/h;->i:[I

    .line 4
    .line 5
    iget v2, p0, LZ4/h;->j:I

    .line 6
    .line 7
    iget-object v3, p0, LZ4/h;->k:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, LZ4/h;->l:Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, LZ4/k;->h(LZ4/k;[IILjava/lang/String;Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
