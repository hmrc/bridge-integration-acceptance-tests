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

import models.{EnquiryJobName, PostEnquiryResponse}
import org.scalatest.{GivenWhenThen, Outcome}
import org.scalatest.featurespec.FixtureAnyFeatureSpec
import org.scalatest.matchers.should.Matchers
import steps.context.EnquiryContext
import steps.helpers.CreateCTEnquiryStepHelper

class CreateCTEnquiryFeatureSpecs
    extends FixtureAnyFeatureSpec
    with GivenWhenThen
    with Matchers
    with CreateCTEnquiryStepHelper {

  override type FixtureParam = EnquiryContext

  override def withFixture(test: OneArgTest): Outcome = {
    val context = EnquiryContext()
    try test(context)
    finally ()
  }

  private val personForeignId = "123456789567"

  private val expectedResponse =
    PostEnquiryResponse(
      message = "Job successfully submitted"
    )

  private def submitEnquiry(
    context: EnquiryContext,
    journey: EnquiryJobName,
    isRepresentative: Boolean = false
  ): Unit = {

    val submissionType =
      if (isRepresentative) "representative"
      else "taxpayer"

    When(
      s"the $submissionType POST request is sent to the Enquiry endpoint " +
        s"with personForeignId=$personForeignId"
    )

    createCTEnquiry(
      context,
      personForeignId,
      journey
    )

    Then(
      "the response should confirm the job was successfully submitted"
    )

    theResponseShouldContainTheFollowingDetails(
      context,
      expectedResponse
    )
  }

  // =========================================================
  // TAXPAYER-ONLY ENQUIRIES
  // =========================================================

  Feature("POST CT Enquiry API - Taxpayer Submissions") {

    Scenario("J10 General Enquiry POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_10
      )
    }

    Scenario("J09 ChangesToTheLocalArea AffectedMyProperty POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_09
      )
    }

    Scenario("J08 CT to NDR Change for Business use POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_08
      )
    }

    Scenario("J07 NDR to CT Change for Domestic purpose POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_07
      )
    }

    Scenario("J06 Split the property into one or more property POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_06
      )
    }

    Scenario("J05 Property Merged POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_05
      )
    }

    Scenario("J04 Demolished / Uninhabitable POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_04
      )
    }

    Scenario("J03 Band Change in Last 6 Months POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_03
      )
    }

    Scenario("J02 6 Months & Received NOA (Yes/No) POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_02
      )
    }

    Scenario("J01 CT Payer < 6 Months POST Enquiry") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_01
      )
    }
  }

  // =========================================================
  // REPRESENTATIVE ENQUIRIES
  // =========================================================

  Feature("POST CT Enquiry API - Representative Submissions") {

    Scenario("J10 General Enquiry POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_10_REP,
        isRepresentative = true
      )
    }

    Scenario("J09 ChangesToTheLocalArea POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_09_REP,
        isRepresentative = true
      )
    }

    Scenario("J08 CT to NDR Change POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_08_REP,
        isRepresentative = true
      )
    }

    Scenario("J07 NDR to CT Change POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_07_REP,
        isRepresentative = true
      )
    }

    Scenario("J06 Property Split POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_06_REP,
        isRepresentative = true
      )
    }

    Scenario("J05 Property Merged POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_05_REP,
        isRepresentative = true
      )
    }

    Scenario("J04 Demolished / Uninhabitable POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_04_REP,
        isRepresentative = true
      )
    }

    Scenario("J03 Band Change POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_03_REP,
        isRepresentative = true
      )
    }

    Scenario("J02 Notice of Alteration POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_02_REP,
        isRepresentative = true
      )
    }

    Scenario("J01 CT Payer Under 6 Months POST Enquiry with Representative") { context =>
      submitEnquiry(
        context,
        EnquiryJobName.JOB_01_REP,
        isRepresentative = true
      )
    }
  }
}
