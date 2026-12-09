/* Copyright (c) 2026 The Brave Authors. All rights reserved.
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this file,
 * You can obtain one at https://mozilla.org/MPL/2.0/. */

package org.chromium.chrome.browser.webapps;

import android.content.Context;

import org.chromium.build.annotations.NullMarked;
import org.chromium.components.webapps.AddToHomescreenCoordinator;
import org.chromium.components.webapps.AddToHomescreenDialogView;
import org.chromium.components.webapps.AddToHomescreenViewDelegate;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.ui.modaldialog.ModalDialogManager;

@NullMarked
public class BraveAddToHomescreenCoordinator extends AddToHomescreenCoordinator {
    private final Context mActivityContext;
    private final ModalDialogManager mModalDialogManager;

    private BraveAddToHomescreenCoordinator(
            WebContents webContents,
            Context activityContext,
            WindowAndroid windowAndroid,
            ModalDialogManager modalDialogManager) {
        super(webContents, activityContext, windowAndroid, modalDialogManager);
        mActivityContext = activityContext;
        mModalDialogManager = modalDialogManager;
    }

    public static void showForAppMenu(
            Context activityContext,
            WindowAndroid windowAndroid,
            ModalDialogManager modalDialogManager,
            WebContents webContents,
            int menuItemType) {
        if (!BraveAppInstallMenuHandlerUtils.shouldAddToHomescreenOnly()) {
            AddToHomescreenCoordinator.showForAppMenu(
                    activityContext, windowAndroid, modalDialogManager, webContents, menuItemType);
            return;
        }
        new BraveAddToHomescreenCoordinator(
                        webContents, activityContext, windowAndroid, modalDialogManager)
                .showForAppMenu(menuItemType);
    }

    @Override
    protected AddToHomescreenDialogView initView(AddToHomescreenViewDelegate delegate) {
        return new BraveAddToHomescreenDialogView(mActivityContext, mModalDialogManager, delegate);
    }
}
