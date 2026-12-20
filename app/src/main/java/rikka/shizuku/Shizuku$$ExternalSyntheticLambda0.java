package rikka.shizuku;

import rikka.shizuku.Shizuku;

public final /* synthetic */ class Shizuku$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ Shizuku.OnBinderReceivedListener f$0;

    public Shizuku$$ExternalSyntheticLambda0(Shizuku.OnBinderReceivedListener listener) {
        this.f$0 = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onBinderReceived();
    }
}
