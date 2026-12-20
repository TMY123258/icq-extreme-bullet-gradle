package cd;

import androidx.media3.exoplayer.ExoPlayer;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;

@Dex2C
/* loaded from: classes6.dex */
public class x3 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        while (!li.k().a) {
            if (App.getTopActivity().hasWindowFocus()) {
                System.exit(1);
                throw new RuntimeException();
            }
            try {
                Thread.sleep(5000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
}
