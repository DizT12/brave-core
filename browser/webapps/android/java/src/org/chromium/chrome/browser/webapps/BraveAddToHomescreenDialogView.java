/* Copyright (c) 2026 The Brave Authors. All rights reserved.
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this file,
 * You can obtain one at https://mozilla.org/MPL/2.0/. */

package org.chromium.chrome.browser.webapps;

import android.content.Context;

import org.chromium.build.annotations.NullMarked;
import org.chromium.components.webapps.AddToHomescreenDialogView;
import org.chromium.components.webapps.AddToHomescreenViewDelegate;
import org.chromium.components.webapps.AppType;
import org.chromium.ui.modaldialog.ModalDialogManager;
import org.chromium.ui.modaldialog.ModalDialogProperties;

/** Titles every step of the merged install flow "Add to Home screen", matching the menu item. */
@NullMarked
public class BraveAddToHomescreenDialogView extends AddToHomescreenDialogView {
    private final String mTitle;

    public BraveAddToHomescreenDialogView(
            Context context,
            ModalDialogManager modalDialogManager,
            AddToHomescreenViewDelegate delegate) {
        super(context, modalDialogManager, delegate);
        mTitle = context.getString(R.string.brave_menu_add_to_home_screen);
        mDialogModel.set(ModalDialogProperties.TITLE, mTitle);
    }

    @Override
    protected void setType(@AppType int type) {
        super.setType(type);
        mDialogModel.set(ModalDialogProperties.TITLE, mTitle);
    }
}
