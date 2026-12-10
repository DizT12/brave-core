/* Copyright (c) 2026 The Brave Authors. All rights reserved.
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this file,
 * You can obtain one at https://mozilla.org/MPL/2.0/. */

#include "brave/components/new_user_features/new_user_features_manager.h"

#include "base/feature_list.h"
#include "base/metrics/field_trial_params.h"
#include "base/test/scoped_feature_list.h"
#include "brave/components/new_user_features/pref_names.h"
#include "components/prefs/testing_pref_service.h"
#include "testing/gtest/include/gtest/gtest.h"

namespace new_user_features {

namespace {

BASE_FEATURE(kTestNewUserFeature, base::FEATURE_DISABLED_BY_DEFAULT);
const base::FeatureParam<bool> kTestNewUserFeatureFirstUser{
    &kTestNewUserFeature, "first_user", false};

}  // namespace

class NewUserFeaturesManagerTest : public testing::Test {
 protected:
  void SetUp() override {
    prefs::RegisterLocalStatePrefs(local_state_.registry());
  }

  void SetEnabledAtFirstRun() {
    NewUserFeaturesManager::SetEnabledAtFirstRunForTesting(&local_state_,
                                                           kTestNewUserFeature);
  }

  bool IsFeatureEnabled(const base::FeatureParam<bool>* first_user_param) {
    return NewUserFeaturesManager::IsFeatureEnabled(
        &local_state_, kTestNewUserFeature, first_user_param);
  }

  TestingPrefServiceSimple local_state_;
  base::test::ScopedFeatureList feature_list_;
};

TEST_F(NewUserFeaturesManagerTest, DisabledFeature) {
  EXPECT_FALSE(IsFeatureEnabled(&kTestNewUserFeatureFirstUser));
  EXPECT_FALSE(IsFeatureEnabled(nullptr));
}

TEST_F(NewUserFeaturesManagerTest, EnabledAtFirstRunOverridesDisabledFeature) {
  SetEnabledAtFirstRun();
  EXPECT_TRUE(IsFeatureEnabled(&kTestNewUserFeatureFirstUser));
  EXPECT_TRUE(IsFeatureEnabled(nullptr));
}

TEST_F(NewUserFeaturesManagerTest, EnabledFeatureWithFirstUserParamFalse) {
  feature_list_.InitAndEnableFeatureWithParameters(
      kTestNewUserFeature, {{kTestNewUserFeatureFirstUser.name, "false"}});
  EXPECT_TRUE(IsFeatureEnabled(&kTestNewUserFeatureFirstUser));
}

TEST_F(NewUserFeaturesManagerTest, EnabledFeatureWithFirstUserParamTrue) {
  feature_list_.InitAndEnableFeatureWithParameters(
      kTestNewUserFeature, {{kTestNewUserFeatureFirstUser.name, "true"}});
  EXPECT_FALSE(IsFeatureEnabled(&kTestNewUserFeatureFirstUser));

  SetEnabledAtFirstRun();
  EXPECT_TRUE(IsFeatureEnabled(&kTestNewUserFeatureFirstUser));
}

TEST_F(NewUserFeaturesManagerTest, EnabledFeatureWithoutFirstUserParam) {
  feature_list_.InitAndEnableFeature(kTestNewUserFeature);
  EXPECT_FALSE(IsFeatureEnabled(nullptr));

  SetEnabledAtFirstRun();
  EXPECT_TRUE(IsFeatureEnabled(nullptr));
}

}  // namespace new_user_features
