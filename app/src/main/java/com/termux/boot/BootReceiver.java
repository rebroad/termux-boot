package com.termux.boot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class BootReceiver extends BroadcastReceiver {

    private static final String TERMUX_PACKAGE = "com.termux";
    private static final String RUN_COMMAND_ACTION = "com.termux.RUN_COMMAND";
    private static final String RUN_COMMAND_SERVICE = "com.termux.app.RunCommandService";
    private static final String RUN_COMMAND_PATH_EXTRA = "com.termux.RUN_COMMAND_PATH";
    private static final String RUN_COMMAND_ARGUMENTS_EXTRA = "com.termux.RUN_COMMAND_ARGUMENTS";
    private static final String RUN_COMMAND_RUNNER_EXTRA = "com.termux.RUN_COMMAND_RUNNER";
    private static final String RUN_COMMAND_LABEL_EXTRA = "com.termux.RUN_COMMAND_COMMAND_LABEL";
    private static final String TERMUX_SHELL = "/data/data/com.termux/files/usr/bin/sh";
    private static final String BOOT_COMMAND =
        "termux-wake-lock; " +
        "for script in \"$HOME\"/.termux/boot/*; do " +
        "[ -f \"$script\" ] || continue; " +
        "[ -x \"$script\" ] || chmod +x \"$script\"; " +
        "\"$script\"; " +
        "done";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) return;

        Intent runCommand = new Intent(RUN_COMMAND_ACTION);
        runCommand.setClassName(TERMUX_PACKAGE, RUN_COMMAND_SERVICE);
        runCommand.putExtra(RUN_COMMAND_PATH_EXTRA, TERMUX_SHELL);
        runCommand.putExtra(RUN_COMMAND_ARGUMENTS_EXTRA, new String[]{"-c", BOOT_COMMAND});
        runCommand.putExtra(RUN_COMMAND_RUNNER_EXTRA, "app-shell");
        runCommand.putExtra(RUN_COMMAND_LABEL_EXTRA, "Termux:Boot scripts");

        try {
            context.startService(runCommand);
            Log.i("termux", "Requested Termux to run boot scripts");
        } catch (SecurityException e) {
            Log.e("termux", "Termux denied the boot command. Grant RUN_COMMAND and enable allow-external-apps.", e);
        }
    }
}
