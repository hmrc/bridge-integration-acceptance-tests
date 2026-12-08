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

package steps.helpers

import builders.{DashboardRequestBuilder, PadRequestBuilder}
import models.{RatepayerStatusResponse, ValuationSurvey}
import org.scalatest.matchers.should.Matchers
import play.api.libs.json.JsValue
import play.api.libs.ws.JsonBodyReadables.readableAsJson
import play.api.libs.ws.StandaloneWSResponse
import steps.context.{DashboardContext, PadContext}

trait PadStepHelper { this: Matchers =>

  def getPadDetails(
                     context: PadContext,
                     credId: String
  ): Unit = {
    val response: StandaloneWSResponse = PadRequestBuilder.getPadData(credId)

    val jsonResponseBody = response.body[JsValue]
    context.responseBody = Some(jsonResponseBody.as[JsValue])
    context.status = response.status
    context.headers = response.headers.view.mapValues(_.mkString(", ")).toMap
  }

  def theResponseShouldContainTheFollowingDetails(
    context: PadContext,
    expectedResponse: JsValue
  ): Unit = {
    val actualResponseBody: Option[JsValue] = context.responseBody

    context.status     shouldBe 200
    actualResponseBody shouldBe Some(expectedResponse)
  }

}
