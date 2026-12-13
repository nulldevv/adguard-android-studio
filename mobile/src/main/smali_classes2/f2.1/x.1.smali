.class public final synthetic Lf2/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lf2/w;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lf2/w;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/x;->e:Lf2/w;

    .line 5
    .line 6
    iput-object p2, p0, Lf2/x;->i:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/x;->e:Lf2/w;

    .line 2
    .line 3
    iget-object v1, p0, Lf2/x;->i:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lf2/w$b$a;->a(Lf2/w;Ljava/lang/String;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
