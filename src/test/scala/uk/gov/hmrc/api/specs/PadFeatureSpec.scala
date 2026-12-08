/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.api.specs

import org.scalatest.featurespec.FixtureAnyFeatureSpec
import org.scalatest.matchers.should.Matchers
import org.scalatest.{GivenWhenThen, Outcome}
import play.api.libs.json.{JsValue, Json}
import steps.context.{DashboardContext, PadContext}
import steps.helpers.PadStepHelper

class PadFeatureSpec extends FixtureAnyFeatureSpec with GivenWhenThen with Matchers with PadStepHelper {

  override type FixtureParam = PadContext

  override def withFixture(test: OneArgTest): Outcome = {
    val context = PadContext()
    try test(context)
    finally ()
  }

  Feature("PAD API Test") {

    Scenario("Retrieve Pad Response") { context =>
      val personForeignId                           = "123456789567"
      When(s"the get request is sent to the Pad api with $personForeignId")
      getPadDetails(context, personForeignId)
      Then("the response should contain the following details")
      val expectedResponse: JsValue = Json.parse(
  """
    |[

    |]
    |""".stripMargin)

      theResponseShouldContainTheFollowingDetails(context, expectedResponse)
    }
  }

}
