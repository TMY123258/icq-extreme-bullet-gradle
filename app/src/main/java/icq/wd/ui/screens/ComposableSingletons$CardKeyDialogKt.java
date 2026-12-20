package com.icq.wd.ui.screens;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.icq.wd.R;
import com.icq.wd.ui.theme.Gold;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardKeyDialog.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$CardKeyDialogKt {
    public static final ComposableSingletons$CardKeyDialogKt INSTANCE = new ComposableSingletons$CardKeyDialogKt();

    /* renamed from: lambda$-787358066, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f128lambda$787358066 = ComposableLambdaKt.composableLambdaInstance(-787358066, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$CardKeyDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CardKeyDialogKt.lambda__787358066$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-787358066$app, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m8362getLambda$787358066$app() {
        return f128lambda$787358066;
    }

    static final Unit lambda__787358066$lambda$0(BoxScope AvatarFrameBox, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(AvatarFrameBox, "$this$AvatarFrameBox");
        ComposerKt.sourceInformation(composer, "C422@17254L39,421@17205L511:CardKeyDialog.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(AvatarFrameBox) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-787358066, i2, -1, "com.icq.wd.ui.screens.ComposableSingletons$CardKeyDialogKt.lambda$-787358066.<anonymous> (CardKeyDialog.kt:421)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ball_avatar, composer, 0), (String) null, BorderKt.m275borderxT4_qwU(ClipKt.clip(AvatarFrameBox.matchParentSize(Modifier.INSTANCE), RoundedCornerShapeKt.getCircleShape()), Dp.m7522constructorimpl(1.5f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
