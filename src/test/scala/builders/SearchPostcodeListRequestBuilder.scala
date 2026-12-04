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

package builders

import client.WsClient
import models.search.PostcodeSearchRequest
import play.api.libs.ws.StandaloneWSResponse
import utils.BaseRequests

import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object SearchPostcodeListRequestBuilder extends BaseRequests {

  def getPostcodeData(
    credId: String,
    request: PostcodeSearchRequest
  ): StandaloneWSResponse = {

    val bearerToken = createBearerToken(credId = credId)

    val queryParams: Seq[(String, String)] = Seq(
      Some("postcode" -> request.postcode),
      Some("listType" -> request.listType),
      request.page.map(value => "page" -> value.toString),
      request.page_size.map(value => "page_size" -> value.toString),
      request.propertyName.map("propertyName" -> _),
      request.street.map("street" -> _),
      request.town.map("town" -> _),
      request.councilTaxBand.map("councilTaxBand" -> _),
      request.bandStatus.map("bandStatus" -> _),
      request.localAuthority.map("localAuthority" -> _),
      request.localAuthorityReferenceNumber.map("localAuthorityReferenceNumber" -> _),
      request.courtCode.map("courtCode" -> _),
      request.propertyUse.map("propertyUse" -> _)
    ).flatten

    val queryString = queryParams
      .map { case (key, value) =>
        s"${encode(key)}=${encode(value)}"
      }
      .mkString("&")

    val uri = s"$bridgeIntegrationUrl/search?$queryString"

    val headers = Map(
      "Authorization" -> s"Bearer $bearerToken",
      "Content-Type"  -> "application/json",
      "Accept"        -> "application/vnd.hmrc.1.0+json"
    )

    WsClient.get(uri, headers = headers)
  }

  private def encode(value: String): String =
    URLEncoder.encode(value, StandardCharsets.UTF_8)
}
