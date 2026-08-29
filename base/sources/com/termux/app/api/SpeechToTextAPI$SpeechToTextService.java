package com.termux.app.api;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class SpeechToTextAPI$SpeechToTextService extends Service {
    public SpeechRecognizer mSpeechRecognizer;
    public final LinkedBlockingQueue queueu = new LinkedBlockingQueue();
    public final LocalBinder binder = new LocalBinder();

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class LocalBinder extends Binder {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        this.mSpeechRecognizer = speechRecognizerCreateSpeechRecognizer;
        speechRecognizerCreateSpeechRecognizer.setRecognitionListener(new RecognitionListener() { // from class: com.termux.app.api.SpeechToTextAPI$SpeechToTextService.1
            @Override // android.speech.RecognitionListener
            public final void onError(int i) {
                String strErrorToString = SAFAPI.errorToString(i);
                Log.e("SpeechToTextAPI", "RecognitionListener#onError: ".concat(strErrorToString));
                LinkedBlockingQueue linkedBlockingQueue = SpeechToTextAPI$SpeechToTextService.this.queueu;
                linkedBlockingQueue.add("ERROR: ".concat(strErrorToString));
                linkedBlockingQueue.add("");
            }

            @Override // android.speech.RecognitionListener
            public final void onResults(Bundle bundle) {
                LinkedBlockingQueue linkedBlockingQueue = SpeechToTextAPI$SpeechToTextService.this.queueu;
                ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
                if (stringArrayList != null && !stringArrayList.isEmpty()) {
                    linkedBlockingQueue.add(stringArrayList.get(0));
                }
                linkedBlockingQueue.add("");
            }

            @Override // android.speech.RecognitionListener
            public final void onBufferReceived(byte[] bArr) {
            }

            @Override // android.speech.RecognitionListener
            public final void onPartialResults(Bundle bundle) {
            }

            @Override // android.speech.RecognitionListener
            public final void onReadyForSpeech(Bundle bundle) {
            }

            @Override // android.speech.RecognitionListener
            public final void onRmsChanged(float f) {
            }

            @Override // android.speech.RecognitionListener
            public final void onBeginningOfSpeech() {
            }

            @Override // android.speech.RecognitionListener
            public final void onEndOfSpeech() {
            }

            @Override // android.speech.RecognitionListener
            public final void onEvent(int i, Bundle bundle) {
            }
        });
        if (!getPackageManager().queryIntentActivities(new Intent("android.speech.action.RECOGNIZE_SPEECH"), 0).isEmpty()) {
            this.mSpeechRecognizer.startListening(new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.PROMPT", "Enter shell command").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form").putExtra("android.speech.extra.MAX_RESULTS", 10).putExtra("android.speech.extra.LANGUAGE", "en-US").putExtra("android.speech.extra.PARTIAL_RESULTS", true));
        } else {
            LinkedBlockingQueue linkedBlockingQueue = this.queueu;
            linkedBlockingQueue.add("ERROR: No speech to text app found");
            linkedBlockingQueue.add("");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.mSpeechRecognizer.destroy();
        Log.d("SpeechToTextAPI", "SpeechToTextService#onDestroy");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        SAFAPI.returnData(intent, new KeystoreAPI$2(2, this));
        return 2;
    }
}
