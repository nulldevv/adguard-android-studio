.class public final synthetic Lo2/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lo2/z0;

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:Lcom/adguard/android/storage/Theme;

.field public final synthetic k:Z

.field public final synthetic l:Lcom/adguard/android/storage/Theme;

.field public final synthetic m:Lm3/e;


# direct methods
.method public synthetic constructor <init>(Lo2/z0;Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;Lm3/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo2/x;->e:Lo2/z0;

    .line 5
    .line 6
    iput-object p2, p0, Lo2/x;->i:Landroid/app/Activity;

    .line 7
    .line 8
    iput-object p3, p0, Lo2/x;->j:Lcom/adguard/android/storage/Theme;

    .line 9
    .line 10
    iput-boolean p4, p0, Lo2/x;->k:Z

    .line 11
    .line 12
    iput-object p5, p0, Lo2/x;->l:Lcom/adguard/android/storage/Theme;

    .line 13
    .line 14
    iput-object p6, p0, Lo2/x;->m:Lm3/e;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo2/x;->e:Lo2/z0;

    .line 2
    .line 3
    iget-object v1, p0, Lo2/x;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, Lo2/x;->j:Lcom/adguard/android/storage/Theme;

    .line 6
    .line 7
    iget-boolean v3, p0, Lo2/x;->k:Z

    .line 8
    .line 9
    iget-object v4, p0, Lo2/x;->l:Lcom/adguard/android/storage/Theme;

    .line 10
    .line 11
    iget-object v5, p0, Lo2/x;->m:Lm3/e;

    .line 12
    .line 13
    invoke-static/range {v0 .. v5}, Lo2/v$c;->a(Lo2/z0;Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;Lm3/e;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
