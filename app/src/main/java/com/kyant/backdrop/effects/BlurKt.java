package com.kyant.backdrop.effects;

import android.graphics.RenderEffect;
import android.os.Build;
import androidx.compose.ui.graphics.AndroidTileMode_androidKt;
import androidx.compose.ui.graphics.TileMode;
import com.kyant.backdrop.BackdropEffectScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Blur.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"blur", "", "Lcom/kyant/backdrop/BackdropEffectScope;", "radius", "", "edgeTreatment", "Landroidx/compose/ui/graphics/TileMode;", "blur-3YTHUZs", "(Lcom/kyant/backdrop/BackdropEffectScope;FI)V", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BlurKt {
    /* renamed from: blur-3YTHUZs$default, reason: not valid java name */
    public static /* synthetic */ void m8249blur3YTHUZs$default(BackdropEffectScope backdropEffectScope, float f, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = TileMode.INSTANCE.m5134getClamp3opZhB0();
        }
        m8248blur3YTHUZs(backdropEffectScope, f, i);
    }

    /* renamed from: blur-3YTHUZs, reason: not valid java name */
    public static final void m8248blur3YTHUZs(BackdropEffectScope blur, float f, int i) {
        RenderEffect createBlurEffect;
        Intrinsics.checkNotNullParameter(blur, "$this$blur");
        if (Build.VERSION.SDK_INT >= 31 && f > 0.0f) {
            if ((!TileMode.m5130equalsimpl0(i, TileMode.INSTANCE.m5134getClamp3opZhB0()) || blur.getRenderEffect() != null) && f > blur.getPadding()) {
                blur.setPadding(f);
            }
            RenderEffect renderEffect = blur.getRenderEffect();
            if (renderEffect != null) {
                createBlurEffect = RenderEffect.createBlurEffect(f, f, renderEffect, AndroidTileMode_androidKt.m4642toAndroidTileMode0vamqd0(i));
            } else {
                createBlurEffect = RenderEffect.createBlurEffect(f, f, AndroidTileMode_androidKt.m4642toAndroidTileMode0vamqd0(i));
            }
            blur.setRenderEffect(createBlurEffect);
        }
    }
}
