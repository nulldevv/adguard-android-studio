.class public final synthetic LD2/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lt7/a;

.field public final synthetic i:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Lt7/a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD2/b;->e:Lt7/a;

    .line 5
    .line 6
    iput-object p2, p0, LD2/b;->i:Landroid/app/Activity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LD2/b;->e:Lt7/a;

    .line 2
    .line 3
    iget-object v1, p0, LD2/b;->i:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {v0, v1}, LD2/c$a;->a(Lt7/a;Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
