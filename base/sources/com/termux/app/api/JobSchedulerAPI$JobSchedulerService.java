package com.termux.app.api;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.termux.app.TermuxService;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class JobSchedulerAPI$JobSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("com.termux.api.jobscheduler_script_path");
        if (string == null) {
            Log.e("JobSchedulerAPI", "onStartJob(): filePath is null");
            return false;
        }
        Context applicationContext = getApplicationContext();
        applicationContext.startForegroundService(new Intent("com.termux.service.action.service_execute").setData(Uri.fromFile(new File(string))).setClass(applicationContext, TermuxService.class).putExtra("com.termux.execute.background", true));
        return false;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
